<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html>
  <head>
    <meta charset="utf-8" />
    <title>Subscribed - TravelX</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  </head>
  <body class="p-4">
    <div class="container">
      <h2>Subscription</h2>
      <p>Email: <strong><%= request.getParameter("email") %></strong></p>
      <p>You've been subscribed to our newsletter. Check your email for confirmation.</p>
      <p><a href="index.html">Back to Home</a></p>
    </div>
  </body>
</html>