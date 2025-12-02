package com.mg.hr.tags;
import javax.servlet.jsp.tagext.*;
import javax.servlet.jsp.*;
import com.mg.hr.dl.*;
import com.mg.hr.beans.*;
import java.util.*;
public class DesignationsTagHandler extends BodyTagSupport
{
private List<DesignationBean> designations;
private DesignationBean designationBean;
private int index;
public DesignationsTagHandler()
{
reset();
}
private void reset()
{
index=0;
if(designations!= null)
{
designations.clear();
designations=null;
}
}
public int doStartTag()
{
List<DesignationDTO> dlDesignations=null;
try
{
dlDesignations=new DesignationDAO().getAll();
}catch(DAOException e)
{
System.out.println(e);
}
if(dlDesignations.size()==0) return super.SKIP_BODY;
designations=new ArrayList<>();
for(DesignationDTO designationDTO:dlDesignations)
{
designationBean=new DesignationBean();
designationBean.setCode(designationDTO.getCode());
designationBean.setTitle(designationDTO.getTitle());
designations.add(designationBean);
}
index=0;
designationBean=designations.get(index);
pageContext.setAttribute("designationBean",designationBean,PageContext.REQUEST_SCOPE);
pageContext.setAttribute("serialNumber",index+1,PageContext.REQUEST_SCOPE);
return super.EVAL_BODY_INCLUDE;
}
public int doEndTag()
{
reset();
return super.EVAL_PAGE;
}
public int doAfterBody()
{
index++;
if(index==designations.size()) return super.SKIP_BODY;
designationBean=designations.get(index);
pageContext.setAttribute("designationBean",designationBean,PageContext.REQUEST_SCOPE);
pageContext.setAttribute("serialNumber",index+1,PageContext.REQUEST_SCOPE);
return super.EVAL_BODY_AGAIN;
}
}