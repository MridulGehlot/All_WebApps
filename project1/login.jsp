<jsp:include page="MasterPageTop.jsp" />
<style>
    .login-container {
        max-width: 400px;
        margin: 0 auto;
        padding: 20px;
        border: 1px solid #ccc;
        border-radius: 5px;
        background-color: #f9f9f9;
    }
    .login-container label {
        display: block;
        margin-bottom: 10px;
    }
    .login-container input {
        width: 100%;
        padding: 8px;
        margin-bottom: 10px;
        border: 1px solid #ccc;
        border-radius: 4px;
    }
    label.error {
        color: red;
        font-size: 0.875em;
        margin-top: 5px;
    }
</style>
<div class="login-container">
    <form id="loginForm">
        <label for="username">Username:</label><input type="text" name="username" ><br>
        <label for="password">Password:</label><input type="password" name="password" ><br>
        <button type="submit">Login</button>
        <button type="button" onclick="location.href='index.jsp'">Cancel</button><br><br>
        Don't have an account? <a href="register.jsp">Register here</a>.
    </form>
</div>
<jsp:include page="MasterPageBottom.jsp" />