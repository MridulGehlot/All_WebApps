package com.mg.hr.servlets;
import javax.servlet.*;
import javax.servlet.http.*;
import com.mg.hr.dl.*;
import com.mg.hr.beans.*;
public class Login extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
RequestDispatcher rd=request.getRequestDispatcher("/LoginForm.jsp");
try
{
AdministratorBean administratorBean=(AdministratorBean)request.getAttribute("administratorBean");
String uname=administratorBean.getUname();
AdministratorDAO administratorDAO=new AdministratorDAO();
AdministratorDTO administratorDTO=administratorDAO.getByUname(uname);
String password=administratorDTO.getPwd();
String pwd=administratorBean.getPwd();
if(pwd.equals(password))
{
HttpSession session=request.getSession();
session.setAttribute("username",uname);
rd=request.getRequestDispatcher("/index.jsp");
try
{
rd.forward(request,response);
return;
}catch(Exception ee)
{
//do nothing
}
}
ErrorBean errorBean=new ErrorBean();
errorBean.setError("Invalid Credentials");
request.setAttribute("errorBean",errorBean);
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
ErrorBean errorBean=new ErrorBean();
errorBean.setError(e.getMessage());
request.setAttribute("errorBean",errorBean);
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