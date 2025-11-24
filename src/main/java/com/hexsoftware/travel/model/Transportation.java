package com.hexsoftware.travel.model;

import java.time.LocalDateTime;

public class Transportation {
    private String id;
    private String type;
    private String origin;
    private String destination;
    private LocalDateTime departureTime;
    private double price;
    private int availableSeats;

    public Transportation(String id, String type, String origin, String destination, 
                         LocalDateTime departureTime, double price, int availableSeats) {
        this.id = id;
        this.type = type;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.price = price;
        this.availableSeats = availableSeats;
    }

    public String getId() { return id; }
    public String getType() { return type; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public double getPrice() { return price; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int seats) { this.availableSeats = seats; }
}