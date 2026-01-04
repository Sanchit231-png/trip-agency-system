package ml;

import java.io.FileWriter;
import java.sql.*;

public class DataExporter {
    public static void main(String[] args) {
        try {
            // ✅ Explicitly load the JDBC driver (this fixes your error)
            Class.forName("org.sqlite.JDBC");

            String dbURL = "jdbc:sqlite:C:\\Users\\Administrator\\Desktop\\TripAgencySystem\\db\\trip_agency.db";
            String outputFile = "data/bookings.arff";

            try (Connection conn = DriverManager.getConnection(dbURL);
                 FileWriter writer = new FileWriter(outputFile)) {

                // Write ARFF header
                writer.write("@relation bookings\n\n");
                writer.write("@attribute destination string\n");
                writer.write("@attribute price numeric\n");
                writer.write("@attribute duration numeric\n");
                writer.write("@attribute activity_type {Adventure,Culture,Relaxation}\n");
                writer.write("@attribute booked {yes,no}\n\n");
                writer.write("@data\n");

                String sql = """
                    SELECT t.destination, t.price, t.duration, t.activity_type,
                           CASE WHEN b.trip_id IS NOT NULL THEN 'yes' ELSE 'no' END AS booked
                    FROM trips t
                    LEFT JOIN (
                        SELECT DISTINCT trip_id FROM bookings
                    ) b ON t.id = b.trip_id;
                """;

                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql);

                while (rs.next()) {
                    writer.write(String.format(
                        "'%s',%.2f,%d,%s,%s\n",
                        rs.getString("destination"),
                        rs.getDouble("price"),
                        rs.getInt("duration"),
                        rs.getString("activity_type"),
                        rs.getString("booked")
                    ));
                }

                System.out.println("✅ bookings.arff successfully generated.");

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
