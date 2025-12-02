package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import com.mg.hr.beans.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class NotifyFormResubmission extends HttpServlet
{
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
doGet(request,response);
}
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
ValidateLogin.validate(request,response);
try
{
MessageBean message=new MessageBean();
message.setHeading("Notification");
message.setMessage("You Should Not Referesh Page");
message.setGenerateButtons(true);
message.setGenerateTwoButtons(false);
message.setButtonOneText("Ok");
message.setButtonOneAction("index.jsp");
request.setAttribute("messageBean",message);
RequestDispatcher requestDispatcher=request.getRequestDispatcher("/Notification.jsp");
try
{
requestDispatcher.forward(request,response);
}catch(Exception ee)
{
//do Nothing
}//catch ends
}catch(Exception e)
{
//Programming Mistake Oops! page
RequestDispatcher requestDispatcher=request.getRequestDispatcher("/ErrorPage.jsp");
try
{
requestDispatcher.forward(request,response);
}catch(Exception ee)
{
//do Nothing
}//catch ends
}//main catch ends
}//function ends
}//class ends