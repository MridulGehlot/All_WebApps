package com.mg.webrock;
import javax.servlet.*;
import javax.servlet.http.*;
import com.mg.webrock.pojo.*;
import com.mg.webrock.model.*;
import com.mg.webrock.annotation.*;
import java.io.*;
import java.lang.reflect.*;
public class MGWebRockStarter extends HttpServlet
{
private static WebRockModel model;
public MGWebRockStarter()
{
model=new WebRockModel();
System.out.println("Constructor of starter Servlet");
}
public void init(ServletConfig config) throws ServletException
{
super.init(config);
System.out.println("Init method of starter servlet");
ServletContext context=getServletContext();
String servicePackagePrefix = context.getInitParameter("SERVICE_PACKAGE_PREFIX");
/*
if (servicePackagePrefix == null || servicePackagePrefix.trim().isEmpty()) {
throw new ServletException("SERVICE_PACKAGE_PREFIX context parameter is not set or is empty.");
}
*/
System.out.println("MGWebRockStarter: Scanning package: " + servicePackagePrefix);
traverse("d:/tomcat9/webapps/MGWebRock/WEB-INF/classes/"+servicePackagePrefix);
context.setAttribute("urlMappings",model.getUrlMappings());
}
private static void traverse(String folder)
{
System.out.println("_____TRAVERSING___DIRECTORIEs_____");
File f=new File(folder);
File []files=f.listFiles();
for(File ff:files)
{
if(ff.isDirectory()) traverse(ff.getAbsolutePath());
else
{
if(ff.getAbsolutePath().endsWith(".class")) process(ff);
}
}
}
private static void process(File f)
{
System.out.println("_____PROCESSING__FILES_____");
String absolutePath=f.getAbsolutePath();
System.out.println(absolutePath);
String basePackagePath="d:/tomcat9/webapps/MGWebRock/WEB-INF/classes/"; 
String relativePath=absolutePath.substring(basePackagePath.length()); 
String classNameWithSlashes=relativePath.substring(0,relativePath.length()-".class".length());
String classNameWithDots=classNameWithSlashes.replace('\\','.');
System.out.println("Attempting to load class: " + classNameWithDots); 

String className=classNameWithDots;
System.out.println(className);
String pathOnClass=null;
String pathOnMethod=null;
Service service=null;
try
{
Class c=Class.forName(className);
//Class
if(c.isAnnotationPresent(Path.class))
{
Path a=(Path)c.getAnnotation(Path.class);
pathOnClass=a.value();
}
else return;
//Methods
Method []methods=c.getDeclaredMethods();
for(Method m:methods)
{
if(m.isAnnotationPresent(Path.class))
{
Path d=(Path)m.getAnnotation(Path.class);
if(d.value().length()>0)
{
pathOnMethod=d.value();
service=new Service();
service.setServiceClass(c);
service.setServiceMethod(m);
service.setPath(pathOnClass+pathOnMethod);
model.insert(pathOnClass+pathOnMethod,service);
}
}
}
}catch(Exception e)
{
System.out.println("Unable TO LOAD Class");
System.out.println(e);
}
}
}