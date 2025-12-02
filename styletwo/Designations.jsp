<%@taglib uri='/WEB-INF/mytags/mgtags.tld' prefix='mg'%>
<mg:ValidateLogin>
<jsp:forward page='/LoginForm.jsp' />
</mg:ValidateLogin>
<mg:Module name='DESIGNATION' />
<jsp:useBean id='designationBean' class='com.mg.hr.beans.DesignationBean' scope='request' />
<jsp:include page='/MasterPageTopSection.jsp' />
<h1>Designations</h1>
<table border='1' style='width:50vw;'>
<thead>
<tr>
<td colspan='4' style='text-align:right;'><a href='DesignationAddForm.jsp'>Add New Designation</a></td>
</tr>
<tr>
<th>S.No.</th>
<th>Designation</th>
<th>Edit</th>
<th>Delete</th>
</tr>
</thead>
<tbody>
<mg:EntityList populatorClass='com.mg.hr.bl.DesignationBL' populatorMethod='getAll' name='designationBean'>
<tr>
<td style='text-align:right;'>${serialNumber}</td>
<td>${designationBean.title}</td>
<td style='text-align:center;'><a href='/styletwo/editDesignation?code=${designationBean.code}'>Edit</a></td>
<td style='text-align:center;'><a href='/styletwo/confirmDeleteDesignation?code=${designationBean.code}'>Delete</a></td>
</tr>
</mg:EntityList>
</tbody>
</table>
<jsp:include page='/MasterPageBottomSection.jsp' />