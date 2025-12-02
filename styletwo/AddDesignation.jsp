<%@taglib uri='/WEB-INF/mytags/mgtags.tld' prefix='mg' %>
<mg:ValidateLogin>
<jsp:forward page='/LoginForm.jsp' />
</mg:ValidateLogin>
<mg:FormResubmitted>
<mg:Module name='HOME' />
<jsp:forward page='/notifyFormResubmission' />
</mg:FormResubmitted>
<mg:Module name='DESIGNATION' />
<jsp:useBean id='designationBean' scope='request' class='com.mg.hr.beans.DesignationBean' />
<jsp:setProperty name='designationBean' property='*' />
<jsp:forward page='/addDesignation'/>
