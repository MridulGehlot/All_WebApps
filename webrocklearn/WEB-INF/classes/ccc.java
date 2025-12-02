import javax.servlet.http.*;
import javax.servlet.*;
public class ccc extends HttpServlet
{
private String distance;
public void init(ServletConfig config) throws ServletException
{
super.init(config);
this.distance=config.getInitParameter("distance");
}
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
ServletContext context=getServletContext();
System.out.println("I am in ccc servlet");
System.out.println("Value of city1 - "+context.getInitParameter("City1"));
System.out.println("Value of distance - "+distance);
}
}