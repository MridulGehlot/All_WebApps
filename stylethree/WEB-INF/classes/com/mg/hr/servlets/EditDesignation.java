package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.google.gson.*;
public class EditDesignation extends HttpServlet
{
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
PrintWriter pw=null;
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
DesignationDTO designationDTO;
designationDTO=new DesignationDTO();
designationDTO.setCode(d.code);
designationDTO.setTitle(d.title);
DesignationDAO designationDAO=new DesignationDAO();
designationDAO.update(designationDTO);
pw.print("SUCCESS");
}catch(Exception e)
{
System.out.println(e); //remove after testing
pw.print(e.getMessage());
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