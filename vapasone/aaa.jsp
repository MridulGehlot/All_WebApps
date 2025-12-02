<!DOCTYPE HTML>
<html lang='en'>
<head>
<title>First Application (Using JSP)</title>
</head>
<body>

<%
String nm=request.getParameter("nm");
String ct=request.getParameter("ct");
String gg=request.getParameter("gdr");
System.out.println("Data Arrived");
System.out.println("Name = "+nm);
System.out.println("City = "+ct);
System.out.println("Gender = "+gg);
%>
Data Saved <br>
Name : <%=nm%> <br>
<%
out.println("City : "+ct);
%>
<br>
Gender : <%=gg%> <br>
</body>
</html>