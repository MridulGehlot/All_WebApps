package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.text.*;
import java.util.*;
import java.math.*;
import com.google.gson.*;
public class AddEmployee extends HttpServlet
{
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
PrintWriter pw=null;
try
{
pw=response.getWriter();
response.setContentType("text/plain");

/*
String name=request.getParameter("name");
int designationCode=Integer.parseInt(request.getParameter("designationCode"));
String dateOfBirthString=request.getParameter("dateOfBirth");
String gender=request.getParameter("gender");
String isIndian=request.getParameter("isIndian");
String basicSalary=request.getParameter("basicSalary");
String panNumber=request.getParameter("panNumber");
String aadharCardNumber=request.getParameter("aadharCardNumber");
*/
BufferedReader br=request.getReader();
StringBuffer sb=new StringBuffer();
String line;
while(true)
{
line=br.readLine();
if(line==null) break;
sb.append(line);
}
String rawData=sb.toString();
Gson gson=new Gson();
Employee ee=gson.fromJson(rawData,Employee.class);
EmployeeDTO employeeDTO=new EmployeeDTO();
employeeDTO.setName(ee.name);
employeeDTO.setDesignationCode(ee.designationCode);
SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
employeeDTO.setDateOfBirth(ee.dateOfBirth);
employeeDTO.setGender(ee.gender);
if(ee.isIndian.equals("Yes")) employeeDTO.setIsIndian(true);
else employeeDTO.setIsIndian(false);
employeeDTO.setBasicSalary(ee.basicSalary);
employeeDTO.setPANNumber(ee.panNumber);
employeeDTO.setAadharCardNumber(ee.aadharCardNumber);
EmployeeDAO employeeDAO=new EmployeeDAO();
employeeDAO.add(employeeDTO);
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