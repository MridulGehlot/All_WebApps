package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;
import com.google.gson.*;
public class ServletOne extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
System.out.println("Request Arrived in GET");
PrintWriter pw=response.getWriter();
response.setContentType("application/json");
response.setCharacterEncoding("utf-8");
System.out.println("wiil collect data");
DesignationDAO designationDAO=new DesignationDAO();
System.out.println("calling get all");
List<DesignationDTO> designations=designationDAO.getAll();
System.out.println("calling get all successful");
Gson gson=new Gson();
String jsonString=gson.toJson(designations);
System.out.println("json");
pw.print(jsonString);
pw.flush();
System.out.println("response sent as - "+jsonString);
}catch(Exception e)
{
try
{
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
}catch(Exception ee)
{
//do nothing
}
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
try
{
System.out.println("Request Arrived in POST");
response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
}catch(Exception ee)
{
//do nothing
}
}
}