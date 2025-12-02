package com.mg.blog.servlets;
import com.mg.blog.dl.*;
import java.io.*;
import javax.servlet.http.*;
import javax.servlet.*;
import java.util.*;
import com.google.gson.*;
public class Starter extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
PrintWriter pw=response.getWriter();
response.setContentType("application/json");
response.setCharacterEncoding("utf-8");
Controller ctrl=new Controller();
List<Blog> blogs=ctrl.getAllBlogs();
Gson gson=new Gson();
String jsonString=gson.toJson(blogs);
pw.print(jsonString);
pw.flush();
}catch(Exception e)
{
System.out.println(e);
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
response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
}catch(Exception e)
{
//do Nothing
}
}
}