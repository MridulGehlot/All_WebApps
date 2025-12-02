package com.mg.test;
public class ServiceResponse implements java.io.Serializable
{
private Object result;
private Object exception;
private boolean isSuccess;
public ServiceResponse()
{
this.result=null;
this.exception=null;
this.isSuccess=false;
}
public void setResult(java.lang.Object result)
{
this.result=result;
}
public java.lang.Object getResult()
{
return this.result;
}
public void setException(java.lang.Object exception)
{
this.exception=exception;
}
public java.lang.Object getException()
{
return this.exception;
}
public void setIsSuccess(boolean isSuccess)
{
this.isSuccess=isSuccess;
}
public boolean getIsSuccess()
{
return this.isSuccess;
}
}