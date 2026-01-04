<!DOCTYPE html>
<html>
<head>
    <title>Add Trip</title>
</head>
<body>
    <h2>Add New Trip</h2>

    <form action="../admin" method="post">
        <input type="hidden" name="action" value="addTrip">

        Title: <input type="text" name="title" required /><br/>
        Destination: <input type="text" name="destination" required /><br/>
        Duration (days): <input type="number" name="duration" required /><br/>
        Price: <input type="number" step="0.01" name="price" required /><br/>
        Activity Type: <input type="text" name="activity_type" /><br/>
        Description: <textarea name="description"></textarea><br/>
        Availability: <input type="number" name="availability" required /><br/>

        <button type="submit">Add Trip</button>
    </form>

    <% if (request.getParameter("error") != null) { %>
        <p style="color:red;">Failed to add trip. Try again.</p>
    <% } %>

    <br/><a href="dashboard.jsp">Back to Dashboard</a>
</body>
</html>
