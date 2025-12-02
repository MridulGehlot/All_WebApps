package servlets;
import javax.servlet.*;
import java.util.*;
import javax.servlet.http.*;
import dl.*;
import java.sql.*;
import java.io.*;
import com.google.gson.*;
public class GetComplaints extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
Connection c=DAOConnection.getConnection();
PreparedStatement ps=c.prepareStatement("select complain from complaints");
ResultSet rs=ps.executeQuery();
List<String> data=new ArrayList<>();
while(rs.next())
{
data.add(rs.getString("complain").trim());
}
rs.close();
ps.close();
c.close();
Gson g=new Gson();
String jsonString=g.toJson(data);
PrintWriter pw=response.getWriter();
pw.print(jsonString);
pw.flush();
}catch(Exception e)
{
System.out.println(e); //Remove After Testing
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
doGet(request,response);
}
}