package com.mg.orm;

import com.mg.orm.annotation.*;
import com.mg.orm.exceptions.DataException;
import com.google.gson.Gson;

import java.io.File;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.sql.*;
import java.util.*;

/**
 * DataManager - improved:
 *  - thread-safe singleton
 *  - initFromConf(File confJson) to initialize from conf.json using Credentials
 *  - fixed FK column typo, improved FK check (no LIMIT)
 */
public class DataManager {

    private static volatile DataManager instance;
    private Connection connection;
    private String jdbcUrl;
    private String jdbcUser;
    private String jdbcPassword;
    private String jdbcDriver;

    // Private constructor
    private DataManager(String jdbcDriver, String jdbcUrl, String jdbcUser, String jdbcPassword) {
        this.jdbcDriver = jdbcDriver;
        this.jdbcUrl = jdbcUrl;
        this.jdbcUser = jdbcUser;
        this.jdbcPassword = jdbcPassword;
    }

    /**
     * Initialize or obtain singleton instance.
     * Call with DB details the first time. Subsequent calls ignore params and return existing instance.
     */
    public static DataManager getInstance(String jdbcDriver, String jdbcUrl, String jdbcUser, String jdbcPassword) {
        if (instance == null) {
            synchronized (DataManager.class) {
                if (instance == null) {
                    instance = new DataManager(jdbcDriver, jdbcUrl, jdbcUser, jdbcPassword);
                }
            }
        }
        return instance;
    }

    /**
     * Convenience getter when already initialized.
     */
    public static DataManager getInstance() throws DataException {
        if (instance == null) {
            throw new DataException("DataManager not initialized. Call getInstance(driver,url,user,password) first.");
        }
        return instance;
    }

    /**
     * Initialize DataManager from conf.json (Gson -> Credentials).
     * Example conf.json structure:
     * {
     *   "jdbcDriver": "...",
     *   "connectionURL": "...",
     *   "username": "...",
     *   "password": "..."
     * }
     */
    public static void initFromConf(File confJson) throws DataException {
        if (confJson == null || !confJson.exists()) {
            throw new DataException("conf.json not found: " + (confJson == null ? "null" : confJson.getAbsolutePath()));
        }
        try (RandomAccessFile raf = new RandomAccessFile(confJson, "r")) {
            StringBuilder sb = new StringBuilder();
            while (raf.getFilePointer() < raf.length()) {
                sb.append(raf.readLine());
            }
            String json = sb.toString();
            Gson gson = new Gson();
            com.mg.orm.pojo.Credentials credentials = gson.fromJson(json, com.mg.orm.pojo.Credentials.class);
            if (credentials == null) throw new DataException("Could not parse conf.json");
            if (credentials.jdbcDriver == null || credentials.connectionURL == null) {
                throw new DataException("conf.json missing required JDBC properties");
            }
            getInstance(credentials.jdbcDriver, credentials.connectionURL, credentials.username, credentials.password);
        } catch (Exception e) {
            throw new DataException("Failed to initialize from conf.json: " + e.getMessage());
        }
    }

    // Opens a connection and begins a transaction (setAutoCommit(false))
    public void begin() throws DataException {
        try {
            if (connection != null && !connection.isClosed()) {
                // already in a transaction
                return;
            }
            Class.forName(jdbcDriver);
            connection = DriverManager.getConnection(jdbcUrl, jdbcUser, jdbcPassword);
            connection.setAutoCommit(false);
        } catch (Exception e) {
            throw new DataException("Failed to begin transaction: " + e.getMessage());
        }
    }

    // Commits and closes connection
    public void end() throws DataException {
        try {
            if (connection == null || connection.isClosed()) return;
            connection.commit();
        } catch (SQLException e) {
            try { if (connection != null) connection.rollback(); } catch (SQLException ignored) {}
            throw new DataException("Failed to commit transaction: " + e.getMessage());
        } finally {
            try { if (connection != null) connection.close(); } catch (SQLException ignored) {}
            connection = null;
        }
    }

