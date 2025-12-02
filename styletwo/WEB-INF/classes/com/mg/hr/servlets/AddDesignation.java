package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import com.mg.hr.beans.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class AddDesignation extends HttpServlet
{
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
ValidateLogin.validate(request,response);
try
{
DesignationBean designation=(DesignationBean)request.getAttribute("designationBean");
String title=designation.getTitle();
DesignationDTO designationDTO=new DesignationDTO();
DesignationDAO designationDAO=new DesignationDAO();
designationDTO.setTitle(title);
try
{
designationDAO.add(designationDTO);
MessageBean message=new MessageBean();
message.setHeading("Designation (Add Module)");
message.setMessage("Designation Added, Want To Add More ?");
message.setGenerateButtons(true);
message.setGenerateTwoButtons(true);
message.setButtonOneText("Yes");
message.setButtonTwoText("No");
message.setButtonOneAction("DesignationAddForm.jsp");
message.setButtonTwoAction("Designations.jsp");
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
RequestDispatcher requestDispatcher=request.getRequestDispatcher("/DesignationAddForm.jsp");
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