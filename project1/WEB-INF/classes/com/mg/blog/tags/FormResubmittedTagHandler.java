package com.mg.blog.tags;
import javax.servlet.jsp.tagext.*;
import javax.servlet.jsp.*;
import javax.servlet.http.*;
public class FormResubmittedTagHandler extends TagSupport
{
public FormResubmittedTagHandler()
{
this.reset();
}
private void reset()
{
//do Nothing
}
public int doStartTag()
{
HttpServletRequest request=(HttpServletRequest)pageContext.getRequest();
String formID=request.getParameter("formID");
if(formID==null)
{
return EVAL_BODY_INCLUDE;
}
String formIDInSession=(String)pageContext.getAttribute(formID,PageContext.SESSION_SCOPE);
if(formIDInSession==null) 
{
return EVAL_BODY_INCLUDE;
}
pageContext.removeAttribute(formID,PageContext.SESSION_SCOPE);
if(formIDInSession.equals(formID))
{
return SKIP_BODY;
}
else return EVAL_BODY_INCLUDE;
}
public int doEndTag()
{
this.reset();
return EVAL_PAGE;
}
}