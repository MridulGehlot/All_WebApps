package com.mg.hr.beans;
public class AdministratorBean implements java.io.Serializable
{
private String uname;
private String pwd;
public AdministratorBean()
{
this.uname=null;
this.pwd=null;
}
public void setUname(String uname)
{
this.uname=uname;
}
public String getUname()
{
return this.uname;
}
public void setPwd(String pwd)
{
this.pwd=pwd;
}
public String getPwd()
{
return this.pwd;
}
}