<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Save Data</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="p-4">
<div class="container">
  <h2>Received data</h2>
  <ul>
    <li>Destination: <strong><%= request.getParameter("destination") %></strong></li>
    <li>Date: <strong><%= request.getParameter("date") %></strong></li>
    <li>Budget: <strong><%= request.getParameter("budget") %></strong></li>
  </ul>
  <p><a href="index.html">Back to Home</a></p>
</div>
</body>
</html>