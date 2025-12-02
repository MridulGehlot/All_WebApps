package com.mg.hr.servlets;
import com.mg.hr.dl.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.mg.hr.beans.*;
public class ConfirmDeleteDesignation extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
ValidateLogin.validate(request,response);
try
{
int code=Integer.parseInt(request.getParameter("code"));
DesignationDAO designationDAO=new DesignationDAO();
DesignationDTO designationDTO=designationDAO.getByCode(code);
DesignationBean designationBean=new DesignationBean();
designationBean.setCode(code);
designationBean.setTitle(designationDTO.getTitle());
request.setAttribute("designationBean",designationBean);
RequestDispatcher requestDispatcher=request.getRequestDispatcher("/ConfirmDeleteDesignation.jsp");
try
{
requestDispatcher.forward(request,response);
}catch(Exception ee)
{
//do Nothing
}//catch ends

}
catch(Exception e)
{
//for this servlet we are sending back view
RequestDispatcher requestDispatcher=request.getRequestDispatcher("/Designations.jsp");
try
{
requestDispatcher.forward(request,response);
}catch(Exception ee)
{
//do Nothing
}//catch ends
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
doGet(request,response);
}
}