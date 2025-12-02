package com.mg.hr.bl;
import com.mg.hr.dl.*;
import com.mg.hr.beans.*;
import java.util.*;
public class DesignationBL
{
public List<DesignationBean> getAll() throws DAOException
{
List<DesignationBean> list=new LinkedList<>();
try
{
DesignationBean designationBean;
DesignationDAO designationDAO=new DesignationDAO();
List<DesignationDTO> designations=designationDAO.getAll();
for(DesignationDTO designationDTO:designations)
{
designationBean=new DesignationBean();
designationBean.setCode(designationDTO.getCode());
designationBean.setTitle(designationDTO.getTitle());
list.add(designationBean);
}
return list;
}catch(DAOException e)
{
System.out.println(e);
throw e;
}
}
}