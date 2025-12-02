import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import com.google.gson.*;
public class Servlet extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
String age=request.getParameter("age");
BufferedReader br=request.getReader();
StringBuffer sb=new StringBuffer();
String line;
while(true)
{
line=br.readLine();
if(line==null) break;
sb.append(line);
}
if(sb.length()>0)
{
String jsonString=sb.toString();
Customer c=new Gson().fromJson(jsonString,Customer.class);
System.out.println("Customer Name - "+c.name);
System.out.println("Age - "+c.age);
}
System.out.println("Age - "+age);
PrintWriter pw=response.getWriter();
pw.print("Working");
}catch(Exception e)
{
System.out.println(e);
}

}
}