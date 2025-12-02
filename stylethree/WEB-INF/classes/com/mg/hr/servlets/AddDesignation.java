package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.google.gson.*;
public class AddDesignation extends HttpServlet
{
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
try
{
PrintWriter pw=response.getWriter();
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
String title=d.title;
DesignationDTO designationDTO=new DesignationDTO();
DesignationDAO designationDAO=new DesignationDAO();
designationDTO.setTitle(title);
designationDAO.add(designationDTO);
pw.print("SUCCESS");
}catch(Exception e)
{
//Programming Mistake Oops! page
try
{
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
}catch(Exception ee)
{
//do nothing
}
}//main catch ends
}//function ends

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

}//class ends