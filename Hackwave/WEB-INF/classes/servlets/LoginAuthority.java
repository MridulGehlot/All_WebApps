package servlets;
import javax.servlet.*;
import javax.servlet.http.*;
import dl.*;
import java.sql.*;
import java.io.*;
public class LoginAuthority extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
RequestDispatcher rd=request.getRequestDispatcher("/index.jsp");
try
{
String username=request.getParameter("email");
String password=request.getParameter("password");
System.out.println("Username - "+username);
System.out.println("Password - "+password);
Connection c=DAOConnection.getConnection();
PreparedStatement ps=c.prepareStatement("select password from authorities where email=?");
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
rd=request.getRequestDispatcher("/authorityPortal.html");
try
{
System.out.println("going ");
rd.forward(request,response);
return;
}catch(Exception ee)
{
//do nothing
System.out.println("cool");
}
}
try
{
rd.forward(request,response);
return;
}catch(Exception ee)
{
//do nothing
}
}catch(Exception e)
{
System.out.println(e); //Remove After Testing
try
{
rd.forward(request,response);
}catch(Exception ee)
{
//do nothing
}
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
doGet(request,response);
}
}