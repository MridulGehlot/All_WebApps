import javax.servlet.*;
import javax.servlet.http.*;
public class xyz extends HttpServlet
{
public xyz()
{
System.out.println("Object of XYZ Servlet is Created");
}
public void init(ServletConfig config) throws ServletException
{
super.init(config);
System.out.println("init got called");
ServletContext sc=getServletContext();
sc.setAttribute("country1","India");
}
}