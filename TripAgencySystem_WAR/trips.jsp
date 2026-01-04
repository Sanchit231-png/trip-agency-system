<%@ page import="model.Trip,java.util.List" %>
<%@ page session="true" %>
<%@ page language="java" %>

<%
    List<Trip> trips = (List<Trip>) request.getAttribute("trips");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Available Trips</title>
</head>
<body>
    <h2>Available Trips</h2>

    <% if (trips != null) {
        for (Trip trip : trips) { %>
            <div style="border:1px solid #ccc; padding:10px; margin:10px;">
                <h3><%= trip.getTitle() %></h3>
                <p>Destination: <%= trip.getDestination() %></p>
                <p>Duration: <%= trip.getDuration() %> days</p>
                <p>Price: £<%= trip.getPrice() %></p>
                <p>Activity: <%= trip.getActivityType() %></p>
                <p><%= trip.getDescription() %></p>
                <p>Available Slots: <%= trip.getAvailability() %></p>
                <form action="bookTrip.jsp" method="get">
                    <input type="hidden" name="tripId" value="<%= trip.getId() %>">
                    <button type="submit">Book Now</button>
                </form>
            </div>
    <%  }
       } else { %>
        <p>No trips found.</p>
    <% } %>

    <br/><a href="index.jsp">Back to Home</a>
</body>
</html>
