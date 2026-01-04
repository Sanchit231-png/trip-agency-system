<%@ page session="true" %>
<%@ page import="model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"admin".equals(user.getRole())) {
        response.sendRedirect("../login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
</head>
<body>
    <h2>Admin Dashboard</h2>

    <p>Welcome, <%= user.getName() %>!</p>
    <a href="addTrip.jsp">Add New Trip</a> |
    <a href="bookings.jsp">View Bookings</a> |
    <a href="../index.jsp">Logout</a>
</body>
</html>
