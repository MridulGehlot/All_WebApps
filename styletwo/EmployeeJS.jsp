<%@taglib uri='/WEB-INF/mytags/mgtags.tld' prefix='mg'%>
<script>
var employee;
<mg:EntityList populatorClass='com.mg.hr.bl.EmployeeBL' populatorMethod='getAll' name='employeeBean'>
employee=new Employee();
employee.employeeId='${employeeBean.employeeId}';
employee.name='${employeeBean.name}';
employee.designationCode='${employeeBean.designationCode}';
employee.designation='${employeeBean.designation}';
employee.dateOfBirth='${employeeBean.dateOfBirth}';
employee.gender='${employeeBean.gender}';
employee.isIndian=${employeeBean.isIndian};
employee.basicSalary=${employeeBean.basicSalary};
employee.panNumber='${employeeBean.getPANNumber()}';
employee.aadharNumber='${employeeBean.aadharCardNumber}';
employees[${serialNumber}-1]=employee;
</mg:EntityList>
</script>