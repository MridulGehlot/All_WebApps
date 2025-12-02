package com.mg.hr.servlets;
import javax.servlet.*;
import javax.servlet.http.*;
public class ValidateLogin
{
public static void validate(HttpServletRequest request,HttpServletResponse response)
{
HttpSession session=request.getSession();
String uname=(String)session.getAttribute("username");
if(uname==null)
{
RequestDispatcher rd=request.getRequestDispatcher("/LoginForm.jsp");
try
{
rd.forward(request,response);
}catch(Exception ee)
{
//do nothing
}
}

}
}