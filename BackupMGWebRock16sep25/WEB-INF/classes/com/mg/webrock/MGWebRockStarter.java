//Issue if(Path is present) then we are checking OnStartup
//it should be in Method loop 
package com.mg.webrock;
import javax.servlet.*;
import javax.servlet.http.*;
import com.mg.webrock.pojo.*;
import com.mg.webrock.model.*;
import com.mg.webrock.annotation.*;
import java.io.*;
import java.lang.reflect.*;
import java.util.*;
record ItemRecord(int priority,Class c,Method m) implements Comparable<ItemRecord>
{
@Override
public int compareTo(ItemRecord other)
{
return Integer.compare(this.priority,other.priority);
}
}
public class MGWebRockStarter extends HttpServlet
{
private static WebRockModel model;
private static ArrayList<ItemRecord> startupMethods;
public MGWebRockStarter()
{
model=new WebRockModel();
startupMethods=new ArrayList<>();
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
System.out.println("SIZE - "+startupMethods.size());
if(startupMethods.size()>0) invokeStarterMethods(startupMethods);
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
String forwardTo=null;
boolean isGetAllowed=false;
boolean isPostAllowed=false;
boolean runOnStartup=false;
int priority=0;
boolean injectApplicationDirectory=false;
boolean injectApplicationScope=false;
boolean injectSessionScope=false;
boolean injectRequestScope=false;

Service service=null;
try
{
Class c=Class.forName(className);
//Class
if(c.isAnnotationPresent(InjectApplicationDirectory.class)) injectApplicationDirectory=true;
if(c.isAnnotationPresent(InjectApplicationScope.class)) injectApplicationScope=true;
if(c.isAnnotationPresent(InjectSessionScope.class)) injectSessionScope=true;
if(c.isAnnotationPresent(InjectRequestScope.class)) injectRequestScope=true;
if(c.isAnnotationPresent(Path.class))
{
Path a=(Path)c.getAnnotation(Path.class);
pathOnClass=a.value();
if(c.isAnnotationPresent(Get.class)) isGetAllowed=true;
if(c.isAnnotationPresent(Post.class))
{
if(isGetAllowed!=false)
{
System.out.println("Error A Class Cannot Have Multiple Mapping Types : "+c.getName());
return;
}
isPostAllowed=true;
}
}
else return;
//Methods
Method []methods=c.getDeclaredMethods();
for(Method m:methods)
{
if(m.isAnnotationPresent(OnStartup.class))
{
System.out.println("$$$Annotation is Present&&&");
System.out.println(c.getName()+"  %%%% "+m.getName());
if(!(m.getReturnType().getName()).equals("void"))
{
System.out.println("On Startup Method Should Have Void as a Return Type");
return;
}
if(m.getParameters().length>0)
{
System.out.println("On Startup Method Should Accept No Parameters");
return;
}
runOnStartup=true;
OnStartup os=(OnStartup)m.getAnnotation(OnStartup.class);
priority=os.priority();
startupMethods.add(new ItemRecord(priority,c,m));
}
if(m.isAnnotationPresent(Path.class))
{
Path d=(Path)m.getAnnotation(Path.class);
if(d.value().length()>0)
{
if(m.isAnnotationPresent(Forward.class))
{
Forward forward=(Forward)m.getAnnotation(Forward.class);
forwardTo=forward.value();
}
if(m.isAnnotationPresent(Get.class) && m.isAnnotationPresent(Post.class))
{
System.out.println("Error : Multiple Annotations Are Not Allowed on a Method");
return;
}
if (m.isAnnotationPresent(Get.class)) isGetAllowed=true;
else if(m.isAnnotationPresent(Post.class)) isPostAllowed=true;
pathOnMethod=d.value();
service=new Service();
service.setServiceClass(c);
service.setServiceMethod(m);
service.setPath(pathOnClass+pathOnMethod);
service.setIsGetAllowed(isGetAllowed);
service.setIsPostAllowed(isPostAllowed);
service.setRunOnStartup(runOnStartup);
service.setPriority(priority);
service.setInjectApplicationDirectory(injectApplicationDirectory);
service.setInjectApplicationScope(injectApplicationScope);
service.setInjectSessionScope(injectSessionScope);
service.setInjectRequestScope(injectRequestScope);
//if(forwardTo!=null) service.setForwardTo(pathOnClass+forwardTo);
//else
service.setForwardTo(forwardTo);
System.out.println("Inserted - "+pathOnClass+pathOnMethod);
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
private static void invokeStarterMethods(ArrayList<ItemRecord> startupMethods)
{
Collections.sort(startupMethods);
try
{
for(ItemRecord item:startupMethods)
{
System.out.println("######INVOKING######");
System.out.println(item.c().getName());
Object instance=item.c().newInstance();
item.m().invoke(instance);
}
}catch(InstantiationException instiationException)
{
System.out.println("Cannot Instantiate Object of the Class");
return;
}catch(IllegalAccessException illegalAccessException)
{
System.out.println("Illegal Access of the Class");
return;
}catch(InvocationTargetException invocationTargetException)
{
System.out.println("Cannot Invoke this Method of the Class");
System.out.println(invocationTargetException.getMessage());
return;
}
}
}