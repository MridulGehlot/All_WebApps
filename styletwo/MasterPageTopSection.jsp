<%@taglib uri='/WEB-INF/mytags/mgtags.tld' prefix='mg'%>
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
<img src='/styletwo/images/logo.png' style='float:left;height:90px'>
<div style='margin-top:20px;margin-bottom:20px;margin-left:20px;font-size:20pt;'>
<a href='/styletwo/logout' style='font-size:15pt;float:right;margin-right:100px;'>Logout</a>
<img src='/styletwo/images/user.png' style='float:right;height:40px;margin-right:80px;'>
<h3>MG Companies</h3>
</div>
</div> <!-- Header End-->
<!-- Container Section Starts Here -->
<div class='content'>
<!-- Left Panel Start -->
<div class='content-left-panel'>

<mg:If condition='${module==HOME}'>
<a href='/styletwo/Designations.jsp'>Designations</a><br>
<a href='/styletwo/Employees.jsp'>Employees</a>
</mg:If>

<mg:If condition='${module==DESIGNATION}'>
<b>Designations</b><br>
<a href='/styletwo/Employees.jsp'>Employees</a><br>
<a href='/styletwo/index.jsp'>Home</a>
</mg:If>

<mg:If condition='${module==EMPLOYEE}'>
<a href='/styletwo/Designations.jsp'>Designations</a><br>
<b>Employees</b><br>
<a href='/styletwo/index.jsp'>Home</a>
</mg:If>

<!-- <a href='/styletwo/index.jsp'>Home</a> -->

</div> <!-- Left Panel End -->
<!-- Right Panel Start -->
<div class='content-right-panel'>