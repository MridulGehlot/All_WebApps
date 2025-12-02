<%@taglib uri='/WEB-INF/mytags/mgtags.tld' prefix='mg' %>
<mg:ValidateLogin>
<jsp:forward page='/LoginForm.jsp' />
</mg:ValidateLogin>
<mg:Module name='DESIGNATION' />
<jsp:useBean id='errorBean' scope='request' class='com.mg.hr.beans.ErrorBean' />
<jsp:useBean id='designationBean' scope='request' class='com.mg.hr.beans.DesignationBean' />
<jsp:include page='/MasterPageTopSection.jsp' />
<script src='/styletwo/js/DesignationAddForm.js'></script>
<h1>Designation (ADD Module)</h1>
<span class='error'>
<jsp:getProperty name='errorBean' property='error' />
</span>
<form method='post' action='/styletwo/AddDesignation.jsp' onsubmit='return validate(this)'>
Designation
<mg:FormID />
<input type='text' id='title' name='title' maxlength='35' size='36' value='${designationBean.title}'>
<span id='titleErrorSection' class='error'></span><br>
<button type='submit'>Add</button>
<button type='button' onclick='cancelAddition()'>Cancel</button>
</form>
<form id='cancelAdditionForm' action='/styletwo/Designations.jsp'>
</form>
<jsp:include page='/MasterPageBottomSection.jsp' />