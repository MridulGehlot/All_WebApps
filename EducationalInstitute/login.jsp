<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login Page</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 50px;
        }
        form {
            max-width: 300px;
            margin: auto;
        }
        label, input {
            display: block;
            width: 100%;
            margin-bottom: 10px;
        }
        h2 {
            text-align: center;
        }
        .container {
            display: flex;
            justify-content: center;
            background-color: lightseagreen;
        }
        .loginForm {
            padding: 20px;
            border: 1px solid black;
            margin: 5px;
        }
    </style>
</head>
<body>
    <div id="container">
    <div id="loginForm">
    <h2>Login</h2>
    <form action="api/masterLogin/login" method="post">
        <label for="username">Username:</label>
        <input type="text" id="username" name="username" required><br><br>
        <label for="password">Password:</label>
        <input type="password" id="password" name="password" required><br><br>
        <input type="submit" value="Login">
    </form>
    </div>
    </div>
</body>
</html>