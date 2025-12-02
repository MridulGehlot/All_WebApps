package servlets;
import javax.servlet.*;
import javax.servlet.http.*;
import dl.*;
import java.sql.*;
public class RegisterAuthority extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
RequestDispatcher rd=request.getRequestDispatcher("/index.jsp");
try
{
String email=request.getParameter("email");
String password=request.getParameter("password");
String name=request.getParameter("name");
String location=request.getParameter("location");
String phone_number=request.getParameter("phoneNumber");

System.out.println(email+" "+password+" "+name+" "+location+" "+phone_number);

Connection c=DAOConnection.getConnection();
PreparedStatement ps=c.prepareStatement("insert into authorities (name,location,phone_number,email,password) values(?,?,?,?,?)");
ps.setString(1,name);
ps.setString(2,location);
ps.setString(3,phone_number);
ps.setString(4,email);
ps.setString(5,password);
ps.executeUpdate();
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