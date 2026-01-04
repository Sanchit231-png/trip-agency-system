package controller;

import dao.TripDAO;
import model.Trip;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class AdminServlet extends HttpServlet {

    private TripDAO tripDAO = new TripDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("addTrip".equals(action)) {
            Trip trip = new Trip();
            trip.setTitle(req.getParameter("title"));
            trip.setDestination(req.getParameter("destination"));
            trip.setDuration(Integer.parseInt(req.getParameter("duration")));
            trip.setPrice(Double.parseDouble(req.getParameter("price")));
            trip.setActivityType(req.getParameter("activity_type"));
            trip.setDescription(req.getParameter("description"));
            trip.setAvailability(Integer.parseInt(req.getParameter("availability")));

            boolean added = tripDAO.addTrip(trip);
            res.sendRedirect(added ? "admin/dashboard.jsp" : "admin/addTrip.jsp?error=1");
        }
    }
}
