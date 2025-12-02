<%@taglib uri='/WEB-INF/mytags/mgtags.tld' prefix='mg'%>
<mg:ValidateLogin>
<jsp:forward page='/LoginForm.jsp' />
</mg:ValidateLogin>
<mg:Module name='EMPLOYEE' />
<jsp:include page='/MasterPageTopSection.jsp' />
<script src='/styletwo/js/Employee.js'></script>
<!--
Bad Idea
<jsp:include page='/EmployeeJS.jsp' />
-->
<h1>Employees</h1>
<div style='border:1px solid black;height:25vh;margin-left:5px;margin-right:5px;margin-top:2px;margin-bottom:5px;padding:5px;overflow:scroll;'>

<table border='1' style='width:50vw;' id='employeeGridTable'>
<thead>
<tr>
<td colspan='6' style='text-align:right;'><a href='/styletwo/getEmployeeAddForm'>Add New Employee</a></td>
</tr>
<tr>
<th>S.No.</th>
<th>Id.</th>
<th>Name</th>
<th>Designation</th>
<th>Edit</th>
<th>Delete</th>
</tr>
</thead>
<tbody>
<tr style='cursor:pointer' >
<td style='text-align:right;' placeHolderId='serialNumber'>1</td>
<td placeHolderId='employeeId'>${employeeBean.employeeId}</td>
<td placeHolderId='name'>${employeeBean.name}</td>
<td placeHolderId='designation'>${employeeBean.designation}</td>
<td style='text-align:center;' placeHolderId='editOption'></td>
<td style='text-align:center;' placeHolderId='deleteOption'></td>
</tr>
</tbody>
</table>
</div>
<div style='border:1px solid Black;height:auto;width:auto;margin-top:5px;margin-left:5px;margin-right:5px;margin-bottom:5px;'>

<!--Commented Details
<label style='background-color:#7c7b7b;color:white;margin-left:5px;margin-top:5px;padding:10px;display:inline-block;'>Details</label>
Ends Here-->

<h2 style='background-color:#7c7b7b;color:white;margin-left:5px;margin-top:5px;padding:5px;display:inline-block;'>Details</h2>

<table style='width:100%'>
<tr>
<td>Employee ID : <span id='detailsPanel_EmployeeID'></span></td>
<td>Name : <span id='detailsPanel_Name'></span></td>
<td>Designation : <span id='detailsPanel_Designation'></span></td>
</tr>
<tr>
<td>Date Of Birth : <span id='detailsPanel_DateOfBirth'></span></td>
<td>Gender : <span id='detailsPanel_Gender'></span></td>
<td>Is Indian : <span id='detailsPanel_IsIndian'></span></td>
</tr>
<tr>
<td>Basic Salary : <span id='detailsPanel_BasicSalary'></span></td>
<td>PAN Number : <span id='detailsPanel_PANNumber'></span></td>
<td>Aadhar Number : <span id='detailsPanel_AadharNumber'></span></td>
</tr>
</table>
</div>
<jsp:include page='MasterPageBottomSection.jsp' />