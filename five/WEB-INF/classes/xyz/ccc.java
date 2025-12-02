package xyz;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.net.*;
public class ccc extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
String name="";
String city="";

HttpSession ss=request.getSession(false);
if(ss==null)
{
System.out.println("no Object Present it maybe deleted");
}
name=(String)ss.getAttribute("name");
city=(String)ss.getAttribute("city");

System.out.println("Inside ccc");
System.out.println("name = "+name);
System.out.println("city = "+city);
response.setContentType("text/html");
PrintWriter pw=response.getWriter();
pw.println("<!DOCTYPE html>");
pw.println("<html>");
pw.println("<head>");
pw.println("<meta charset='utf-8'>");
pw.println("<title>My Fifth Web Application</title>");
pw.println("</head>");
pw.println("<body>");
pw.println("<h1>Name : "+name+"</h1><br>");
pw.println("<h1>City : "+city+"</h1><br>");
pw.println("<a href='/five/index.html'>Data Saved</a>");
pw.println("</body>");
pw.println("</html>");
}catch(Exception e)
{
System.out.println(e);
}
}
}