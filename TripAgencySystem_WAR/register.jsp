<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
</head>
<body>
    <h2>Create an Account</h2>
    <form action="auth" method="post">
        <input type="hidden" name="action" value="register" />
        Name: <input type="text" name="name" required /><br/>
        Email: <input type="email" name="email" required /><br/>
        Password: <input type="password" name="password" required /><br/>
        <button type="submit">Register</button>
    </form>
    <a href="login.jsp">Already have an account? Login</a>
</body>
</html>
