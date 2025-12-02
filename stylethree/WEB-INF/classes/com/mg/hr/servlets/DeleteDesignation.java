package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.google.gson.*;
public class DeleteDesignation extends HttpServlet
{
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
PrintWriter pw=null;
int code=0;
try
{
pw=response.getWriter();
response.setContentType("text/plain");
BufferedReader br=request.getReader();
StringBuffer sb=new StringBuffer();
String dd;
while(true)
{
dd=br.readLine();
if(dd==null) break;
sb.append(dd);
}
String rawData=sb.toString();
Gson gson=new Gson();
Designation d=gson.fromJson(rawData,Designation.class);
DesignationDAO designationDAO=new DesignationDAO();
code=d.code;
designationDAO.deleteByCode(code);
pw.print("SUCCESS");
}catch(DAOException daoe)
{
pw.print(daoe.getMessage());
}catch(Exception e)
{
System.out.println(e); //remove after testing
try
{
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
}catch(Exception ee)
{
//do Nothing
}
}
}
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
}catch(Exception e)
{
//do Nothing
}
}
}