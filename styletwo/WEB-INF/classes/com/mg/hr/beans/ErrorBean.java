package com.mg.hr.beans;
public class ErrorBean implements java.io.Serializable
{
private String error;
public ErrorBean()
{
this.error="";
}
public void setError(java.lang.String error)
{
this.error=error;
}
public java.lang.String getError()
{
return this.error;
}
}