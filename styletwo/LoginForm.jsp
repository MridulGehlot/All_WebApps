<jsp:useBean id='errorBean' scope='request' class='com.mg.hr.beans.ErrorBean' />
<!DOCTYPE HTML>
<html>
<head>
<meta chraset='utf-8'>
<title>HR Application</title>
<link rel='stylesheet' type='text/css' href='/styletwo/css/LoginForm.css'>
</head>
<body>
<!-- Main Container Starts Here -->
<div style='widht:90vw;height:auto;border:1px solid black'>
<!-- Header Start-->
<div style='margin:5px;widht:90vw;height:auto;border:1px solid black'>
<img src='/styletwo/images/logo.png' style='float:left;height:90px'>
<div style='margin-top:20px;margin-bottom:20px;margin-left:20px;font-size:20pt;'>
<h3>MG Companies</h3>
</div>
</div> <!-- Header End-->
<!-- Container Section Starts Here -->
<div style='border:1px solid white;width:98vw;height:auto;margin:5px;'>

<!-- Right Panel Start -->
<div style='height:62vh;padding:10px;'>
<center>
<div class="login-box">
<h2>Login</h2>
<form action='/styletwo/Login.jsp'>
<input type="text" name='uname' placeholder="Username" required>
<input type="password" name='pwd' placeholder="Password" required>
<button type="submit">Login</button>
<br>
<p style='color:red;'>${errorBean.error}</p>
</form>
</div>
</center>
</div>
<!-- Right Panel End -->

</div> <!-- Container Ends Here -->
<!-- Footer Starts Here -->
<div style='border:1px solid black;margin:5px;height:auto;'>
<center>
<h3>&copy MGCompanies 2025</h3>
</center>
</div> <!-- Footer Ends Here -->
</div> <!-- Main Container ends Here -->
</body>
</html>