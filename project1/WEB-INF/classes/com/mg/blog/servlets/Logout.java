package com.mg.blog.servlets;
import javax.servlet.*;
import java.io.*;
import javax.servlet.http.*;
import com.google.gson.*;
import com.mg.blog.dl.*;
public class Logout extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
Gson gson=new Gson();
PrintWriter pw=response.getWriter();
response.setContentType("application/json");
response.setCharacterEncoding("utf-8");
HttpSession session=request.getSession();
session.removeAttribute("username");
pw.print(gson.toJson("Logged Out SuccessFully"));
pw.flush();
}catch(Exception e)
{
System.out.println(e); //Remove After Testing
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
System.out.println("logout via post");
doGet(request,response);
}
}