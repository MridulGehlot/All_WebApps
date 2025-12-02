package com.mg.webrock;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.*;
import com.mg.webrock.pojo.*;
import java.lang.reflect.*;
public class MGWebRock extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
System.out.println("HURRRRRAYYYY INSIDE GET METHOD");
PrintWriter pw=null;
try
{
String path=request.getPathInfo();
if(path==null || path.isEmpty()) 
{
response.sendError(HttpServletResponse.SC_BAD_REQUEST, "No service path specified.");
System.out.println("Cool1");
return;
}
if(path.endsWith("/"))
{
path=path.substring(0,path.length()-1);
}
ServletContext context=getServletContext();
HashMap<String,Service> urlMappings=(HashMap<String,Service>)context.getAttribute("urlMappings");
if(urlMappings==null)
{
//internal server error
System.out.println("Cool2");
return;
}
Service service=urlMappings.get(path);
if(service==null)
{
sendErrorPage(path,request,response);
System.out.println("Cool3");
return;
}
pw=response.getWriter();
response.setContentType("text/plain");
response.setCharacterEncoding("utf-8");
Class targetClass=null;
targetClass=service.getServiceClass();
Method targetMethod=null;
targetMethod=service.getServiceMethod();
try
{
Object instance=targetClass.newInstance();
targetMethod.invoke(instance);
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
pw.print("Working");
pw.flush();
}catch(Exception e)
{
System.out.println(e);
pw.print("Error in exception part");
pw.flush();
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
PrintWriter pw=null;
try
{
pw=response.getWriter();
response.setContentType("text/plain");
response.setCharacterEncoding("utf-8");

String path=request.getPathInfo();
if(path==null || path.isEmpty()) 
{
response.sendError(HttpServletResponse.SC_BAD_REQUEST, "No service path specified.");
System.out.println("Cool1 in post");
return;
}
if(path.endsWith("/"))
{
path=path.substring(0,path.length()-1);
}
ServletContext context=getServletContext();
HashMap<String,Service> urlMappings=(HashMap<String,Service>)context.getAttribute("urlMappings");
if(urlMappings==null)
{
//internal server error
System.out.println("Cool2 in post");
return;
}
Service service=urlMappings.get(path);
if(service==null)
{
sendErrorPage(path,request,response);
System.out.println("Cool3 in post");
return;
}

Class targetClass=null;
targetClass=service.getServiceClass();
Method targetMethod=null;
targetMethod=service.getServiceMethod();
try
{
Object instance=targetClass.newInstance();
targetMethod.invoke(instance);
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
pw.print("In Exception aprt");
pw.flush();
//response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}
pw.print("Success in post");
pw.flush();
}catch(Exception ee)
{
System.out.println(ee);
pw.print("in Exception");
pw.flush();
}
}
public void sendErrorPage(String path,HttpServletRequest request,HttpServletResponse response)
{
try
{
RequestDispatcher rd=request.getRequestDispatcher("/error.jsp");
System.out.println("Sending error Page for - "+path);
rd.forward(request,response);
}catch(Exception e)
{
System.out.println(e);
}
}
}