    // Rollback and close (helper)
    public void rollback() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.rollback();
                connection.close();
            }
        } catch (SQLException ignored) {}
        connection = null;
    }

    /**
     * Save an object (INSERT). Skips default-valued fields (primitive 0/false or null).
     * Checks foreign-key existence if @ForeignKey is present on a field.
     */
    public void save(Object object) throws DataException {
        if (object == null) throw new DataException("Cannot save null object.");
        try {
            if (connection == null || connection.isClosed()) {
                throw new DataException("No active transaction. Call begin() before save().");
            }

            Class<?> cls = object.getClass();
            Table tableAnn = cls.getAnnotation(Table.class);
            if (tableAnn == null || tableAnn.name().trim().isEmpty()) {
                throw new DataException("Class " + cls.getName() + " has no @Table annotation.");
            }
            String tableName = tableAnn.name();

            List<String> columns = new ArrayList<>();
            List<Object> values = new ArrayList<>();
            String pkColumnName = null;
            boolean pkAutoIncrement = false;

            Field[] fields = cls.getDeclaredFields();
            for (Field f : fields) {
                f.setAccessible(true);

                Column colAnn = f.getAnnotation(Column.class);
                if (colAnn == null) continue;

                String columnName = colAnn.name();
                Object value = f.get(object);
                Class<?> fieldType = f.getType();

                if (f.isAnnotationPresent(PrimaryKey.class)) {
                    pkColumnName = columnName;
                }
                if (f.isAnnotationPresent(AutoIncrement.class)) {
                    pkAutoIncrement = true;
                }

                if (isDefaultValue(fieldType, value)) {
                    continue;
                }

                // Foreign key validation (if present)
                ForeignKey fk = f.getAnnotation(ForeignKey.class);
                if (fk != null) {
                    String parentTable = fk.parent();
                    String parentColumn = fk.column(); // correct spelling

                    if (parentTable == null || parentTable.trim().isEmpty() ||
                        parentColumn == null || parentColumn.trim().isEmpty()) {
                        throw new DataException("@ForeignKey on " + f.getName() + " is missing parent or column");
                    }

                    String checkSql = "SELECT 1 FROM " + parentTable + " WHERE " + parentColumn + " = ?";
                    try (PreparedStatement ps = connection.prepareStatement(checkSql)) {
                        ps.setMaxRows(1);           // avoid DB-specific LIMIT usage
                        ps.setObject(1, value);
                        try (ResultSet rs = ps.executeQuery()) {
                            if (!rs.next()) {
                                throw new DataException("Foreign key constraint failed: value '" + value +
                                        "' for column '" + columnName + "' does not exist in parent table '" + parentTable + "'.");
                            }
                        }
                    }
                }

                columns.add(columnName);
                values.add(value);
            }

            if (columns.isEmpty()) {
                if (pkAutoIncrement && pkColumnName != null) {
                    // Some DBs accept "DEFAULT VALUES", others don't. Keep as-is; if your DB needs a different form change here.
                    String sql = "INSERT INTO " + tableName + " DEFAULT VALUES";
                    try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                        ps.executeUpdate();
                        if (pkAutoIncrement) {
                            try (ResultSet gk = ps.getGeneratedKeys()) {
                                if (gk.next()) {
                                    Object generated = gk.getObject(1);
                                    Field pkField = findFieldForColumn(cls, pkColumnName);
                                    if (pkField != null) {
                                        pkField.setAccessible(true);
                                        pkField.set(object, convertValueToFieldType(generated, pkField.getType()));
                                    }
                                }
                            }
                        }
                    }
                    return;
                } else {
                    throw new DataException("No columns to insert for " + cls.getName() + " (all defaults).");
                }
            }

            StringBuilder sbCols = new StringBuilder();
            StringBuilder sbPlaceholders = new StringBuilder();
            for (int i = 0; i < columns.size(); i++) {
                if (i > 0) { sbCols.append(", "); sbPlaceholders.append(", "); }
                sbCols.append(columns.get(i));
                sbPlaceholders.append("?");
            }
            String insertSql = "INSERT INTO " + tableName + " (" + sbCols.toString() + ") VALUES (" + sbPlaceholders.toString() + ")";

            try (PreparedStatement ps = connection.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
                for (int i = 0; i < values.size(); i++) {
                    ps.setObject(i + 1, values.get(i));
                }
                int affected = ps.executeUpdate();
                if (affected == 0) {
                    throw new DataException("Insert failed, no rows affected.");
                }

                if (pkAutoIncrement && pkColumnName != null) {
                    try (ResultSet gk = ps.getGeneratedKeys()) {
                        if (gk.next()) {
                            Object generated = gk.getObject(1);
                            Field pkField = findFieldForColumn(cls, pkColumnName);
                            if (pkField != null) {
                                pkField.setAccessible(true);
                                pkField.set(object, convertValueToFieldType(generated, pkField.getType()));
                            }
                        }
                    }
                }
            }

        } catch (DataException de) {
            throw de;
        } catch (Exception ex) {
            rollback();
            throw new DataException("Save failed: " + ex.getMessage());
        }
    }

    // update/delete are same as your version; keep them or paste back if you prefer.
    // (Omitted here for brevity since your earlier versions are OK; keep them in your file.)

    // ----------------- Helpers -----------------
    private boolean isDefaultValue(Class<?> type, Object value) {
        if (value == null) return true;
        if (type.isPrimitive()) {
            if (type == boolean.class) return Boolean.FALSE.equals(value) || (Boolean) value == false;
            if (type == char.class) return ((Character) value) == '\u0000';
            if (type == byte.class) return ((Byte) value) == (byte) 0;
            if (type == short.class) return ((Short) value) == (short) 0;
            if (type == int.class) return ((Integer) value) == 0;
            if (type == long.class) return ((Long) value) == 0L;
            if (type == float.class) return ((Float) value) == 0f;
            if (type == double.class) return ((Double) value) == 0d;
        } else {
            return false;
        }
        return false;
    }

    private Field findFieldForColumn(Class<?> cls, String columnName) {
        for (Field f : cls.getDeclaredFields()) {
            Column col = f.getAnnotation(Column.class);
            if (col != null && col.name().equals(columnName)) return f;
        }
        return null;
    }

    private Object convertValueToFieldType(Object value, Class<?> fieldType) {
        if (value == null) return null;
        if (fieldType.isAssignableFrom(value.getClass())) return value;
        if (fieldType == int.class || fieldType == Integer.class) return ((Number) value).intValue();
        if (fieldType == long.class || fieldType == Long.class) return ((Number) value).longValue();
        if (fieldType == double.class || fieldType == Double.class) return ((Number) value).doubleValue();
        if (fieldType == float.class || fieldType == Float.class) return ((Number) value).floatValue();
        if (fieldType == boolean.class || fieldType == Boolean.class) return Boolean.valueOf(value.toString());
        if (fieldType == String.class) return value.toString();
        return value;
    }
}
