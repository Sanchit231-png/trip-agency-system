package dao;

import model.Booking;
import java.sql.*;
import java.util.*;

public class BookingDAO {

    public boolean bookTrip(Booking booking) {
        String sql = "INSERT INTO bookings (user_id, trip_id, participants, date, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, booking.getUserId());
            stmt.setInt(2, booking.getTripId());
            stmt.setInt(3, booking.getParticipants());
            stmt.setDate(4, booking.getDate());
            stmt.setString(5, booking.getStatus());

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Booking> getBookingsByUser(int userId) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                bookings.add(new Booking(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getInt("trip_id"),
                    rs.getInt("participants"),
                    rs.getDate("date"),
                    rs.getString("status")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }
}
