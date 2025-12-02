package pqr;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class aaa extends HttpServlet
{
public void doGet(HttpServletRequest rq,HttpServletResponse rs)
{
try
{
String id=rq.getParameter("email-id");
String password=rq.getParameter("email-password");
System.out.println("Data Saved");
System.out.println("Email Id = "+id);
System.out.println("Password = "+password);
PrintWriter pw=rs.getWriter();
rs.setContentType("text/html");
pw.println("<!DOCTYPE html>");
pw.println("<html>");
pw.println("<head>");
pw.println("<meta charset='utf-8'>");
pw.println("<title>My Second Web Application</title>");
pw.println("</head>");
pw.println("<body>");
pw.println("<center>");
pw.println("<h1 style='color:green'>SuccessFully Signed Up</h1>");
pw.println("<br><br>");
pw.println("<a href='/two/index.html'>Ok</a>");
pw.println("</center>");
pw.println("</body>");
pw.println("</html>");
}catch(Exception e)
{
System.out.println(e);
}
}
}