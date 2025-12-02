package com.mg.test;
import java.lang.reflect.*;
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
Object result=null;
Class targetClass=null;
try
{
targetClass=Class.forName("com.mg.test.DepartmentService");
}catch(ClassNotFoundException classNotFoundException)
{
System.out.println("Class Not Found");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}
Method targetMethod=null;
try
{
targetMethod=targetClass.getMethod("getDepartments",new Class[]{});
}catch(NoSuchMethodException nsme)
{
System.out.println("Method Not Found");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}
try
{
Object instance=targetClass.newInstance();
result=targetMethod.invoke(instance);
}catch(InstantiationException instiationException)
{
System.out.println("Cannot Instantiate Object of the Class");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}catch(IllegalAccessException illegalAccessException)
{
System.out.println("Illegal Access of the Class");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}catch(InvocationTargetException invocationTargetException)
{
System.out.println("Cannot Invoke this Method of the Class");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}
serviceResponse.setIsSuccess(true);
serviceResponse.setResult(result);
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
Class targetClass=null;
try
{
targetClass=Class.forName("com.mg.test.DepartmentService");
}catch(ClassNotFoundException classNotFoundException)
{
System.out.println("Class Not Found");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}
Method targetMethod=null;
try
{
targetMethod=targetClass.getMethod("addDepartment",new Class[]{Department.class});
}catch(NoSuchMethodException nsme)
{
System.out.println("Method Not Found");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}
try
{
Object instance=targetClass.newInstance();
targetMethod.invoke(instance,department);
}catch(InstantiationException instiationException)
{
System.out.println("Cannot Instantiate Object of the Class");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}catch(IllegalAccessException illegalAccessException)
{
System.out.println("Illegal Access of the Class");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}catch(InvocationTargetException invocationTargetException)
{
System.out.println("Cannot Invoke this Method of the Class");
System.out.println(invocationTargetException.getMessage());
serviceResponse.setIsSuccess(false);
serviceResponse.setResult(null);
serviceResponse.setException(invocationTargetException.getMessage());
pw.print(gson.toJson(serviceResponse));
pw.flush();
//response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}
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