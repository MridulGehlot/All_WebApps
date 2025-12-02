package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import com.mg.hr.beans.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class UpdateDesignation extends HttpServlet
{
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
ValidateLogin.validate(request,response);
try
{
int code=Integer.parseInt(request.getParameter("code"));
String title=request.getParameter("title");
DesignationDTO designationDTO=new DesignationDTO();
DesignationDAO designationDAO=new DesignationDAO();
designationDTO.setCode(code);
designationDTO.setTitle(title);
try
{
designationDAO.update(designationDTO);
MessageBean message=new MessageBean();
message.setHeading("Designation (Update Module)");
message.setMessage("Designation Updated Successfully!!!");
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
}catch(DAOException daoException)
{
ErrorBean errorBean=new ErrorBean();
errorBean.setError(daoException.getMessage());
request.setAttribute("errorBean",errorBean);
RequestDispatcher requestDispatcher=request.getRequestDispatcher("/DesignationEditForm.jsp");
try
{
requestDispatcher.forward(request,response);
}catch(Exception ee)
{
//do Nothing
}//catch ends
}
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