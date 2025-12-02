import com.google.gson.*;
import java.io.*;
import java.sql.*;
class eg1psp
{
public static void main(String gg[])
{
try
{
Credentials credentials=null;
try
{
Gson gson=new Gson();
File f=new File("conf.json");
if(f.exists()==false)
{
System.out.println("conf.json Doesn't Exists in this Package");
return;
}
RandomAccessFile raf=new RandomAccessFile(f,"rw");
StringBuffer sb=new StringBuffer();
while(raf.getFilePointer()<raf.length())
{
sb.append(raf.readLine());
}
String jsonString=sb.toString();
credentials=gson.fromJson(jsonString,Credentials.class);
}catch(Exception gsonException)
{
System.out.println("conf.json if malformed");
System.out.println("Issue : "+gsonException);
return;
}
String jdbcDriver=credentials.jdbcDriver;
String connectionURL=credentials.connectionURL;
String username=credentials.username;
String password=credentials.password;
Class.forName(jdbcDriver);
Connection connection=DriverManager.getConnection(connectionURL,username,password);
DatabaseMetaData dmd=connection.getMetaData();

System.out.println("Reading metadata for database : mgschool");

String []types={"TABLE"};
ResultSet rs=dmd.getTables(null,null,"%",types);

while(rs.next())
{
String tableName=rs.getString("TABLE_NAME");
System.out.println("Table Name : "+tableName);
printColumns(dmd,tableName);
printPrimaryKeys(dmd,tableName);
printForeignKeys(dmd,tableName);
}

}catch(Exception e)
{
System.out.println(e);
}
}//main method ends here
public static void printColumns(DatabaseMetaData dmd,String tableName)throws SQLException
{
ResultSet columns=dmd.getColumns(null,null,tableName,null);
while(columns.next())
{
String columnName=columns.getString("COLUMN_NAME");
String columnType=columns.getString("TYPE_NAME");
int columnSize=columns.getInt("COLUMN_SIZE");
String isNullable=columns.getString("IS_NULLABLE");
            System.out.printf("  - %-20s %-15s (%-5d) %s\n", 
                columnName, columnType, columnSize, isNullable.equals("NO") ? "NOT NULL" : "");
}
}

public static void printPrimaryKeys(DatabaseMetaData dmd,String tableName) throws SQLException
{
ResultSet rs=dmd.getPrimaryKeys(null,null,tableName);
boolean hasPrimaryKey=false;
while(rs.next())
{
hasPrimaryKey=true;
String columnName=rs.getString("COLUMN_NAME");
String pkName=rs.getString("PK_NAME");
System.out.printf("  - Column: %s (Constraint Name: %s)\n", columnName, pkName);
}
if (!hasPrimaryKey) {
System.out.println("  - None");
}
}

public static void printForeignKeys(DatabaseMetaData dmd,String tableName) throws SQLException
{
ResultSet rs=dmd.getImportedKeys(null,null,tableName);
boolean hasForeignKeys=false;
while(rs.next())
{
            hasForeignKeys = true;
            String pkTableName = rs.getString("PKTABLE_NAME");
            String fkTableName = rs.getString("FKTABLE_NAME");
            String pkColumnName = rs.getString("PKCOLUMN_NAME");
            String fkColumnName = rs.getString("FKCOLUMN_NAME");
            String fkName = rs.getString("FK_NAME");
            System.out.printf("  - %s.%s -> %s.%s (Constraint Name: %s)\n", 
                fkTableName, fkColumnName, pkTableName, pkColumnName, fkName);
}

        if (!hasForeignKeys) {
            System.out.println("  - None");
        }

}
}