package dl;
import java.sql.*;
public class DAOConnection
{
private DAOConnection(){}
public static Connection getConnection() throws Exception
{
Connection c=null;
try
{
Class.forName("com.mysql.cj.jdbc.Driver");
c=DriverManager.getConnection("jdbc:mysql://localhost:3307/hackwave","mg","mg");
}catch(Exception e)
{
System.out.println(e.getMessage());
}
return c;
}
}