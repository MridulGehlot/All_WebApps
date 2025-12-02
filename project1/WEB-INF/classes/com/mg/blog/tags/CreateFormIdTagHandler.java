package com.mg.blog.tags;
import javax.servlet.jsp.tagext.*;
import javax.servlet.jsp.*;
import javax.servlet.http.*;
import java.util.*;
public class CreateFormIdTagHandler extends TagSupport
{
public CreateFormIdTagHandler()
{
this.reset();
}
private void reset()
{
}
public int doStartTag()
{
HttpSession session=pageContext.getSession();
String formId=UUID.randomUUID().toString();
session.setAttribute("formId",formId);
return SKIP_BODY;
}
public int doEndTag()
{
this.reset();
return EVAL_PAGE;
}
}