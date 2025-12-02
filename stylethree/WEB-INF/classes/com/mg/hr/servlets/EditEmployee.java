package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.text.*;
import java.util.*;
import java.math.*;
public class EditEmployee extends HttpServlet
{
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
PrintWriter pw=null;
try
{
pw=response.getWriter();
response.setContentType("text/plain");
String employeeId=request.getParameter("employeeId");
String name=request.getParameter("name");
int designationCode=Integer.parseInt(request.getParameter("designationCode"));
String dateOfBirthString=request.getParameter("dateOfBirth");
String gender=request.getParameter("gender");
String isIndian=request.getParameter("isIndian");
String basicSalary=request.getParameter("basicSalary");
String panNumber=request.getParameter("panNumber");
String aadharCardNumber=request.getParameter("aadharCardNumber");

EmployeeDTO employeeDTO=new EmployeeDTO();
employeeDTO.setEmployeeId(employeeId);
employeeDTO.setName(name);
employeeDTO.setDesignationCode(designationCode);
SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
Date dateOfBirth=null;
try
{
dateOfBirth=sdf.parse(dateOfBirthString);
}catch(ParseException pe)
{
System.out.println("Cannot Parse Date");
pw.print("FAILURE");
return;
}
employeeDTO.setDateOfBirth(dateOfBirth);
employeeDTO.setGender(gender);
if(isIndian.equals("Yes")) employeeDTO.setIsIndian(true);
else employeeDTO.setIsIndian(false);
employeeDTO.setBasicSalary(new BigDecimal(basicSalary));
employeeDTO.setPANNumber(panNumber);
employeeDTO.setAadharCardNumber(aadharCardNumber);
EmployeeDAO employeeDAO=new EmployeeDAO();
employeeDAO.update(employeeDTO);
pw.print("SUCCESS");
}catch(DAOException daoe)
{
pw.print(daoe.getMessage());
}catch(Exception e)
{
//Programming Mistake Oops! page
System.out.println(e);
try
{
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
}catch(Exception ee)
{
//do nothing
}
}//main catch ends
}//function ends

public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
}catch(Exception e)
{
//do Nothing
}
}

}//class ends