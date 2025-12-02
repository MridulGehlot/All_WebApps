package com.mg.blog.tags;
import javax.servlet.jsp.tagext.*;
public class IfTagHandler extends TagSupport
{
private boolean condition;
public IfTagHandler()
{
this.reset();
}
private void reset()
{
this.condition=false;
}
public int doStartTag()
{
if(this.condition==true) return EVAL_BODY_INCLUDE;
return SKIP_BODY;
}
public int doEndTag()
{
this.reset();
return EVAL_PAGE;
}
public void setCondition(boolean condition)
{
this.condition=condition;
}
public boolean getCondition()
{
return this.condition;
}
}