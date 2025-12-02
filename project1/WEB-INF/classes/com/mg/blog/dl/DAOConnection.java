package com.mg.blog.dl;
import java.sql.*;
public class DAOConnection
{
private DAOConnection(){};
public static Connection getConnection() throws DAOException
{
Connection c=null;
try
{
Class.forName("com.mysql.cj.jdbc.Driver");
c=DriverManager.getConnection("jdbc:mysql://localhost:3307/project1","user","user");
}catch(Exception e)
{
System.out.println(e);
}
return c;
}
}