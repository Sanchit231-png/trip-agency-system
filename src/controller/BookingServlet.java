package controller;

import dao.BookingDAO;
import model.Booking;
import model.User;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

public class BookingServlet extends HttpServlet {

    private BookingDAO bookingDAO = new BookingDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        Booking booking = new Booking();
        booking.setUserId(user.getId());
        booking.setTripId(Integer.parseInt(req.getParameter("tripId")));
        booking.setParticipants(Integer.parseInt(req.getParameter("participants")));
        booking.setDate(Date.valueOf(req.getParameter("date")));
        booking.setStatus("pending");

        boolean success = bookingDAO.bookTrip(booking);
        res.sendRedirect(success ? "trips.jsp?booked=1" : "bookTrip.jsp?error=1");
    }
}
