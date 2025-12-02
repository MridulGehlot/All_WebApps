package com.mg.webrock;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.*;
import com.mg.webrock.pojo.*;
import java.lang.reflect.*;
import com.mg.webrock.annotation.*;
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
boolean isPostAllowed=service.getIsPostAllowed();
if(isPostAllowed)
{
System.out.println("Cannot Invoke : "+path);
System.out.println("Expected Method Type : GET");
response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
return;
}
Class targetClass=null;
targetClass=service.getServiceClass();
Method targetMethod=null;
targetMethod=service.getServiceMethod();
execute(targetClass,targetMethod,request,response,service,path);
String forwardTo=service.getForwardTo();
if(forwardTo!=null)
{
System.out.println("Inside MAIN Runner Servlet Forward to - "+forwardTo);
Service ss=urlMappings.get(forwardTo);
if(ss==null)
{
RequestDispatcher rd=request.getRequestDispatcher(forwardTo);
rd.forward(request,response);
return;
}
else
{
targetClass=ss.getServiceClass();
targetMethod=ss.getServiceMethod();
execute(targetClass,targetMethod,request,response,service,path);
}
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
boolean isGetAllowed=service.getIsGetAllowed();
if(isGetAllowed)
{
System.out.println("Cannot Invoke : "+path);
System.out.println("Expected Method Type : POST");
response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
return;
}
Class targetClass=null;
targetClass=service.getServiceClass();
Method targetMethod=null;
targetMethod=service.getServiceMethod();
execute(targetClass,targetMethod,request,response,service,path);
/*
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
System.out.println(c.getName(),+"12123123"+m.getName());
System.out.println("Cannot Invoke this Method of the Class");
System.out.println(invocationTargetException.getMessage());
pw.print("In Exception aprt");
pw.flush();
//response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}
*/
String forwardTo=service.getForwardTo();
if(forwardTo!=null)
{
System.out.println("Inside MAIN Runner Servlet Forward to - "+forwardTo);
Service ss=urlMappings.get(forwardTo);
if(ss==null)
{
RequestDispatcher rd=request.getRequestDispatcher(forwardTo);
rd.forward(request,response);
return;
}
else
{
targetClass=ss.getServiceClass();
targetMethod=ss.getServiceMethod();
execute(targetClass,targetMethod,request,response,service,path);
}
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
void execute(Class targetClass,Method targetMethod,HttpServletRequest request,HttpServletResponse response,Service service,String path)
{
try
{
boolean injectApplicationDirectory=service.getInjectApplicationDirectory();
boolean injectApplicationScope=service.getInjectApplicationScope();
boolean injectSessionScope=service.getInjectSessionScope();
boolean injectRequestScope=service.getInjectRequestScope();
try
{
Object instance=targetClass.newInstance();
if(service.getIsAutoWired()) handleAutoWiring(instance,targetClass);
try
{
if(injectApplicationDirectory)
{
Method setApplicationDirectory=targetClass.getMethod("setApplicationDirectory",ApplicationDirectory.class);
Parameter p[]=setApplicationDirectory.getParameters();
if(p.length<1 || p.length>1)
{
System.out.println("Invalid Number Of Parameters In setApplicationScope");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}
File directory=new File(getServletContext().getRealPath(path));
setApplicationDirectory.invoke(instance,new ApplicationDirectory(directory));
}
if(injectApplicationScope)
{
Method setApplicationScope=targetClass.getMethod("setApplicationScope",ApplicationScope.class);
Parameter p[]=setApplicationScope.getParameters();
if(p.length<1 || p.length>1)
{
System.out.println("Invalid Number Of Parameters In setApplicationScope");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}
setApplicationScope.invoke(instance,new ApplicationScope(getServletContext()));
}
if(injectSessionScope)
{
Method setSessionScope=targetClass.getMethod("setSessionScope",SessionScope.class);
Parameter p[]=setSessionScope.getParameters();
if(p.length<1 || p.length>1)
{
System.out.println("Invalid Number Of Parameters In setSessionScope");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}
setSessionScope.invoke(instance,new SessionScope(request.getSession()));
}
if(injectRequestScope)
{
Method setRequestScope=targetClass.getMethod("setRequestScope",RequestScope.class);
Parameter p[]=setRequestScope.getParameters();
if(p.length<1 || p.length>1)
{
System.out.println("Invalid Number Of Parameters In setRequestScope");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}
System.out.println("I Am About to invoke Request Scope");
setRequestScope.invoke(instance,new RequestScope(request));
System.out.println("Done success invoke Request Scope");
}
}catch(NoSuchMethodException nsme)
{
System.out.println("For All Inject Classes You should write Setter/Getter Functions");
System.out.println(nsme);
}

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
System.out.println(targetClass.getName()+"Colleeesst"+targetMethod.getName());
System.out.println("Cannot Invoke this Method of the Class");
System.out.println(invocationTargetException.getMessage());
//response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
return;
}
}catch(IOException ioe)
{
System.out.println(ioe);
}
}//execute ends here
private void handleAutoWiring(Object instance,Class c)
{
ServletContext context=getServletContext();
for(Field field:c.getDeclaredFields())
{
if(field.isAnnotationPresent(AutoWired.class))
{
AutoWired aw=(AutoWired)field.getAnnotation(AutoWired.class);
String name=aw.name();
Object object=context.getAttribute(name);
if(object!=null && field.getType().isInstance(object))
{
String identityName=field.getName();
String methodName="set"+identityName.substring(0,1).toUpperCase()+identityName.substring(1);


try {
    Method m = c.getMethod(methodName, field.getType());
    m.invoke(instance, object); // reflection handles type check
} catch (NoSuchMethodException e) {
    System.out.println("Setter not found for field: " + field.getName());
} catch (Exception e) {
    e.printStackTrace();
}


}
}//if annotation present
}//For Loop ends here
}//handleAutoWiring ends here
}//class ends here