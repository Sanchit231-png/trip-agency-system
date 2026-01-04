<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>
    <h2>Login</h2>
    <form action="auth" method="post">
        <input type="hidden" name="action" value="login" />
        Email: <input type="email" name="email" required /><br/>
        Password: <input type="password" name="password" required /><br/>
        <button type="submit">Login</button>
    </form>

    <% if (request.getParameter("error") != null) { %>
        <p style="color:red;">Invalid credentials. Please try again.</p>
    <% } %>

    <a href="register.jsp">New user? Register here</a>
</body>
</html>
