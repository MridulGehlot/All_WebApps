package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import com.mg.hr.dl.exceptions.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.*;
import java.math.*;
import java.text.*;
public class AddEmployee extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
PrintWriter pw=null;
try
{
pw=response.getWriter();
response.setContentType("text/html");

String name=request.getParameter("name");
int designationCode=Integer.parseInt(request.getParameter("designationCode"));
SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
String dateOfBirthString=request.getParameter("dateOfBirth");
Date dateOfBirth=sdf.parse(dateOfBirthString);
String gender=request.getParameter("gender");
Boolean isIndian;
String indian=request.getParameter("isIndian");
if(indian!=null) isIndian=true;
else isIndian=false;
BigDecimal basicSalary=new BigDecimal(request.getParameter("basicSalary"));
String panNumber=request.getParameter("panNumber");
String aadharCardNumber=request.getParameter("aadharCardNumber");

DesignationDAO designationDAO=new DesignationDAO();
EmployeeDAO employeeDAO=new EmployeeDAO();

//validations
try
{
boolean designationCodeExists=designationDAO.designationCodeExists(designationCode);
boolean panNumberExists=employeeDAO.PANNumberExists(panNumber);
boolean aadharCardNumberExists=employeeDAO.aadharCardNumberExists(aadharCardNumber);
if(designationCodeExists==false || panNumberExists==true || aadharCardNumberExists==true)
{
List<DesignationDTO> designations=designationDAO.getAll();
pw.println("<!DOCTYPE HTML>");
pw.println("<html>");
pw.println("<head>");
pw.println("<meta chraset='utf-8'>");
pw.println("<title>HR Application</title>");
pw.println("<script>");
pw.println("function cancelAddition()");
pw.println("{");
pw.println("document.getElementById('cancelAdditionForm').submit();");
pw.println("}");
pw.println("function validate(frm)");
pw.println("{");
pw.println("var firstFieldToFocus=null;");
pw.println("var valid=true;");
pw.println("var name=frm.name.value.trim();");
pw.println("var error=document.getElementById('nameErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(name.length==0)");
pw.println("{");
pw.println("error.innerHTML='Title Required';");
pw.println("firstFieldToFocus=frm.name;");
pw.println("valid=false;");
pw.println("}");
pw.println("var designationCode=frm.designationCode.value;");
pw.println("error=document.getElementById('designationCodeErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(designationCode==-1)");
pw.println("{");
pw.println("error.innerHTML='Select a Designation';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.designationCode;");
pw.println("valid=false;");
pw.println("}");
pw.println("var dateOfBirth=frm.dateOfBirth.value;");
pw.println("error=document.getElementById('dateOfBirthErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(dateOfBirth.length==0)");
pw.println("{");
pw.println("error.innerHTML='Mention Date Of Birth';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.dateOfBirth;");
pw.println("valid=false;");
pw.println("}");
pw.println("var gender=frm.gender.value;");
pw.println("error=document.getElementById('genderErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(gender!='M' && gender!='F')");
pw.println("{");
pw.println("error.innerHTML='Mention Gender';");
pw.println("valid=false;");
pw.println("}");
pw.println("var basicSalary=frm.basicSalary.value.trim();");
pw.println("error=document.getElementById('basicSalaryErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(basicSalary.length==0)");
pw.println("{");
pw.println("error.innerHTML='Required';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.basicSalary;");
pw.println("valid=false;");
pw.println("}");
pw.println("else");
pw.println("{");
pw.println("var arr='0123456789.';");
pw.println("var e=0;");
pw.println("var checkDot=true;");
pw.println("while(e<basicSalary.length)");
pw.println("{");
pw.println("if(arr.indexOf(basicSalary.charAt(e))==-1)");
pw.println("{");
pw.println("error.innerHTML='Invalid Digit';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.basicSalary;");
pw.println("valid=false;");
pw.println("checkDot=false;");
pw.println("}");
pw.println("e++;");
pw.println("}");
pw.println("if(checkDot)");
pw.println("{");
pw.println("var dot=basicSalary.indexOf('.');");
pw.println("if(dot!=-1)");
pw.println("{");
pw.println("var ll=basicSalary.length-dot;");
pw.println("if(ll>3)");
pw.println("{");
pw.println("error.innerHTML='Invalid Digit';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.basicSalary;");
pw.println("valid=false;");
pw.println("}");
pw.println("}");
pw.println("}");
pw.println("}");
pw.println("var panNumber=frm.panNumber.value.trim();");
pw.println("error=document.getElementById('panNumberErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(panNumber.length==0)");
pw.println("{");
pw.println("error.innerHTML='Required';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.panNumber;");
pw.println("valid=false;");
pw.println("}");
pw.println("var aadharCardNumber=frm.aadharCardNumber.value.trim();");
pw.println("error=document.getElementById('aadharCardNumberErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(aadharCardNumber.length==0)");
pw.println("{");
pw.println("error.innerHTML='Required';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.aadharCardNumber;");
pw.println("valid=false;");
pw.println("}");
pw.println("if(firstFieldToFocus!=null)firstFieldToFocus.focus();");
pw.println("return valid;");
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
pw.println("");
pw.println("<!-- Left Panel Start -->");
pw.println("<div style='border:1px solid black;float:left;height:60vh;margin:5px;padding:5px;'>");
pw.println("<a href='/styleone/designationsView'>Designations</a><br>");
pw.println("<a href='/styleone/employeesView'>Employees</a><br><br>");
pw.println("<a href='/styleone/index.html'>Home</a>");
pw.println("</div>");
pw.println("<!-- Left Panel End -->");
pw.println("");
pw.println("<!-- Right Panel Start -->");
pw.println("<div style='border:1px solid black;height:60vh;margin-left:105px;margin-right:5px;margin-top:5px;margin-bottom:5px;padding:5px;'>");
pw.println("<h1>Employee (ADD Module)</h1>");
pw.println("<form method='post' action='/styleone/addEmployee' onsubmit='return validate(this)'>");
pw.println("<table border='0'>");
pw.println("<tr>");
pw.println("<td>Name</td>");
pw.println("<td><input type='text' id='name' name='name' maxlength='50' size='51' value='"+name+"'>");
pw.println("<span id='nameErrorSection' style='color:red'></span></td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Designation</td>");
pw.println("<td>");
pw.println("<select id='designationCode' name='designationCode'>");
pw.println("<option value='-1'>&lt;Select Designation&gt;</option>");
for(DesignationDTO dd:designations)
{
if(designationCode!=dd.getCode())
{
pw.println("<option value='"+dd.getCode()+"'>"+dd.getTitle()+"</option>");
}
else
{
pw.println("<option selected value='"+dd.getCode()+"'>"+dd.getTitle()+"</option>");
}
}
pw.println("</select>");
pw.println("<span id='designationCodeErrorSection' style='color:red'></span>");
pw.println("</td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Date Of Birth</td>");
pw.println("<td><input type='date' id='dateOfBirth' name='dateOfBirth' value='"+sdf.format(dateOfBirth)+"'>");
pw.println("<span id='dateOfBirthErrorSection' style='color:red'></span></td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Gender</td>");
if(gender.equals("M"))
{
pw.println("<td><input checked type='radio' id='male' name='gender' value='M'>Male");
}
else
{
pw.println("<td><input type='radio' id='male' name='gender' value='M'>Male");
}
if(gender.equals("F"))
{
pw.println("<input checked type='radio' id='female' name='gender' value='F'>Female");
}
else
{
pw.println("<input type='radio' id='female' name='gender' value='F'>Female");
}
pw.println("<span id='genderErrorSection' style='color:red'></span></td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Indian ?</td>");
if(isIndian)
{
pw.println("<td><input checked type='checkbox' id='isIndian' name='isIndian'>");
}
else
{
pw.println("<td><input type='checkbox' id='isIndian' name='isIndian'>");
}
pw.println("</td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Basic Salary</td>");
pw.println("<td><input type='text' id='basicSalary' name='basicSalary' style='text-align:right;' maxlength='12' size='13' value='"+basicSalary.toPlainString()+"'>");
pw.println("<span id='basicSalaryErrorSection' style='color:red'></span></td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>PAN Number</td>");
pw.println("<td><input type='text' id='panNumber' name='panNumber' maxlength='15' size='16' value='"+panNumber+"'>");
if(panNumberExists)
{
pw.println("<span id='panNumberErrorSection' style='color:red'>Pan Number Exists.</span></td>");
}
else
{
pw.println("<span id='panNumberErrorSection' style='color:red'></span></td>");
}
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Aadhar Card Number</td>");
pw.println("<td><input type='text' id='aadharCardNumber' name='aadharCardNumber' maxlength='15' size='16' value='"+aadharCardNumber+"'>");
if(aadharCardNumberExists)
{
pw.println("<span id='aadharCardNumberErrorSection' style='color:red'>Aadhar Card Number Exists.</span></td>");
}
else
{
pw.println("<span id='aadharCardNumberErrorSection' style='color:red'></span></td>");
}
pw.println("</tr>");
pw.println("<tr colspan='2'>");
pw.println("<td>");
pw.println("<button type='submit'>Add</button>&nbsp;&nbsp;&nbsp;&nbsp;");
pw.println("<button type='button' onclick='cancelAddition()'>Cancel</button>");
pw.println("</td>");
pw.println("</tr>");
pw.println("</table>");
pw.println("</form>");
pw.println("</div>");
pw.println("<form id='cancelAdditionForm' action='/styleone/employeesView'>");
pw.println("</form>");
pw.println("<!-- Right Panel End -->");
pw.println("");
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
}//sent back add form with error messages
}catch(Exception e)
{
System.out.println(e.getMessage());
}

EmployeeDTO employee=new EmployeeDTO();
employee.setName(name);
employee.setDesignationCode(designationCode);
employee.setDateOfBirth(dateOfBirth);
employee.setGender(gender);
employee.setIsIndian(isIndian);
employee.setBasicSalary(basicSalary);
employee.setPANNumber(panNumber);
employee.setAadharCardNumber(aadharCardNumber);

employeeDAO.add(employee);

//lot of code goes here from EmployeeViewTemplate.html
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
pw.println("<b>Employee</b><br><br>");
pw.println("<a href='/styleone/index.html'>Home</a>");
pw.println("</div>");
pw.println("<!-- Left Panel End -->");
pw.println("<!-- Right Panel Start -->");
pw.println("<div style='border:1px solid black;height:60vh;margin-left:105px;margin-right:5px;margin-top:5px;margin-bottom:5px;padding:5px;overflow:scroll;'>");
pw.println("<h1>Employee Added</h1>");
pw.println("<h3>Add More?</h3>");
pw.println("<table>");
pw.println("<tr>");
pw.println("<td>");
pw.println("<form action='/styleone/getEmployeeAddForm'>");
pw.println("<button type='submit'>Yes</button>");
pw.println("</form>");
pw.println("</td>");
pw.println("<td>");
pw.println("<form action='/styleone/employeesView'>");
pw.println("<button type='submit'>No</button>");
pw.println("</form>");
pw.println("</td>");
pw.println("</tr>");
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

}catch(Exception e)
{
System.out.println(e.getMessage());
//remove after testing
pw.println("<!DOCTYPE HTML>");
pw.println("<html>");
pw.println("<head>");
pw.println("<meta chraset='utf-8'>");
pw.println("<title>HR Application</title>");
pw.println("<script>");
pw.println("function cancelAddition()");
pw.println("{");
pw.println("document.getElementById('cancelAdditionForm').submit();");
pw.println("}");
pw.println("function validate(frm)");
pw.println("{");
pw.println("var firstFieldToFocus=null;");
pw.println("var valid=true;");
pw.println("var name=frm.name.value.trim();");
pw.println("var error=document.getElementById('nameErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(name.length==0)");
pw.println("{");
pw.println("error.innerHTML='Title Required';");
pw.println("firstFieldToFocus=frm.name;");
pw.println("valid=false;");
pw.println("}");
pw.println("var designationCode=frm.designationCode.value;");
pw.println("error=document.getElementById('designationCodeErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(designationCode==-1)");
pw.println("{");
pw.println("error.innerHTML='Select a Designation';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.designationCode;");
pw.println("valid=false;");
pw.println("}");
pw.println("var dateOfBirth=frm.dateOfBirth.value;");
pw.println("error=document.getElementById('dateOfBirthErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(dateOfBirth.length==0)");
pw.println("{");
pw.println("error.innerHTML='Mention Date Of Birth';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.dateOfBirth;");
pw.println("valid=false;");
pw.println("}");
pw.println("var gender=frm.gender.value;");
pw.println("error=document.getElementById('genderErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(gender!='M' && gender!='F')");
pw.println("{");
pw.println("error.innerHTML='Mention Gender';");
pw.println("valid=false;");
pw.println("}");
pw.println("var basicSalary=frm.basicSalary.value.trim();");
pw.println("error=document.getElementById('basicSalaryErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(basicSalary.length==0)");
pw.println("{");
pw.println("error.innerHTML='Required';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.basicSalary;");
pw.println("valid=false;");
pw.println("}");
pw.println("else");
pw.println("{");
pw.println("var arr='0123456789.';");
pw.println("var e=0;");
pw.println("var checkDot=true;");
pw.println("while(e<basicSalary.length)");
pw.println("{");
pw.println("if(arr.indexOf(basicSalary.charAt(e))==-1)");
pw.println("{");
pw.println("error.innerHTML='Invalid Digit';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.basicSalary;");
pw.println("valid=false;");
pw.println("checkDot=false;");
pw.println("}");
pw.println("e++;");
pw.println("}");
pw.println("if(checkDot)");
pw.println("{");
pw.println("var dot=basicSalary.indexOf('.');");
pw.println("if(dot!=-1)");
pw.println("{");
pw.println("var ll=basicSalary.length-dot;");
pw.println("if(ll>3)");
pw.println("{");
pw.println("error.innerHTML='Invalid Digit';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.basicSalary;");
pw.println("valid=false;");
pw.println("}");
pw.println("}");
pw.println("}");
pw.println("}");
pw.println("var panNumber=frm.panNumber.value.trim();");
pw.println("error=document.getElementById('panNumberErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(panNumber.length==0)");
pw.println("{");
pw.println("error.innerHTML='Required';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.panNumber;");
pw.println("valid=false;");
pw.println("}");
pw.println("var aadharCardNumber=frm.aadharCardNumber.value.trim();");
pw.println("error=document.getElementById('aadharCardNumberErrorSection');");
pw.println("error.innerHTML=\"\";");
pw.println("if(aadharCardNumber.length==0)");
pw.println("{");
pw.println("error.innerHTML='Required';");
pw.println("if(firstFieldToFocus==null)firstFieldToFocus=frm.aadharCardNumber;");
pw.println("valid=false;");
pw.println("}");
pw.println("if(firstFieldToFocus!=null)firstFieldToFocus.focus();");
pw.println("return valid;");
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
pw.println("");
pw.println("<!-- Left Panel Start -->");
pw.println("<div style='border:1px solid black;float:left;height:60vh;margin:5px;padding:5px;'>");
pw.println("<a href='/styleone/designationsView'>Designations</a><br>");
pw.println("<a href='/styleone/employeesView'>Employees</a><br><br>");
pw.println("<a href='/styleone/index.html'>Home</a>");
pw.println("</div>");
pw.println("<!-- Left Panel End -->");
pw.println("");
pw.println("<!-- Right Panel Start -->");
pw.println("<div style='border:1px solid black;height:60vh;margin-left:105px;margin-right:5px;margin-top:5px;margin-bottom:5px;padding:5px;'>");
pw.println("<h1>Employee (ADD Module)</h1>");
pw.println("<h4 style='color:red'>"+e.getMessage()+"</h4>");
pw.println("<form method='post' action='/styleone/addEmployee' onsubmit='return validate(this)'>");
pw.println("<table border='0'>");
pw.println("<tr>");
pw.println("<td>Name</td>");
pw.println("<td><input type='text' id='name' name='name' maxlength='50' size='51'>");
pw.println("<span id='nameErrorSection' style='color:red'></span></td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Designation</td>");
pw.println("<td>");
pw.println("<select id='designationCode' name='designationCode'>");
pw.println("<option value='-1'>&lt;Select Designation&gt;</option>");
pw.println("<option value='1'>Manager</option>");
pw.println("<option value='2'>Clerk</option>");
pw.println("<option value='3'>Sweeper</option>");
pw.println("</select>");
pw.println("<span id='designationCodeErrorSection' style='color:red'></span>");
pw.println("</td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Date Of Birth</td>");
pw.println("<td><input type='date' id='dateOfBirth' name='dateOfBirth'>");
pw.println("<span id='dateOfBirthErrorSection' style='color:red'></span></td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Gender</td>");
pw.println("<td><input type='radio' id='male' name='gender' value='M'>Male");
pw.println("<input type='radio' id='female' name='gender' value='F'>Female");
pw.println("<span id='genderErrorSection' style='color:red'></span></td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Indian ?</td>");
pw.println("<td><input type='checkbox' id='isIndian' name='isIndian'>");
pw.println("</td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Basic Salary</td>");
pw.println("<td><input type='text' id='basicSalary' name='basicSalary' style='text-align:right;' maxlength='12' size='13'>");
pw.println("<span id='basicSalaryErrorSection' style='color:red'></span></td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>PAN Number</td>");
pw.println("<td><input type='text' id='panNumber' name='panNumber' maxlength='15' size='16'>");
pw.println("<span id='panNumberErrorSection' style='color:red'></span></td>");
pw.println("</tr>");
pw.println("<tr>");
pw.println("<td>Aadhar Card Number</td>");
pw.println("<td><input type='text' id='aadharCardNumber' name='aadharCardNumber' maxlength='15' size='16'>");
pw.println("<span id='aadharCardNumberErrorSection' style='color:red'></span></td>");
pw.println("</tr>");
pw.println("<tr colspan='2'>");
pw.println("<td>");
pw.println("<button type='submit'>Add</button>&nbsp;&nbsp;&nbsp;&nbsp;");
pw.println("<button type='button' onclick='cancelAddition()'>Cancel</button>");
pw.println("</td>");
pw.println("</tr>");
pw.println("</table>");
pw.println("</form>");
pw.println("</div>");
pw.println("<form id='cancelAdditionForm' action='/styleone/employeesView'>");
pw.println("</form>");
pw.println("<!-- Right Panel End -->");
pw.println("");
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