import javax.servlet.http.*;
import javax.servlet.*;
public class aaa extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
ServletContext context=getServletContext();
System.out.println("I am in aaa servlet");
System.out.println("Value of city1 - "+context.getInitParameter("City1"));
System.out.println("Country - "+context.getAttribute("country1"));
System.out.println("Country - "+context.getAttribute("country2"));
}
}