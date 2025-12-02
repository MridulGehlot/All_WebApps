package com.mg.blog.tags;
import javax.servlet.jsp.tagext.*;
import javax.servlet.jsp.*;
import java.util.*;
import java.io.*;
public class FormIDTagHandler extends TagSupport
{
public FormIDTagHandler()
{
this.reset();
}
private void reset()
{
//do Nothing
}
public int doStartTag()
{
String formID=UUID.randomUUID().toString();
pageContext.setAttribute(formID,formID,PageContext.SESSION_SCOPE);
JspWriter jw=pageContext.getOut();
try
{
jw.print("<input type='hidden' id='formID' name='formID' value='"+formID+"'>");
}catch(IOException ioe)
{
//do Nothing
}
return SKIP_BODY;
}
public int doEndTag()
{
this.reset();
return EVAL_PAGE;
}
}