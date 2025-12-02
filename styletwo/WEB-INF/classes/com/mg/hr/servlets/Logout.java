package com.mg.hr.servlets;
import javax.servlet.*;
import javax.servlet.http.*;
public class Logout extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
RequestDispatcher rd=request.getRequestDispatcher("/LoginForm.jsp");
try
{
HttpSession session=request.getSession();
session.removeAttribute("username");
try
{
rd.forward(request,response);
}catch(Exception ee)
{
//do nothing
}
}catch(Exception e)
{
System.out.println(e); //Remove After Testing
try
{
rd.forward(request,response);
}catch(Exception ee)
{
//do nothing
}

}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
doGet(request,response);
}
}