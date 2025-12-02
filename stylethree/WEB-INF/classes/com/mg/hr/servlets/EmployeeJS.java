package com.mg.hr.servlets;
import java.util.*;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.text.*;
import com.mg.hr.dl.*;
import java.util.*;
public class EmployeeJS extends HttpServlet
{
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
doGet(request,response);
}
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
PrintWriter pw=response.getWriter();
response.setContentType("text/javascript");
List<EmployeeDTO> employees=new EmployeeDAO().getAll();
ServletContext servletContext=getServletContext();
File file=new File(servletContext.getRealPath("")+File.separator+"WEB-INF"+File.separator+"js"+File.separator+"Employee.js");
RandomAccessFile raf=new RandomAccessFile(file,"r");
while(raf.getFilePointer()<raf.length())
{
pw.println(raf.readLine());
}
raf.close();
pw.println("var employee;");
int i=0;
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
for(EmployeeDTO employeeDTO:employees)
{
pw.println("employee=new Employee();");
pw.println("employee.employeeId='"+employeeDTO.getEmployeeId()+"';");
pw.println("employee.name='"+employeeDTO.getName()+"';");
pw.println("employee.designationCode='"+employeeDTO.getDesignationCode()+"';");
pw.println("employee.designation='"+employeeDTO.getDesignation()+"';");
pw.println("employee.dateOfBirth='"+sdf.format(employeeDTO.getDateOfBirth())+"';");
pw.println("employee.gender='"+employeeDTO.getGender()+"';");
pw.println("employee.isIndian="+employeeDTO.getIsIndian()+";");
pw.println("employee.basicSalary="+employeeDTO.getBasicSalary().toPlainString()+";");
pw.println("employee.panNumber='"+employeeDTO.getPANNumber()+"';");
pw.println("employee.aadharNumber='"+employeeDTO.getAadharCardNumber()+"';");
pw.println("employees["+i+"]=employee;");
i++;
}
}catch(Exception e)
{
System.out.println(e); //remove after testing
}
}
}