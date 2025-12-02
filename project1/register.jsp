<jsp:include page="MasterPageTop.jsp"/>
<style>
    .login-container {
        max-width: 400px;
        margin: 0 auto;
        padding: 20px;
        border: 1px solid #ccc;
        border-radius: 5px;
        background-color: #f9f9f9;
    }
    label {
        display: block;
        margin-bottom: 5px;
    }
    label.error{
        color: red;
        font-size: 14px;
        margin-top: 5px;
        display: block;
    }
    input {
        width: 100%;
        padding: 8px;
        margin-bottom: 10px;
        border: 1px solid #ccc;
        border-radius: 4px;
    }
    a {
        text-decoration: none;
        color: #007bff;
    }
</style>
<div class="login-container">
    <form id="RegisterForm">
        <label for="first-name">First Name:</label><input type="text" name="first-name" ><br>
        <label for="last-name">Last Name:</label><input type="text" name="last-name" ><br>
        <label for="username">Username:</label><input type="text" name="username" ><br>
        <label for="password">Password:</label><input type="password" name="password" ><br>
        <label for="email">Email:</label><input type="email" name="email" ><br>
        <button type="submit">Register</button>
        <button type="button"><a href="index.jsp">Cancel</a></button>
    </form>
</div>
<jsp:include page="MasterPageBottom.jsp"/>
