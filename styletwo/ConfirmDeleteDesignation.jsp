<%@taglib uri='/WEB-INF/mytags/mgtags.tld' prefix='mg' %>
<mg:ValidateLogin>
<jsp:forward page='/LoginForm.jsp' />
</mg:ValidateLogin>
<mg:Module name='DESIGNATION' />
<jsp:useBean id='designationBean' scope='request' class='com.mg.hr.beans.DesignationBean' />
<jsp:include page='/MasterPageTopSection.jsp' />
<script src='/styletwo/js/ConfirmDeleteDesignation.js'></script>
<h1>Designation (Delete Module)</h1>
<form method='post' action='/styletwo/DeleteDesignation.jsp'>
Designation : 
<input type='hidden' id='code' name='code' value='${designationBean.code}'>
<b>'${designationBean.title}'</b><br>
<h3>Are Sure Want To Delete??</h3>
<button type='submit'>Delete</button>
<button type='button' onclick='cancelDeletion()'>Cancel</button>
</form>
<form id='cancelDeletionForm' action='/styletwo/Designations.jsp'>
</form>
<jsp:include page='/MasterPageBottomSection.jsp' />