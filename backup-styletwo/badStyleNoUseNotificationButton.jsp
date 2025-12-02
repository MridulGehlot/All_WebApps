<jsp:useBean id='messageBean' scope='request' class='com.mg.hr.beans.MessageBean' />
<!DOCTYPE HTML>
<html>
<head>
<meta chraset='utf-8'>
<title>HR Application</title>
<link rel='stylesheet' type='text/css' href='/styletwo/css/styles.css'>
</head>
<body>
<!-- Main Container Starts Here -->
<div class='main-container'>
<!-- Header Start-->
<div class='header'>
<img src='/styletwo/images/logo.png' class='logo'>
<div class='brand-name'>
<h3>MG Companies</h3>
</div>
</div> <!-- Header End-->
<!-- Container Section Starts Here -->
<div class='content'>

<!-- Left Panel Start -->
<div class='content-left-panel'>
<a href='/styletwo/Designations.jsp'>Designations</a><br>
<a href='/styletwo/Employees.jsp'>Employees</a>
</div>
<!-- Left Panel End -->

<!-- Right Panel Start -->
<div class='content-right-panel'>
<h1>${messageBean.heading}</h1>
${messageBean.message}
<%
if(messageBean.getGenerateButtons()==true)
{
%>
<table>
<tr>
<td>
<form action='/styletwo/${messageBean.buttonOneAction}'>
<button>${messageBean.buttonOneText}</button>
</form>
</td>
<%
if(messageBean.getGenerateTwoButtons()==true)
{
%>
<td>
<form action='/styletwo/${messageBean.buttonTwoAction}'>
<button>${messageBean.buttonTwoText}</button>
<form>
</td>
<%
}
%>
</tr>
</table>
<%
}
%>
</div>
<!-- Right Panel End -->

</div> <!-- Container Ends Here -->
<!-- Footer Starts Here -->
<div class='footer'>
<center>
<h3>&copy MGCompanies 2025</h3>
</center>
</div> <!-- Footer Ends Here -->
</div> <!-- Main Container ends Here -->
</body>
</html>