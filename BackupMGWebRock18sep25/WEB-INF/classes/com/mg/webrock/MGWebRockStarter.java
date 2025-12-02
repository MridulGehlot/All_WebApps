package com.mg.webrock;
import javax.servlet.*;
import javax.servlet.http.*;
import com.mg.webrock.pojo.*;
import com.mg.webrock.model.*;
import com.mg.webrock.annotation.*;
import java.io.*;
import java.lang.reflect.*;
import java.util.*;
record ItemRecord(int priority,Service s) implements Comparable<ItemRecord>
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
if(startupMethods.size()>0) invokeStarterMethods(startupMethods,context);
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
boolean isAutoWired=false;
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
//Fields
for(Field field:c.getDeclaredFields())
{
if(field.isAnnotationPresent(AutoWired.class)) isAutoWired=true;
}//Field Loop ends here
//Methods
Method []methods=c.getDeclaredMethods();
for(Method m:methods)
{
if(m.isAnnotationPresent(Get.class) && m.isAnnotationPresent(Post.class))
{
System.out.println("Error : Multiple Annotations Are Not Allowed on a Method");
return;
}
if (m.isAnnotationPresent(Get.class)) isGetAllowed=true;
else if(m.isAnnotationPresent(Post.class)) isPostAllowed=true;
if(m.isAnnotationPresent(Forward.class))
{
Forward forward=(Forward)m.getAnnotation(Forward.class);
forwardTo=forward.value();
}

service=new Service();
service.setServiceClass(c);
service.setServiceMethod(m);
service.setIsGetAllowed(isGetAllowed);
service.setIsPostAllowed(isPostAllowed);
service.setInjectApplicationDirectory(injectApplicationDirectory);
service.setInjectApplicationScope(injectApplicationScope);
service.setInjectSessionScope(injectSessionScope);
service.setInjectRequestScope(injectRequestScope);
service.setIsAutoWired(isAutoWired);
service.setForwardTo(forwardTo);

if(m.isAnnotationPresent(Path.class))
{
Path d=(Path)m.getAnnotation(Path.class);
if(d.value().length()>0)
{
pathOnMethod=d.value();
service.setPath(pathOnClass+pathOnMethod);
//if(forwardTo!=null) service.setForwardTo(pathOnClass+forwardTo);
//else
System.out.println("Inserted - "+pathOnClass+pathOnMethod);
model.insert(pathOnClass+pathOnMethod,service);
}// if length of path is >0
}// if path annotation present

//To Check Startup Services
if(m.isAnnotationPresent(OnStartup.class))
{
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
System.out.println("Inserting into startup services");
System.out.println(c.getName()+"SEPERATOR"+m.getName());

service.setRunOnStartup(runOnStartup);
service.setPriority(priority);
startupMethods.add(new ItemRecord(priority,service));
}//on Startup service ends here



}// Method Loop Ends Here
}catch(Exception e)
{
System.out.println("Unable TO LOAD Class");
System.out.println(e);
}
}
private static void invokeStarterMethods(ArrayList<ItemRecord> startupMethods,ServletContext servletContext)
{
Collections.sort(startupMethods);
System.out.println("****Startup Methods****");
System.out.println(startupMethods);
System.out.println("****Startup Methods ENDS HERE****");
try
{
Service service;
Class c;
Method m;
for(ItemRecord item:startupMethods)
{
service=item.s();
c=service.getServiceClass();
m=service.getServiceMethod();
Object instance=c.newInstance();
//Check For Injection
try
{
//Injection for startup phase
if(service.getInjectApplicationDirectory())
{
Method setAppDir=c.getMethod("setApplicationDirectory",ApplicationDirectory.class);
setAppDir.invoke(instance,new ApplicationDirectory(new File("d:/tomcat9/webapps/MGWebRock/")));
//or use ServletContext.getRealPath("/")
}
if(service.getInjectApplicationScope())
{
Method setAppScope=c.getMethod("setApplicationScope",ApplicationScope.class);
setAppScope.invoke(instance,new ApplicationScope(servletContext));
}
//Skip these because no request/session at startup
if(service.getInjectSessionScope() || service.getInjectRequestScope()) {
System.out.println("Warning: SessionScope/RequestScope injection not supported at startup for " + c.getName());
}
}catch(NoSuchMethodException nsme)
{
System.out.println("For All Inject Classes You should write Setter/Getter Functions");
System.out.println(nsme);
}
//Injection Ends Here
m.invoke(instance);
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
System.out.println("Hello1234");
System.out.println("Cannot Invoke this Method of the Class");
System.out.println(invocationTargetException.getMessage());
return;
}
}//invoke ends here
}