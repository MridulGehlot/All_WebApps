package com.mg.blog.tags;
import javax.servlet.jsp.tagext.*;
import javax.servlet.jsp.*;
public class LoginTagHandler extends TagSupport
{
public LoginTagHandler()
{
this.reset();
}
private void reset()
{
//do Nothing
}
public int doStartTag()
{
String uname=(String)pageContext.getAttribute("username",PageContext.SESSION_SCOPE);
if(uname==null)
{
return EVAL_BODY_INCLUDE;
}
return SKIP_BODY;
}
public int doEndTag()
{
this.reset();
return EVAL_PAGE;
}
}