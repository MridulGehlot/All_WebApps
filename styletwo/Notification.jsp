<%@taglib uri='/WEB-INF/mytags/mgtags.tld' prefix='mg'%>
<mg:ValidateLogin>
<jsp:forward page='/LoginForm.jsp' />
</mg:ValidateLogin>
<jsp:useBean id='messageBean' scope='request' class='com.mg.hr.beans.MessageBean' />
<jsp:include page='/MasterPageTopSection.jsp' />
<h1>${messageBean.heading}</h1>
${messageBean.message}
<mg:If condition='${messageBean.generateButtons}'>
<table>
<tr>
<td>
<form action='/styletwo/${messageBean.buttonOneAction}'>
<button>${messageBean.buttonOneText}</button>
</form>
</td>

<mg:If condition='${messageBean.generateTwoButtons}'>
<td>
<form action='/styletwo/${messageBean.buttonTwoAction}'>
<button>${messageBean.buttonTwoText}</button>
<form>
</td>
</mg:If>

</tr>
</table>
</mg:If>
<jsp:include page='/MasterPageBottomSection.jsp' />