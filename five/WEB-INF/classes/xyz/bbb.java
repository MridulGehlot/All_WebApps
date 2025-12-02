package xyz;
import java.io.*;
import javax.servlet.*;
import java.net.*;
import javax.servlet.http.*;
public class bbb extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
String name=request.getParameter("nm");
String city=request.getParameter("ct");
System.out.println("Inside bbb");
System.out.println("name = "+name);
System.out.println("city = "+city);
response.setContentType("text/html");

HttpSession ss=request.getSession();
ss.setAttribute("name",name);
ss.setAttribute("city",city);
ss.setMaxInactiveInterval(20);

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
pw.println("<a href='/five/ccc'>Save</a>");
pw.println("</body>");
pw.println("</html>");
}catch(Exception e)
{
System.out.println(e);
}
}
}