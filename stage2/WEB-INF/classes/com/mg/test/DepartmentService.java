package com.mg.test;
import java.util.*;
public class DepartmentService
{
public void addDepartment(Department department) throws ServiceException
{
System.out.println("Add Department is called Via Reflection");
if(department.getTitle().equalsIgnoreCase("sales")) throw new ServiceException("Sales Is Not A Department");
System.out.println("Adding New Department - "+department.getTitle());
}
public List<Department> getDepartments() throws ServiceException
{
System.out.println("Get Departments is called Via Reflection");
List<Department> departments;
int code=1;
departments=new ArrayList<>();
Department d=new Department();
d.setCode(code);
d.setTitle("HR Department");
departments.add(d);
code++;
d=new Department();
d.setCode(code);
d.setTitle("Civil Department");
departments.add(d);
code++;
d=new Department();
d.setCode(code);
d.setTitle("Maintenence Department");
departments.add(d);
return departments;
}
}