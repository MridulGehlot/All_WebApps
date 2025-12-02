package com.mg.blog.servlets;
import javax.servlet.*;
import javax.servlet.http.*;
import com.mg.blog.dl.*;
import java.sql.*;
import java.io.*;
import com.google.gson.*;
public class Login extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
PrintWriter pw=response.getWriter();
response.setContentType("application/json");
response.setCharacterEncoding("utf-8");
Gson gson=new Gson();
String username=request.getParameter("username");
String password=request.getParameter("password");
System.out.println("Username - "+username);
System.out.println("Password - "+password);
Connection c=DAOConnection.getConnection();
PreparedStatement ps=c.prepareStatement("select password from users where username=?");
ps.setString(1,username);
ResultSet rs=ps.executeQuery();
String pwd=null;
if(rs.next())
{
pwd=rs.getString("password");
rs.close();
ps.close();
c.close();
}
if(pwd!=null && pwd.equals(password))
{
System.out.println("Success");
HttpSession session=request.getSession();
session.setAttribute("username",username);
String res="Logged In Successfully";
String jsonString=gson.toJson(res);
pw.print(jsonString);
pw.flush();
}
//incorrect password
else
{
String res="Invalid Credentials";
String jsonString=gson.toJson(res);
pw.print(jsonString);
pw.flush();
}
}catch(Exception e)
{
System.out.println(e); //Remove After Testing
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
System.out.println("Via Post Request");
doGet(request,response);
}
}