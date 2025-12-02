package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import com.mg.hr.beans.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class DeleteDesignation extends HttpServlet
{
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
ValidateLogin.validate(request,response);
try
{
DesignationBean designationBean=(DesignationBean)request.getAttribute("designationBean");
int code=designationBean.getCode();
DesignationDAO designationDAO=new DesignationDAO();
designationDAO.deleteByCode(code);
MessageBean message=new MessageBean();
message.setHeading("Designation (Delete Module)");
message.setMessage("Designation Deleted Successfully!!!");
message.setGenerateButtons(true);
message.setButtonOneText("Ok");
message.setButtonOneAction("Designations.jsp");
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
//some error
RequestDispatcher requestDispatcher=request.getRequestDispatcher("/Designations.jsp");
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