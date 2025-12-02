<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Municipality Registration - Voice Municipal Assistant</title>
  <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <style>
    :root {
      --primary: #1e3a8a;
      --primary-light: #3b82f6;
      --border: #e2e8f0;
      --text-dark: #1e293b;
      --text-light: #64748b;
      --background: #f1f5f9;
      --white: #ffffff;
    }

    body {
      margin: 0;
      font-family: "Segoe UI", sans-serif;
      background: linear-gradient(135deg, #6366f1, #3b82f6);
      min-height: 100vh;
      display: flex;
      flex-direction: column;
    }

    header {
      background: var(--white);
      padding: 18px 40px;
      color: var(--primary);
      font-size: 22px;
      font-weight: 700;
      box-shadow: 0 2px 8px rgba(0,0,0,0.05);
      text-align: center;
    }

    .container {
      flex: 1;
      display: flex;
      justify-content: center;
      align-items: flex-start;
      padding: 2rem 1rem;
    }

    .card {
      background: var(--white);
      padding: 2.5rem;
      border-radius: 12px;
      box-shadow: 0 6px 20px rgba(0,0,0,0.08);
      width: 100%;
      max-width: 500px;
    }

    .card h2 {
      margin-bottom: 8px;
      color: var(--primary);
      text-align: center;
      font-size: 1.8rem;
    }

    .card p {
      text-align: center;
      color: var(--text-light);
      margin-bottom: 2rem;
      font-size: 0.95rem;
    }

    .input-group {
      margin-bottom: 1.5rem;
      position: relative;
    }

    .input-group label {
      display: block;
      font-weight: 600;
      margin-bottom: 6px;
      color: var(--text-dark);
      font-size: 0.9rem;
    }

    .input-group input {
      width: 100%;
      padding: 12px 12px;
      border-radius: 8px;
      border: 1px solid var(--border);
      font-size: 0.95rem;
      transition: all 0.3s ease;
      cursor: pointer;
    }

    .input-group input:focus {
      border-color: var(--primary-light);
      box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.15);
      outline: none;
    }

    .btn {
      width: 100%;
      padding: 14px;
      background: linear-gradient(135deg, var(--primary), var(--primary-light));
      border: none;
      border-radius: 8px;
      color: white;
      font-weight: 600;
      font-size: 1rem;
      cursor: pointer;
      transition: all 0.3s ease;
      margin-top: 5px;
    }

    .btn:hover {
      background: linear-gradient(135deg, #1e40af, #2563eb);
      box-shadow: 0 5px 15px rgba(37, 99, 235, 0.25);
      transform: translateY(-2px);
    }

    .link {
      margin-top: 1.5rem;
      text-align: center;
      font-size: 0.9rem;
    }

    .link a {
      color: var(--primary-light);
      text-decoration: none;
      font-weight: 600;
    }

    .link a:hover {
      text-decoration: underline;
    }

    @media (max-width: 768px) {
      .card {
        padding: 1.5rem;
      }
    }

    @media (max-width: 480px) {
      header {
        font-size: 18px;
        padding: 14px;
      }
      .card h2 {
        font-size: 1.5rem;
      }
      .btn {
        font-size: 0.9rem;
        padding: 12px;
      }
    }
  </style>
</head>
<body>
  <header>Municipal Portal</header>
  <div class="container">
    <div class="card">
      <h2>Register Your Municipality</h2>
      <p>Fill in the details below to create your municipal account</p>
      <form id="registerForm">
        <div class="input-group">
          <label for="name">Municipality Name</label>
          <input type="text" id="name" required>
        </div>
        <div class="input-group">
          <label for="city">City</label>
          <input type="text" id="city" required>
        </div>
        <div class="input-group">
          <label for="email">Email</label>
          <input type="email" id="email" required>
        </div>
        <div class="input-group">
          <label for="password">Password</label>
          <input type="password" id="password" required>

          <label for="location">Location</label>
          <input type="text" id="location" required>

          <label for="phoneNumber">Phone Number</label>
          <input type="text" id="phoneNumber" required>

        </div>
        <button type="submit" class="btn">Register</button>
      </form>
      <div class="link">
        <p>Already have an account? <a href="/Hackwave/authorityLogin.jsp">Login</a></p>
      </div>
    </div>
  </div>

<script>
  const registerForm = document.getElementById('registerForm');
  registerForm.addEventListener('submit', function(e) {
    e.preventDefault();
    $.ajax({
      url: '/Hackwave/registerAuthority',
      method: 'POST', // Use POST for registration
      contentType: 'application/x-www-form-urlencoded',
      data: {
        name: $('#name').val(),
        city: $('#city').val(),
        email: $('#email').val(),
        password: $('#password').val(),
        location: $('#location').val(),
        phoneNumber: $('#phoneNumber').val()
      },
      success: function(response) {
        alert("Municipality registered successfully!");
        registerForm.reset();
      },
      error: function(xhr, status, error) {
        alert("An error occurred. Please try again.");
      }
    });
  });
</script>

</body>
</html>