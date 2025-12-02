package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import com.mg.hr.dl.exceptions.*;
import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.text.*;
public class ConfirmDeleteEmployee extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
PrintWriter pw=response.getWriter();
response.setContentType("text/html");
String employeeId=request.getParameter("employeeId");

EmployeeDTO employeeDTO=new EmployeeDAO().getByEmployeeId(employeeId);

pw.println("<!DOCTYPE HTML>");
pw.println("<html>");
pw.println("<head>");
pw.println("<meta chraset='utf-8'>");
pw.println("<title>HR Application</title>");
pw.println("<script>");
pw.println("function cancelDeletion()");
pw.println("{");
pw.println("document.getElementById('cancelDeletionForm').submit();");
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
pw.println("<b>Employees</b><br><br>");
pw.println("<a href='/styleone'>Home</a><br>");
pw.println("</div>");
pw.println("<!-- Left Panel End -->");
pw.println("<!-- Right Panel Start -->");
pw.println("<div style='border:1px solid black;height:60vh;margin-left:105px;margin-right:5px;margin-top:5px;margin-bottom:5px;padding:5px;'>");
pw.println("<h1>Employee (Delete Module)</h1>");
pw.println("<form method='post' action='/styleone/deleteEmployee'>");
System.out.println("in confirm - "+employeeId);
pw.println("<input type='hidden' id='employeeId' name='employeeId' value='"+employeeId+"'>");
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
pw.println("<b>Name : "+employeeDTO.getName()+"</b><br>");
pw.println("<b>Designation : "+employeeDTO.getDesignation()+"</b><br>");
pw.println("<b>Date Of Birth : "+sdf.format(employeeDTO.getDateOfBirth())+"</b><br>");
if(employeeDTO.getGender().equals("M")) pw.println("<b>Gender : Male</b><br>");
else pw.println("<b>Gender : Female</b><br>");
if(employeeDTO.getIsIndian()) pw.println("<b>Indian : Yes</b><br>");
else pw.println("<b>Indian : No</b><br>");

pw.println("<b>Basic Salary : "+(employeeDTO.getBasicSalary()).toPlainString()+"</b><br>");
pw.println("<b>PAN Number : "+employeeDTO.getPANNumber()+"</b><br>");
pw.println("<b>Aadhar Card Number : "+employeeDTO.getAadharCardNumber()+"</b><br>");

pw.println("<p>Are You Sure Want To Delete This Designation?</p><br>");
pw.println("<button type='submit'>Delete</button>");
pw.println("<button type='button' onclick='cancelDeletion()'>Cancel</button>");
pw.println("</form>");
pw.println("</div>");
pw.println("<form id='cancelDeletionForm' action='/styleone/employeesView'>");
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

}catch(Exception e)
{
System.out.println(e); //remove after testing
try
{
request.getRequestDispatcher("/employeesView").forward(request, response);
}catch(Exception ee)
{
System.out.println(ee); //remove after testing
}
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
doGet(request,response);
}
}