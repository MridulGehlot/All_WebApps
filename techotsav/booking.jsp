<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html>
  <head>
    <meta charset="utf-8" />
    <title>Booking Confirmation - TravelX</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  </head>
  <body class="p-4">
    <div class="container">
      <h2>Booking Received</h2>
      <p>Package: <strong><%= request.getParameter("packageName") %></strong></p>
      <p>Name: <strong><%= request.getParameter("fullname") %></strong></p>
      <p>Email: <strong><%= request.getParameter("email") %></strong></p>
      <p>Phone: <strong><%= request.getParameter("phone") %></strong></p>
      <p>Travel Date: <strong><%= request.getParameter("travelDate") %></strong></p>
      <p>Thank you! Our team will contact you with payment options.</p>
      <p><a href="index.html">Back to Home</a></p>
    </div>
  </body>
</html>