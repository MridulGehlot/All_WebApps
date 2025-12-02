package com.mg.hr.bl;
import com.mg.hr.dl.*;
import com.mg.hr.beans.*;
import java.text.*;
import java.util.*;
public class EmployeeBL
{
public List<EmployeeBean> getAll() throws DAOException
{
List<EmployeeBean> list=new LinkedList<>();
try
{
EmployeeBean employeeBean;
EmployeeDAO employeeDAO=new EmployeeDAO();
List<EmployeeDTO> employees=employeeDAO.getAll();
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
for(EmployeeDTO employeeDTO:employees)
{
employeeBean=new EmployeeBean();
employeeBean.setEmployeeId(employeeDTO.getEmployeeId());
employeeBean.setName(employeeDTO.getName());
employeeBean.setDesignationCode(employeeDTO.getDesignationCode());
employeeBean.setDesignation(employeeDTO.getDesignation());
employeeBean.setDateOfBirth(sdf.format(employeeDTO.getDateOfBirth()));
employeeBean.setGender(employeeDTO.getGender());
employeeBean.setIsIndian(employeeDTO.getIsIndian());
employeeBean.setBasicSalary(employeeDTO.getBasicSalary());
employeeBean.setPANNumber(employeeDTO.getPANNumber());
employeeBean.setAadharCardNumber(employeeDTO.getAadharCardNumber());
list.add(employeeBean);
}
return list;
}catch(DAOException e)
{
System.out.println(e);
throw e;
}
}
}