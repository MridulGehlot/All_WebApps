package com.mg.orm;

import com.mg.orm.annotation.*;
import com.mg.orm.pojo.*;
import com.google.gson.*;
import java.io.*;
import java.sql.*;
import java.util.*;

public class MGORMGenerator {

    public void generate(String pkgName, File baseFolder) {
        Credentials credentials = null;

        // read conf.json
        File f = new File("conf.json");
        if (!f.exists()) {
            System.out.println("conf.json Doesn't Exist in this Package");
            return;
        }
        try (RandomAccessFile raf = new RandomAccessFile(f, "r")) {
            StringBuilder sb = new StringBuilder();
            while (raf.getFilePointer() < raf.length()) {
                sb.append(raf.readLine());
            }
            credentials = new Gson().fromJson(sb.toString(), Credentials.class);
        } catch (Exception e) {
            System.out.println("conf.json is malformed");
            System.out.println("Issue : " + e);
            return;
        }

        String jdbcDriver = credentials.jdbcDriver;
        String connectionURL = credentials.connectionURL;
        String username = credentials.username;
        String password = credentials.password;

        // Connect & iterate tables
        try {
            Class.forName(jdbcDriver);
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e);
            return;
        }

        try (Connection connection = DriverManager.getConnection(connectionURL, username, password)) {
            DatabaseMetaData databaseMetaData = connection.getMetaData();

            // optional: obtain current catalog/schema to pass to metadata calls if needed
            String catalog = null;
            String schema = null;
            try {
                catalog = connection.getCatalog();
            } catch (Exception ignored) {}
            try {
                schema = connection.getSchema();
            } catch (Exception ignored) {}

            String[] types = { "TABLE" };
            try (ResultSet tables = databaseMetaData.getTables(catalog, schema, "%", types)) {
                while (tables.next()) {
                    String tableName = safeGetString(tables, "TABLE_NAME");
                    if (tableName == null || tableName.trim().isEmpty()) continue;

                    String className = toPascalCase(tableName);
                    StringBuilder classContent = new StringBuilder();
                    classContent.append("package ").append(pkgName).append(";\r\n");
                    classContent.append("import com.mg.orm.annotation.*;\r\n");
                    classContent.append("@Table(name=\"").append(tableName).append("\")\r\n");
                    classContent.append("public class ").append(className).append(" \r\n{\r\n");

                    // handle columns (pass catalog/schema to meta calls for drivers that need them)
                    handleColumns(databaseMetaData, catalog, schema, tableName, classContent);

                    classContent.append("}\r\n");

                    // Write DTO file (use try-with-resources)
                    String packagePath = pkgName.replace('.', File.separatorChar);
                    File packageDir = new File(baseFolder, packagePath);
                    if (!packageDir.exists()) {
                        if (!packageDir.mkdirs()) {
                            System.out.println("Failed to create package directory: " + packageDir.getAbsolutePath());
                            continue;
                        }
                    }

                    File file = new File(packageDir, className + ".java");
                    try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                        bw.write(classContent.toString());
                    }
                    System.out.println("Generated: " + file.getAbsolutePath());
                }
            }
        } catch (SQLException e) {
            System.out.println("DB error: " + e);
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    private static void handleColumns(DatabaseMetaData metaData, String catalog, String schema, String tableName, StringBuilder content) throws Exception {
        // primary keys
        Set<String> pkSet = new HashSet<>();
        try (ResultSet primaryKeys = metaData.getPrimaryKeys(catalog, schema, tableName)) {
            while (primaryKeys.next()) {
                String col = safeGetString(primaryKeys, "COLUMN_NAME");
                if (col != null) pkSet.add(col);
            }
        }

        // imported (foreign) keys: map fkColumn -> {pkTable, pkColumn}
        Map<String, String[]> fkMap = new HashMap<>();
        ResultSet importedKeys = null;
        try {
            importedKeys = metaData.getImportedKeys(catalog, schema, tableName);
            while (importedKeys.next()) {
                String fkColumnName = safeGetString(importedKeys, "FKCOLUMN_NAME");
                String pkTableName = safeGetString(importedKeys, "PKTABLE_NAME");
                String pkColumnName = safeGetString(importedKeys, "PKCOLUMN_NAME");
                if (fkColumnName != null && pkTableName != null && pkColumnName != null) {
                    fkMap.put(fkColumnName, new String[] { pkTableName, pkColumnName });
                }
            }
        } catch (SQLException ignored) {
            // some drivers don't support imported keys; ignore
        } finally {
            if (importedKeys != null) {
                try { importedKeys.close(); } catch (SQLException ignored) {}
            }
        }

        List<String[]> fields = new ArrayList<>();
        try (ResultSet columns = metaData.getColumns(catalog, schema, tableName, null)) {
            while (columns.next()) {
                String columnName = safeGetString(columns, "COLUMN_NAME");
                String typeName = safeGetString(columns, "TYPE_NAME");
                String isAutoIncrement = "NO";

                // safeGetString already swallows SQLExceptions, so no try/catch needed here
                String tmp = safeGetString(columns, "IS_AUTOINCREMENT");
                if (tmp != null) isAutoIncrement = tmp;

                String javaType = getJavaType(typeName);
                String fieldName = toCamelCase(columnName);

                if (pkSet.contains(columnName)) content.append("@PrimaryKey\r\n");
                if ("YES".equalsIgnoreCase(isAutoIncrement)) content.append("@AutoIncrement\r\n");

                // emit ForeignKey with correct param name "column"
                if (fkMap.containsKey(columnName)) {
                    String[] fkInfo = fkMap.get(columnName);
                    String parentTable = fkInfo[0];
                    String parentColumn = fkInfo[1];
                    content.append("@ForeignKey(parent=\"").append(parentTable)
                           .append("\",column=\"").append(parentColumn).append("\")\r\n");
                }

                content.append("@Column(name=\"").append(columnName).append("\")\r\n");
                content.append("private ").append(javaType).append(" ").append(fieldName).append(";\r\n");
                fields.add(new String[] { javaType, fieldName });
            }
        }

        // constructors
        content.append("public ").append(toPascalCase(tableName)).append("() {}\r\n");
        content.append("public ").append(toPascalCase(tableName)).append("(");
        for (int i = 0; i < fields.size(); i++) {
            String[] f = fields.get(i);
            content.append(f[0]).append(" ").append(f[1]);
            if (i < fields.size() - 1) content.append(", ");
        }
        content.append(")\r\n{\r\n");
        for (String[] f : fields) {
            content.append("this.").append(f[1]).append("=").append(f[1]).append(";\r\n");
        }
        content.append("}\r\n");

        // getters/setters
        for (String[] field : fields) {
            String type = field[0];
            String name = field[1];
            String camelName = Character.toUpperCase(name.charAt(0)) + name.substring(1);
            content.append("public void set").append(camelName)
                   .append("(").append(type).append(" ").append(name).append(")\r\n{\r\n")
                   .append("this.").append(name).append("=").append(name).append(";\r\n")
                   .append("}\r\n");
            content.append("public ").append(type).append(" get").append(camelName)
                   .append("()\r\n{\r\n")
                   .append("return this.").append(name).append(";\r\n")
                   .append("}\r\n");
        }
    }

    private static String getJavaType(String sqlType) {
        if (sqlType == null) return "String";
        sqlType = sqlType.toUpperCase();
        if (sqlType.contains("INT")) return "int";
        if (sqlType.contains("CHAR") || sqlType.contains("TEXT") || sqlType.contains("CLOB")) return "String";
        if (sqlType.contains("DATE") || sqlType.contains("TIME")) return "java.util.Date";
        if (sqlType.contains("DECIMAL") || sqlType.contains("NUMERIC")) return "java.math.BigDecimal";
        if (sqlType.contains("FLOAT") || sqlType.contains("DOUBLE") || sqlType.contains("REAL")) return "double";
        if (sqlType.contains("BOOL")) return "boolean";
        return "String"; // default
    }

    private static String toCamelCase(String columnName) {
        if (columnName == null) return null;
        StringBuilder sb = new StringBuilder();
        boolean upperNext = false;
        for (char ch : columnName.toCharArray()) {
            if (ch == '_') { upperNext = true; continue; }
            if (upperNext) { ch = Character.toUpperCase(ch); upperNext = false; }
            sb.append(ch);
        }
        return sb.toString();
    }

    private static String toPascalCase(String tableName) {
        if (tableName == null) return null;
        StringBuilder sb = new StringBuilder();
        boolean upperNext = true;
        for (char ch : tableName.toCharArray()) {
            if (ch == '_') { upperNext = true; continue; }
            if (upperNext) { ch = Character.toUpperCase(ch); upperNext = false; }
            sb.append(ch);
        }
        return sb.toString();
    }

    private static String safeGetString(ResultSet rs, String col) {
        try {
            return rs.getString(col);
        } catch (SQLException e) {
            return null;
        }
    }
}
