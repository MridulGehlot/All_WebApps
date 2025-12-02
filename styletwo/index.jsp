<%@taglib uri='/WEB-INF/mytags/mgtags.tld' prefix='mg' %>
<mg:ValidateLogin>
<jsp:forward page='/LoginForm.jsp' />
</mg:ValidateLogin>
<mg:Module name='HOME' />
<jsp:include page='/MasterPageTopSection.jsp' />
<h1>Welcome</h1>
<jsp:include page='/MasterPageBottomSection.jsp' />