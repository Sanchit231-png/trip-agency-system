package model;

public class Trip {
    private int id;
    private String title;
    private String destination;
    private int duration;
    private double price;
    private String activityType;
    private String description;
    private int availability;

    public Trip() {}

    public Trip(int id, String title, String destination, int duration, double price, String activityType, String description, int availability) {
        this.id = id;
        this.title = title;
        this.destination = destination;
        this.duration = duration;
        this.price = price;
        this.activityType = activityType;
        this.description = description;
        this.availability = availability;
    }

    // Getters and setters...
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getActivityType() { return activityType; }
    public void setActivityType(String activityType) { this.activityType = activityType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getAvailability() { return availability; }
    public void setAvailability(int availability) { this.availability = availability; }
}
