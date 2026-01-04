<%@ page import="model.Trip" %>
<%@ page session="true" %>
<%
    String tripId = request.getParameter("tripId");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Book Trip</title>
</head>
<body>
    <h2>Book Your Trip</h2>

    <form action="book" method="post">
        <input type="hidden" name="tripId" value="<%= tripId %>">

        Number of Participants: <input type="number" name="participants" min="1" required /><br/>
        Preferred Date: <input type="date" name="date" required /><br/>

        <button type="submit">Book Now</button>
    </form>

    <% if (request.getParameter("error") != null) { %>
        <p style="color:red;">Booking failed. Please try again.</p>
    <% } %>
    <% if (request.getParameter("booked") != null) { %>
        <p style="color:green;">Trip booked successfully!</p>
    <% } %>

    <br/><a href="trips">Back to Trips</a>
</body>
</html>
