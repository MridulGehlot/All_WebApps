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
Cookie cookies[]=request.getCookies();
if(cookies!=null)
{
Cookie c;
for(int x=0;x<cookies.length;x++)
{
c=cookies[x];
if(c.getName().equals("name")) name=c.getValue();
if(c.getName().equals("city")) city=c.getValue();
}
}
name=URLDecoder.decode(name);
city=URLDecoder.decode(city);
System.out.println("Inside ccc");
System.out.println("name = "+name);
System.out.println("city = "+city);
response.setContentType("text/html");
PrintWriter pw=response.getWriter();
pw.println("<!DOCTYPE html>");
pw.println("<html>");
pw.println("<head>");
pw.println("<meta charset='utf-8'>");
pw.println("<title>My Fourth Web Application</title>");
pw.println("</head>");
pw.println("<body>");
pw.println("<h1>Name : "+name+"</h1><br>");
pw.println("<h1>City : "+city+"</h1><br>");
pw.println("<a href='/four/index.html'>Data Saved</a>");
pw.println("</body>");
pw.println("</html>");
}catch(Exception e)
{
System.out.println(e);
}
}
}