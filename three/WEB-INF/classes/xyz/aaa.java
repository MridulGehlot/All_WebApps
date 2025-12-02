package xyz;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class aaa extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
String name=request.getParameter("nm");
System.out.println("Inside aaa");
System.out.println("name = "+name);
response.setContentType("text/html");
PrintWriter pw=response.getWriter();
pw.println("<!DOCTYPE html>");
pw.println("<html>");
pw.println("<head>");
pw.println("<meta charset='utf-8'>");
pw.println("<title>My Third Web Application</title>");
pw.println("</head>");
pw.println("<body>");
pw.println("<form action='/three/bbb'>");
pw.println("<input type='hidden' id='nm' name='nm' value='"+name+"'>");
pw.println("City ");
pw.println("<input type='text' id='ct' name='ct'><br>");
pw.println("<button type='submit'>Save</button>");
pw.println("</form>");
pw.println("</body>");
pw.println("</html>");
}catch(Exception e)
{
System.out.println(e);
}
}
}