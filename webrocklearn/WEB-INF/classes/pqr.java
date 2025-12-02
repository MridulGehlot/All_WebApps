import javax.servlet.*;
import javax.servlet.http.*;
public class pqr extends HttpServlet
{
public pqr()
{
System.out.println("Object of PQR Servlet is Created");
}
public void init(ServletConfig config) throws ServletException
{
super.init(config);
System.out.println("init got called");
ServletContext sc=getServletContext();
sc.setAttribute("country2","Australia");
}
}