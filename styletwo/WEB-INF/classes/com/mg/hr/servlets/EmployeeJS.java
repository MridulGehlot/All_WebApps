package com.mg.hr.servlets;
import java.util.*;
import java.io.*;
import com.mg.hr.bl.*;
import com.mg.hr.beans.*;
import javax.servlet.*;
import javax.servlet.http.*;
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
List<EmployeeBean> employees=new EmployeeBL().getAll();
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
for(EmployeeBean employeeBean:employees)
{
pw.println("employee=new Employee();");
pw.println("employee.employeeId='"+employeeBean.getEmployeeId()+"';");
pw.println("employee.name='"+employeeBean.getName()+"';");
pw.println("employee.designationCode='"+employeeBean.getDesignationCode()+"';");
pw.println("employee.designation='"+employeeBean.getDesignation()+"';");
pw.println("employee.dateOfBirth='"+employeeBean.getDateOfBirth()+"';");
pw.println("employee.gender='"+employeeBean.getGender()+"';");
pw.println("employee.isIndian="+employeeBean.getIsIndian()+";");
pw.println("employee.basicSalary="+employeeBean.getBasicSalary()+";");
pw.println("employee.panNumber='"+employeeBean.getPANNumber()+"';");
pw.println("employee.aadharNumber='"+employeeBean.getAadharCardNumber()+"';");
pw.println("employees["+i+"]=employee;");
i++;
}
}catch(Exception e)
{
System.out.println(e); //remove after testing
}
}
}