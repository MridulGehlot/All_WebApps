package com.mg.webrock.pojo;
import java.lang.reflect.*;
public class Service
{
private Class serviceClass;
private Method serviceMethod;
private String path;
public Service()
{
this.serviceClass=null;
this.serviceMethod=null;
this.path="";
}
public void setServiceClass(java.lang.Class serviceClass)
{
this.serviceClass=serviceClass;
}
public java.lang.Class getServiceClass()
{
return this.serviceClass;
}
public void setServiceMethod(java.lang.reflect.Method serviceMethod)
{
this.serviceMethod=serviceMethod;
}
public java.lang.reflect.Method getServiceMethod()
{
return this.serviceMethod;
}
public void setPath(java.lang.String path)
{
this.path=path;
}
public java.lang.String getPath()
{
return this.path;
}
}