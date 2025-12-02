package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import com.mg.hr.dl.exceptions.*;
import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.text.*;
public class DeleteEmployee extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
PrintWriter pw=null;
try
{
pw=response.getWriter();
response.setContentType("text/html");

String employeeId=request.getParameter("employeeId");
if(employeeId==null) System.out.println("Employee Id is NUll");
else System.out.println("Employee id - "+employeeId);

EmployeeDAO employeeDAO=new EmployeeDAO();
employeeDAO.deleteByEmployeeId(employeeId);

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
pw.println("<h1>Employee Deleted</h1>");
pw.println("<form action='/styleone/employeesView'>");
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
response.setContentType("text/html");
PrintWriter pw=response.getWriter();
List<EmployeeDTO> employees=new EmployeeDAO().getAll();

pw.println("<!DOCTYPE HTML>");
pw.println("<html>");
pw.println("<head>");
pw.println("<meta chraset='utf-8'>");
pw.println("<title>HR Application</title>");
pw.println("<script>");
pw.println("selectedRow=null;");
pw.println("function Employee()");
pw.println("{");
pw.println("this.employeeId=null;");
pw.println("this.name=null;");
pw.println("this.designationCode=0;");
pw.println("this.designation=null;");
pw.println("this.dateOfBirth=null;");
pw.println("this.gender=null;");
pw.println("this.isIndian=null;");
pw.println("this.basicSalary=null;");
pw.println("this.panNumber=null;");
pw.println("this.aadharNumber=null;");
pw.println("}");
pw.println("var employees=[];");
int i=0;
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
for(EmployeeDTO emp:employees)
{
pw.println("var employee=new Employee();");
pw.println("employee.employeeId='"+emp.getEmployeeId()+"';");
pw.println("employee.name='"+emp.getName()+"';");
pw.println("employee.designationCode='"+emp.getDesignationCode()+"';");
pw.println("employee.designation='"+emp.getDesignation()+"';");
pw.println("employee.dateOfBirth='"+sdf.format(emp.getDateOfBirth())+"';");
pw.println("employee.gender='"+emp.getGender()+"';");
pw.println("employee.isIndian="+emp.getIsIndian()+";");
pw.println("employee.basicSalary="+emp.getBasicSalary().toPlainString()+";");
pw.println("employee.panNumber='"+emp.getPANNumber()+"';");
pw.println("employee.aadharNumber='"+emp.getAadharCardNumber()+"';");
pw.println("employees["+i+"]=employee;");
i++;
}
pw.println("function selectEmployee(row,id)");
pw.println("{");
pw.println("if(selectedRow==row) return;");
pw.println("if(selectedRow!=null)");
pw.println("{");
pw.println("selectedRow.style.background='white';");
pw.println("selectedRow.style.color='black';");
pw.println("}");
pw.println("selectedRow=row;");
pw.println("row.style.background='#7c7b7b';");
pw.println("row.style.color='white';");
pw.println("var i;");
pw.println("for(i=0;i<employees.length;i++)");
pw.println("{");
pw.println("if(employees[i].employeeId==id) break;");
pw.println("}");
pw.println("var emp=employees[i];");
pw.println("document.getElementById('detailsPanel_EmployeeID').innerHTML=emp.employeeId;");
pw.println("document.getElementById('detailsPanel_Name').innerHTML=emp.name;");
pw.println("document.getElementById('detailsPanel_Designation').innerHTML=emp.designation;");
pw.println("document.getElementById('detailsPanel_DateOfBirth').innerHTML=emp.dateOfBirth;");
pw.println("document.getElementById('detailsPanel_Gender').innerHTML=emp.gender;");
pw.println("if(emp.isIndian==true)document.getElementById('detailsPanel_IsIndian').innerHTML='Yes';");
pw.println("else document.getElementById('detailsPanel_IsIndian').innerHTML='No';");
pw.println("");
pw.println("document.getElementById('detailsPanel_BasicSalary').innerHTML=emp.basicSalary;");
pw.println("document.getElementById('detailsPanel_PANNumber').innerHTML=emp.panNumber;");
pw.println("document.getElementById('detailsPanel_AadharNumber').innerHTML=emp.aadharNumber;");
pw.println("}");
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
pw.println("<a href='/styleone/designationsView'>Designation</a><br>");
pw.println("<b>Employee</b><br>");
pw.println("<a href='/styleone/index.html'>Home</a>");
pw.println("</div>");
pw.println("<!-- Left Panel End -->");
pw.println("<!-- Right Panel Start -->");
pw.println("<div style='border:1px solid black;height:60vh;margin-left:105px;margin-right:5px;margin-top:5px;margin-bottom:5px;padding:5px;'>");
pw.println("<h1>Employees</h1>");
pw.println("<div style='border:1px solid black;height:25vh;margin-left:5px;margin-right:5px;margin-top:2px;margin-bottom:5px;padding:5px;overflow:scroll;'>");
pw.println("<table border='1' style='width:50vw;'>");
pw.println("<tr>");
pw.println("<td colspan='6' style='text-align:right;'><a href='/styleone/getEmployeeAddForm'>Add New Employee</a></td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<th>S.No.</th>");
pw.println("<th>Id.</th>");
pw.println("<th>Name</th>");
pw.println("<th>Designation</th>");
pw.println("<th>Edit</th>");
pw.println("<th>Delete</th>");
pw.println("</tr>");
i=1;
for(EmployeeDTO emp:employees)
{
pw.println("<tr style='cursor:pointer' onclick='selectEmployee(this,\""+emp.getEmployeeId()+"\")'>");
pw.println("<td style='text-align:right;'>"+i+"</td>");
pw.println("<td>"+emp.getEmployeeId()+"</td>");
pw.println("<td>"+emp.getName()+"</td>");
pw.println("<td>"+emp.getDesignation()+"</td>");
pw.println("<td style='text-align:center;'><a href='/styleone/editEmployee?employeeId="+emp.getEmployeeId()+"'>Edit</a></td>");
pw.println("<td style='text-align:center;'><a href='/styleone/confirmDeleteEmployee?employeeId="+emp.getEmployeeId()+"'>Delete</a></td>");
pw.println("</tr>");
i++;
}
pw.println("</table>");
pw.println("</div>");
pw.println("<div style='border:1px solid Black;height:auto;width:auto;margin-top:5px;margin-left:5px;margin-right:5px;margin-bottom:5px;'>");
pw.println("");
pw.println("<!--Commented Details");
pw.println("<label style='background-color:#7c7b7b;color:white;margin-left:5px;margin-top:5px;padding:10px;display:inline-block;'>Details</label>");
pw.println("Ends Here-->");
pw.println("");
pw.println("<h2 style='background-color:#7c7b7b;color:white;margin-left:5px;margin-top:5px;padding:5px;display:inline-block;'>Details</h2>");
pw.println("");
pw.println("<table style='width:100%'>");
pw.println("<tr>");
pw.println("<td>Employee ID : <span id='detailsPanel_EmployeeID'></span></td>");
pw.println("<td>Name : <span id='detailsPanel_Name'></span></td>");
pw.println("<td>Designation : <span id='detailsPanel_Designation'></span></td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Date Of Birth : <span id='detailsPanel_DateOfBirth'></span></td>");
pw.println("<td>Gender : <span id='detailsPanel_Gender'></span></td>");
pw.println("<td>Is Indian : <span id='detailsPanel_IsIndian'></span></td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Basic Salary : <span id='detailsPanel_BasicSalary'></span></td>");
pw.println("<td>PAN Number : <span id='detailsPanel_PANNumber'></span></td>");
pw.println("<td>Aadhar Number : <span id='detailsPanel_AadharNumber'></span></td>");
pw.println("</tr>");
pw.println("</table>");
pw.println("</div>");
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