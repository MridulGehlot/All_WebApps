<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Citizen / Municipality Login - Civic Portal</title>
  <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">

  <style>
    :root {
      --primary: #1e3a8a;
      --primary-light: #3b82f6;
      --background: #f8fafc;
      --white: #ffffff;
      --gray: #64748b;
      --dark: #1e293b;
      --border: #e2e8f0;
    }

    body {
      font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
      background: linear-gradient(135deg, #4f46e5, #3b82f6);
      margin: 0;
      padding: 0;
      min-height: 100vh;
      display: flex;
      flex-direction: column;
    }

    /* Header */
    .header {
      background: var(--white);
      padding: 1rem 2rem;
      box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
    }

    .header .container {
      display: flex;
      align-items: center;
      justify-content: flex-start;
      gap: 10px;
    }

    .header h1 {
      font-size: 1.5rem;
      color: var(--primary);
      font-weight: 700;
      margin: 0;
    }

    .header i {
      font-size: 1.8rem;
      color: var(--primary-light);
    }

    /* Login Section */
    .login-section {
      flex: 1;
      display: flex;
      align-items: center;
      justify-content: center;
      padding: 2rem;
    }

    .login-box {
      background: var(--white);
      border-radius: 12px;
      box-shadow: 0 6px 25px rgba(0, 0, 0, 0.08);
      padding: 2rem;
      width: 100%;
      max-width: 420px;
    }

    .login-box h2 {
      text-align: center;
      font-size: 1.8rem;
      color: var(--primary);
      margin-bottom: 0.5rem;
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 10px;
    }

    .login-box p {
      text-align: center;
      font-size: 0.95rem;
      color: var(--gray);
      margin-bottom: 2rem;
    }

    .input-group {
      margin-bottom: 1.5rem;
    }

    .input-group label {
      display: block;
      font-weight: 600;
      margin-bottom: 6px;
      color: var(--dark);
      font-size: 0.9rem;
    }

    .input-group i {
      margin-right: 8px;
      color: var(--primary-light);
    }

    .input-group input {
      width: 100%;
      padding: 12px;
      border: 1px solid var(--border);
      border-radius: 8px;
      font-size: 0.95rem;
      transition: border-color 0.3s ease, box-shadow 0.3s ease;
    }

    .input-group input:focus {
      border-color: var(--primary-light);
      box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.15);
      outline: none;
    }

    .btn-primary {
      width: 100%;
      background: linear-gradient(135deg, var(--primary), var(--primary-light));
      color: var(--white);
      border: none;
      padding: 12px;
      border-radius: 8px;
      font-weight: 600;
      font-size: 1rem;
      cursor: pointer;
      transition: all 0.3s ease;
      margin-top: 10px;
    }

    .btn-primary:hover {
      background: linear-gradient(135deg, #1e40af, #2563eb);
      box-shadow: 0 5px 15px rgba(37, 99, 235, 0.25);
      transform: translateY(-2px);
    }

    .register-text {
      margin-top: 1.5rem;
      font-size: 0.9rem;
      color: var(--gray);
      text-align: center;
    }

    .register-text a {
      color: var(--primary-light);
      font-weight: 600;
      text-decoration: none;
    }

    .register-text a:hover {
      text-decoration: underline;
    }

    /* Footer */
    .footer {
      background: var(--white);
      padding: 1rem;
      text-align: center;
      font-size: 0.85rem;
      color: var(--gray);
      box-shadow: 0 -2px 8px rgba(0, 0, 0, 0.05);
    }

  </style>
</head>
<body>
  <!-- Header -->
  <header class="header">
    <div class="container">
      <i class="fas fa-city"></i>
      <h1>Civic Portal</h1>
    </div>
  </header>

  <!-- Login Section -->
  <section class="login-section">
    <div class="container">
      <div class="login-box">
        <h2><i class="fas fa-sign-in-alt"></i> Login</h2>
        <p>Please enter your credentials to continue</p>
        
        <!-- Email -->
        <div class="input-group">
          <label for="email"><i class="fas fa-envelope"></i> Email</label>
          <input type="email" id="email" placeholder="Enter your email" required>
        </div>

        <!-- Password -->
        <div class="input-group">
          <label for="password"><i class="fas fa-lock"></i> Password</label>
          <input type="password" id="password" placeholder="Enter your password" required>
        </div>

        <!-- Login Button -->
        <button class="btn-primary" onclick="loginUser(event)">
          <i class="fas fa-arrow-right"></i> Login
        </button>

        <!-- Register Link -->
        <p class="register-text">
          Don’t have an account? 
          <a href="citizenRegister.jsp">Register here</a>
        </p>
      </div>
    </div>
  </section>

  <!-- Footer -->
  <footer class="footer">
    <div class="container">
      <p>©️ 2025 Civic Portal. All Rights Reserved.</p>
    </div>
  </footer>

  <script>
    async function loginUser(event) {
      event.preventDefault();

      const email = document.getElementById("email").value.trim();
      const password = document.getElementById("password").value.trim();

      if (!email || !password) {
        alert("Please enter both email and password");
        return;
      }
      const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
  

      if (!emailRegex.test(email)) {
        alert("Please enter a valid email address");
        return;
      }
      if (password.length < 6) {
        alert("Password must be at least 6 characters long");
        return;
      }
      try {
        const response = await fetch('http://localhost:9696/user/login', {
          method: 'POST',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify({ email, password })
        });

        const data = await response.json();

        if (response.status === 200) {
          window.location.href = '/user/dashboard';
        }
      } catch (error) {
        console.error("Error logging in:", error);
        alert("An error occurred. Please try again later.");
      }
    }
  </script>
</body>
</html>