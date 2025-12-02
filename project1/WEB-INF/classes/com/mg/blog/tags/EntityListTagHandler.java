package com.mg.blog.tags;
import javax.servlet.jsp.tagext.*;
import javax.servlet.jsp.*;
import java.lang.reflect.*;
import java.util.*;
public class EntityListTagHandler extends BodyTagSupport
{
private String populatorClass;
private String populatorMethod;
private String name;
private int index;
private List list;
private Object object;
public EntityListTagHandler()
{
this.reset();
}
public int doStartTag()
{
try
{
Class c=Class.forName(populatorClass);
Method m=c.getDeclaredMethod(populatorMethod);
Object obj=c.newInstance();
list=(List)m.invoke(obj);
if(list.size()==0) return SKIP_BODY;
index=0;
object=list.get(index);
pageContext.setAttribute(name,object,PageContext.REQUEST_SCOPE);
pageContext.setAttribute("serialNumber",index+1,PageContext.REQUEST_SCOPE);
return EVAL_BODY_INCLUDE;
}catch(Exception e)
{
System.out.println(e);
return SKIP_BODY;
}
}
public int doEndTag()
{
this.reset();
return EVAL_PAGE;
}
private void reset()
{
index=0;
if(list!= null)
{
list.clear();
list=null;
}
}
public int doAfterBody()
{
index++;
if(index==list.size()) return super.SKIP_BODY;
object=list.get(index);
pageContext.setAttribute(name,object,PageContext.REQUEST_SCOPE);
pageContext.setAttribute("serialNumber",index+1,PageContext.REQUEST_SCOPE);
return super.EVAL_BODY_AGAIN;
}
public void setPopulatorClass(java.lang.String populatorClass)
{
this.populatorClass=populatorClass;
}
public java.lang.String getPopulatorClass()
{
return this.populatorClass;
}
public void setPopulatorMethod(java.lang.String populatorMethod)
{
this.populatorMethod=populatorMethod;
}
public java.lang.String getPopulatorMethod()
{
return this.populatorMethod;
}
public void setName(java.lang.String name)
{
this.name=name;
}
public java.lang.String getName()
{
return this.name;
}
}