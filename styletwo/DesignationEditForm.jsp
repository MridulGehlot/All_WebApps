<%@taglib uri='/WEB-INF/mytags/mgtags.tld' prefix='mg' %>
<mg:ValidateLogin>
<jsp:forward page='/LoginForm.jsp' />
</mg:ValidateLogin>
<mg:Module name='DESIGNATION' />
<jsp:useBean id='errorBean' scope='request' class='com.mg.hr.beans.ErrorBean' />
<jsp:useBean id='designationBean' scope='request' class='com.mg.hr.beans.DesignationBean' />
<jsp:include page='/MasterPageTopSection.jsp' />
<script src='/styletwo/js/DesignationUpdateForm.js'></script>
<h1>Designation (Update Module)</h1>
<span class='error'>
<jsp:getProperty name='errorBean' property='error' />
</span>
<form method='post' action='/styletwo/updateDesignation' onsubmit='return validate(this)'>
Designation
<input type='hidden' id='code' name='code' value='${designationBean.code}'>
<input type='text' id='title' name='title' maxlength='35' size='36' value='${designationBean.title}'>
<span id='titleErrorSection' class='error'></span><br>
<button type='submit'>Update</button>
<button type='button' onclick='cancelUpdation()'>Cancel</button>
</form>
<form id='cancelUpdationForm' action='/styletwo/Designations.jsp'>
</form>
<jsp:include page='/MasterPageBottomSection.jsp' />