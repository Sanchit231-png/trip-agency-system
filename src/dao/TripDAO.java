package dao;

import model.Trip;
import java.sql.*;
import java.util.*;

public class TripDAO {

    public List<Trip> getAllTrips() {
        List<Trip> trips = new ArrayList<>();
        String sql = "SELECT * FROM trips";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Trip t = new Trip(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("destination"),
                    rs.getInt("duration"),
                    rs.getDouble("price"),
                    rs.getString("activity_type"),
                    rs.getString("description"),
                    rs.getInt("availability")
                );
                trips.add(t);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return trips;
    }

    public boolean addTrip(Trip trip) {
        String sql = "INSERT INTO trips (title, destination, duration, price, activity_type, description, availability) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, trip.getTitle());
            stmt.setString(2, trip.getDestination());
            stmt.setInt(3, trip.getDuration());
            stmt.setDouble(4, trip.getPrice());
            stmt.setString(5, trip.getActivityType());
            stmt.setString(6, trip.getDescription());
            stmt.setInt(7, trip.getAvailability());

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // More methods for update/delete can be added as needed
}
