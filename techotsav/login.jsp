<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Login Result</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="p-4">
<div class="container">
  <h2>Login result</h2>
  <p>
    Email: <strong><%= request.getParameter("email") == null ? "(not provided)" : request.getParameter("email") %></strong>
  </p>
  <p>
    Remember me: <strong><%= request.getParameter("remember") == null ? "No" : "Yes" %></strong>
  </p>
  <p>If this were a full app you'd now be authenticated and redirected. For now, <a href="index.html">return home</a>.</p>
</div>
</body>
</html>