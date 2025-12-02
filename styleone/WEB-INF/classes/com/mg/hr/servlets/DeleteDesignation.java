package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import com.mg.hr.dl.exceptions.*;
import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class DeleteDesignation extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
PrintWriter pw=null;
int code=0;
try
{
pw=response.getWriter();
response.setContentType("text/html");
try
{
code=Integer.parseInt(request.getParameter("code"));
}catch(NumberFormatException nfe)
{
request.getRequestDispatcher("/designationsView").forward(request, response);
return;
}

DesignationDAO designationDAO=new DesignationDAO();
designationDAO.deleteByCode(code);

pw.println("<!DOCTYPE HTML>");
pw.println("<html>");
pw.println("<head>");
pw.println("<meta chraset='utf-8'>");
pw.println("<title>HR Application</title>");
pw.println("</head>");
pw.println("<body>");
pw.println("<!-- Main Container Starts Here -->");
pw.println("<div style='widht:90vw;height:auto;border:1px solid black'>");
pw.println("<!-- Header Start-->");
pw.println("<div style='margin:5px;widht:90vw;height:auto;border:1px solid black'>");
pw.println("<img src='/styleone/images/logo.png' style='float:left;height:90px'>");
pw.println("<div style='margin-top:20px;margin-bottom:20px;margin-left:20px;font-size:20pt;'>");
pw.println("<h3>MG Companies</h3>");
pw.println("</div>");
pw.println("</div> <!-- Header End-->");
pw.println("<!-- Container Section Starts Here -->");
pw.println("<div style='border:1px solid white;width:98vw;height:auto;margin:5px;'>");
pw.println("<!-- Left Panel Start -->");
pw.println("<div style='border:1px solid black;float:left;height:60vh;margin:5px;padding:5px;'>");
pw.println("<a href='/styleone/designationsView'>Designations</a><br>");
pw.println("<a href='/styleone/employeesView'>Employees</a>");
pw.println("</div>");
pw.println("<!-- Left Panel End -->");
pw.println("<!-- Right Panel Start -->");
pw.println("<div style='border:1px solid black;height:60vh;margin-left:105px;margin-right:5px;margin-top:5px;margin-bottom:5px;padding:5px;'>");
pw.println("<h1>Designation Deleted</h1>");
pw.println("<form action='/styleone/designationsView'>");
pw.println("<button type='submit'>Ok</button>");
pw.println("</form>");
pw.println("</div>");
pw.println("<!-- Right Panel End -->");
pw.println("</div> <!-- Container Ends Here -->");
pw.println("<!-- Footer Starts Here -->");
pw.println("<div style='border:1px solid white;margin:5px;height:auto;'>");
pw.println("<center>");
pw.println("<h3>&copy MGCompanies 2025</h3>");
pw.println("</center>");
pw.println("</div> <!-- Footer Ends Here -->");
pw.println("</div> <!-- Main Container ends Here -->");
pw.println("</body>");
pw.println("</html>");

}catch(Exception e)
{
System.out.println(e); //remove after testing
//send back view
sendBackView(request,response,e);
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
doGet(request,response);
}
public void sendBackView(HttpServletRequest request,HttpServletResponse response,Exception e)
{
try
{
List<DesignationDTO> designations;
DesignationDAO designationDAO=new DesignationDAO();
PrintWriter pw=response.getWriter();
response.setContentType("text/html");
designations=designationDAO.getAll();

//lot of code goes here from DesignationViewTemplate.html
pw.println("<!DOCTYPE HTML>");
pw.println("<html>");
pw.println("<head>");
pw.println("<meta chraset='utf-8'>");
pw.println("<title>HR Application</title>");
pw.println("<script>");
pw.println("alert('"+e.getMessage()+"');");
pw.println("</script>");
pw.println("</head>");
pw.println("<body>");
pw.println("<!-- Main Container Starts Here -->");
pw.println("<div style='widht:90vw;height:auto;border:1px solid black'>");
pw.println("<!-- Header Start-->");
pw.println("<div style='margin:5px;widht:90vw;height:auto;border:1px solid black'>");
pw.println("<a href='/styleone/index.html'><img src='/styleone/images/logo.png' style='float:left;height:90px'></a>");
pw.println("<div style='margin-top:20px;margin-bottom:20px;margin-left:20px;font-size:20pt;'>");
pw.println("<h3>MG Companies</h3>");
pw.println("</div>");
pw.println("</div> <!-- Header End-->");
pw.println("<!-- Container Section Starts Here -->");
pw.println("<div style='border:1px solid white;width:98vw;height:auto;margin:5px;'>");
pw.println("<!-- Left Panel Start -->");
pw.println("<div style='border:1px solid black;float:left;height:60vh;margin:5px;padding:5px;'>");
pw.println("<b>Designation</b><br>");
pw.println("<a href='/styleone/employeesView'>Employee</a><br>");
pw.println("<a href='/styleone/index.html'>Home</a>");
pw.println("</div>");
pw.println("<!-- Left Panel End -->");
pw.println("<!-- Right Panel Start -->");
pw.println("<div style='border:1px solid black;height:60vh;margin-left:105px;margin-right:5px;margin-top:5px;margin-bottom:5px;padding:5px;overflow:scroll;'>");
pw.println("<h1>Designations</h1>");
pw.println("<table border='1' style='width:50vw;'>");
pw.println("<tr>");
pw.println("<td colspan='4' style='text-align:right;'><a href='/styleone/addDesignation.html'>Add New Designation</a></td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<th>S.No.</th>");
pw.println("<th>Designation</th>");
pw.println("<th>Edit</th>");
pw.println("<th>Delete</th>");
pw.println("</tr>");

int code;
String title;
int sno=0;
for(DesignationDTO d:designations)
{
sno++;
code=d.getCode();
title=d.getTitle();
pw.println("<tr>");
pw.println("<td style='text-align:right;'>"+sno+"</td>");
pw.println("<td>"+title+"</td>");
pw.println("<td style='text-align:center;'><a href='/styleone/editDesignation?code="+code+"'>Edit</a></td>");
pw.println("<td style='text-align:center;'><a href='/styleone/confirmDeleteDesignation?code="+code+"'>Delete</a></td>");
pw.println("</tr>");
}

pw.println("</table>");
pw.println("</div>");
pw.println("<!-- Right Panel End -->");
pw.println("</div> <!-- Container Ends Here -->");
pw.println("<!-- Footer Starts Here -->");
pw.println("<div style='border:1px solid black;margin:5px;height:auto;'>");
pw.println("<center>");
pw.println("<h3>&copy MGCompanies 2025</h3>");
pw.println("</center>");
pw.println("</div> <!-- Footer Ends Here -->");
pw.println("</div> <!-- Main Container ends Here -->");
pw.println("</body>");
pw.println("</html>");
}catch(Exception f)
{
System.out.println(f);
}
}
}