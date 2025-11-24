package com.hexsoftware.travel.model;

import java.time.LocalDateTime;

public class Booking {
    private String id;
    private String userId;
    private String serviceId;
    private String serviceType;
    private LocalDateTime bookingTime;
    private double totalPrice;
    private String status;

    public Booking(String id, String userId, String serviceId, String serviceType, double totalPrice) {
        this.id = id;
        this.userId = userId;
        this.serviceId = serviceId;
        this.serviceType = serviceType;
        this.bookingTime = LocalDateTime.now();
        this.totalPrice = totalPrice;
        this.status = "CONFIRMED";
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getServiceId() { return serviceId; }
    public String getServiceType() { return serviceType; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public double getTotalPrice() { return totalPrice; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}