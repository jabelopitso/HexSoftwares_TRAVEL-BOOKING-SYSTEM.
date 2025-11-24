package com.hexsoftware.travel.model;

import java.time.LocalDate;

public class Hotel {
    private String id;
    private String name;
    private String location;
    private double pricePerNight;
    private int availableRooms;

    public Hotel(String id, String name, String location, double pricePerNight, int availableRooms) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.pricePerNight = pricePerNight;
        this.availableRooms = availableRooms;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public double getPricePerNight() { return pricePerNight; }
    public int getAvailableRooms() { return availableRooms; }
    public void setAvailableRooms(int rooms) { this.availableRooms = rooms; }
}