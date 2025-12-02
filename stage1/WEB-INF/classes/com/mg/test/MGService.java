package com.mg.test;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;
import com.google.gson.*;
public class MGService extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
ServiceResponse serviceResponse=new ServiceResponse();
Gson gson=new Gson();
PrintWriter pw=null;
try
{
pw=response.getWriter();
response.setContentType("application/json");
response.setCharacterEncoding("utf-8");
DepartmentService departmentService=new DepartmentService();
List<Department> departments=departmentService.getDepartments();
serviceResponse.setIsSuccess(true);
serviceResponse.setResult(departments);
serviceResponse.setException(null);
String jsonString=gson.toJson(serviceResponse);
pw.print(jsonString);
pw.flush();
}catch(Exception e)
{
System.out.println(e);
serviceResponse.setIsSuccess(false);
serviceResponse.setResult(null);
serviceResponse.setException(e);
pw.print(gson.toJson(serviceResponse));
pw.flush();
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
ServiceResponse serviceResponse=new ServiceResponse();
PrintWriter pw=null;
Gson gson=new Gson();
try
{
pw=response.getWriter();
response.setContentType("application/json");
response.setCharacterEncoding("utf-8");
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
Department department=gson.fromJson(rawData,Department.class);
DepartmentService departmentService=new DepartmentService();
departmentService.addDepartment(department);
serviceResponse.setIsSuccess(true);
serviceResponse.setResult(null);
serviceResponse.setException(null);
pw.print(gson.toJson(serviceResponse));
pw.flush();
}catch(Exception ee)
{
System.out.println(ee);
serviceResponse.setIsSuccess(false);
serviceResponse.setResult(null);
serviceResponse.setException(ee);
pw.print(gson.toJson(serviceResponse));
pw.flush();
}
}
}