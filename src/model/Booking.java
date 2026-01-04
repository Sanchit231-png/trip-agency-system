package model;

import java.sql.Date;

public class Booking {
    private int id;
    private int userId;
    private int tripId;
    private int participants;
    private Date date;
    private String status;

    public Booking() {}

    public Booking(int id, int userId, int tripId, int participants, Date date, String status) {
        this.id = id;
        this.userId = userId;
        this.tripId = tripId;
        this.participants = participants;
        this.date = date;
        this.status = status;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getTripId() { return tripId; }
    public void setTripId(int tripId) { this.tripId = tripId; }

    public int getParticipants() { return participants; }
    public void setParticipants(int participants) { this.participants = participants; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
