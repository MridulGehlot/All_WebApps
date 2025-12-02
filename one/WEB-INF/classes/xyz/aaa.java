package xyz;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class aaa extends HttpServlet
{
public void doGet(HttpServletRequest rq,HttpServletResponse rp)
{
try
{
String nn=rq.getParameter("nm");
String cc=rq.getParameter("ct");
String gg=rq.getParameter("gdr");
System.out.println("Data Arrived");
System.out.println("Name = "+nn);
System.out.println("City = "+cc);
System.out.println("Gender = "+gg);
rp.setContentType("text/html");
PrintWriter pw=rp.getWriter();
pw.println("<!DOCTYPE html>");
pw.println("<html lang='en'>");
pw.println("<head>");
pw.println("<meta charset='utf-8'>");
pw.println("<title>My First Web Application</title>");
pw.println("</head>");
pw.println("<body>");
pw.println("<h3>Data Saved</h3>");
pw.println("<form action='/one/index.html'>");
pw.println("<button type='submit'>OK</button>");
pw.println("</form>");
pw.println("</body>");
pw.println("</html>");
}catch(Exception e)
{
System.out.println(e);
}
}
}