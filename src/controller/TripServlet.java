package controller;

import dao.TripDAO;
import model.Trip;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class TripServlet extends HttpServlet {

    private TripDAO tripDAO = new TripDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        List<Trip> trips = tripDAO.getAllTrips();
        req.setAttribute("trips", trips);
        RequestDispatcher rd = req.getRequestDispatcher("trips.jsp");
        rd.forward(req, res);
    }
}
