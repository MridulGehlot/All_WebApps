package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import com.mg.hr.dl.exceptions.*;
import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class UpdateDesignation extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
PrintWriter pw=null;
DesignationDTO designationDTO=null;
int code=0;
try
{
String title=null;
pw=response.getWriter();
response.setContentType("text/html");
try
{
title=request.getParameter("title");
code=Integer.parseInt(request.getParameter("code"));
}catch(NumberFormatException nfe)
{
request.getRequestDispatcher("/designationsView").forward(request, response);
return;
}catch(NullPointerException n)
{
request.getRequestDispatcher("/designationsView").forward(request, response);
return;
}

designationDTO=new DesignationDTO();
designationDTO.setCode(code);
designationDTO.setTitle(title);
DesignationDAO designationDAO=new DesignationDAO();
designationDAO.update(designationDTO);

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
pw.println("<h1>Designation Updated</h1>");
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

pw.println("<!DOCTYPE HTML>");
pw.println("<html>");
pw.println("<head>");
pw.println("<meta chraset='utf-8'>");
pw.println("<title>HR Application</title>");
pw.println("<script>");
pw.println("function cancelUpdation()");
pw.println("{");
pw.println("document.getElementById('cancelUpdationForm').submit();");
pw.println("}");
pw.println("function validate(frm)");
pw.println("{");
pw.println("var title=frm.title.value.trim();");
pw.println("var error=document.getElementById('titleErrorSection');");
pw.println("if(title.length==0)");
pw.println("{");
pw.println("error.innerHTML='Title Required';");
pw.println("frm.title.focus();");
pw.println("return false;");
pw.println("}");
pw.println("return true;");
pw.println("}");
pw.println("</script>");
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
pw.println("<h1>Designation (Edit Module)</h1>");
pw.println("<form method='post' action='/styleone/updateDesignation' onsubmit='return validate(this)'>");
pw.println("Designation");
pw.println("<input type='hidden' id='code' name='code' value='"+code+"'>");
pw.println("<input type='text' id='title' name='title' maxlength='35' size='36' value='"+designationDTO.getTitle()+"'>");
pw.println("<span id='titleErrorSection' style='color:red'>"+e.getMessage()+"</span><br>");
pw.println("<button type='submit'>Update</button>");
pw.println("<button type='button' onclick='cancelUpdation()'>Cancel</button>");
pw.println("</form>");
pw.println("</div>");
pw.println("<form id='cancelUpdationForm' action='/styleone/designationsView'>");
pw.println("</form>");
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

}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
doGet(request,response);
}
}