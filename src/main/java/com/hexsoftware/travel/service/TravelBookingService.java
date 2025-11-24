package com.hexsoftware.travel.service;

import com.hexsoftware.travel.model.*;

import java.time.LocalDateTime;
import java.util.*;

public class TravelBookingService {
    private Map<String, Flight> flights = new HashMap<>();
    private Map<String, Hotel> hotels = new HashMap<>();
    private Map<String, Transportation> transportation = new HashMap<>();
    private Map<String, Booking> bookings = new HashMap<>();
    private Map<String, User> users = new HashMap<>();

    public TravelBookingService() {
        initializeData();
    }

    private void initializeData() {
        // Sample Flights
        flights.put("FL001", new Flight("FL001", "SkyAir", "NYC", "LAX", 
            LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(5), 299.99, 50));
        flights.put("FL002", new Flight("FL002", "AirWings", "NYC", "MIA", 
            LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(2).plusHours(3), 199.99, 30));
        flights.put("FL003", new Flight("FL003", "JetStream", "LAX", "NYC", 
            LocalDateTime.now().plusDays(3), LocalDateTime.now().plusDays(3).plusHours(5), 319.99, 40));
        flights.put("FL004", new Flight("FL004", "SkyAir", "MIA", "LAX", 
            LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(6), 279.99, 25));
        
        // Sample Hotels
        hotels.put("HT001", new Hotel("HT001", "Grand Plaza", "LAX", 150.0, 20));
        hotels.put("HT002", new Hotel("HT002", "Ocean View Resort", "MIA", 200.0, 15));
        hotels.put("HT003", new Hotel("HT003", "City Center Hotel", "NYC", 180.0, 25));
        hotels.put("HT004", new Hotel("HT004", "Budget Inn", "LAX", 80.0, 30));
        hotels.put("HT005", new Hotel("HT005", "Luxury Suites", "NYC", 350.0, 10));
        
        // Sample Transportation
        transportation.put("TR001", new Transportation("TR001", "Bus", "LAX", "NYC", 
            LocalDateTime.now().plusDays(1).plusHours(6), 25.0, 30));
        transportation.put("TR002", new Transportation("TR002", "Train", "NYC", "MIA", 
            LocalDateTime.now().plusDays(2).plusHours(8), 45.0, 50));
        transportation.put("TR003", new Transportation("TR003", "Shuttle", "MIA", "LAX", 
            LocalDateTime.now().plusDays(1).plusHours(4), 35.0, 20));
        transportation.put("TR004", new Transportation("TR004", "Bus", "NYC", "LAX", 
            LocalDateTime.now().plusDays(3).plusHours(2), 30.0, 40));
    }

    public Booking bookFlight(String userId, String flightId) {
        Flight flight = flights.get(flightId);
        if (flight != null && flight.getAvailableSeats() > 0) {
            flight.setAvailableSeats(flight.getAvailableSeats() - 1);
            String bookingId = "BK" + System.currentTimeMillis();
            Booking booking = new Booking(bookingId, userId, flightId, "FLIGHT", flight.getPrice());
            bookings.put(bookingId, booking);
            return booking;
        }
        return null;
    }

    public Booking bookHotel(String userId, String hotelId, int nights) {
        Hotel hotel = hotels.get(hotelId);
        if (hotel != null && hotel.getAvailableRooms() > 0) {
            hotel.setAvailableRooms(hotel.getAvailableRooms() - 1);
            String bookingId = "BK" + System.currentTimeMillis();
            double totalPrice = hotel.getPricePerNight() * nights;
            Booking booking = new Booking(bookingId, userId, hotelId, "HOTEL", totalPrice);
            bookings.put(bookingId, booking);
            return booking;
        }
        return null;
    }

    public Booking bookTransportation(String userId, String transportId) {
        Transportation transport = transportation.get(transportId);
        if (transport != null && transport.getAvailableSeats() > 0) {
            transport.setAvailableSeats(transport.getAvailableSeats() - 1);
            String bookingId = "BK" + System.currentTimeMillis();
            Booking booking = new Booking(bookingId, userId, transportId, "TRANSPORT", transport.getPrice());
            bookings.put(bookingId, booking);
            return booking;
        }
        return null;
    }

    public List<Flight> searchFlights(String origin, String destination) {
        return flights.values().stream()
            .filter(f -> f.getOrigin().equalsIgnoreCase(origin.trim()) && 
                        f.getDestination().equalsIgnoreCase(destination.trim()))
            .toList();
    }

    public List<Hotel> searchHotels(String location) {
        return hotels.values().stream()
            .filter(h -> h.getLocation().equalsIgnoreCase(location.trim()))
            .toList();
    }

    public List<Transportation> searchTransportation(String origin, String destination) {
        return transportation.values().stream()
            .filter(t -> t.getOrigin().equalsIgnoreCase(origin.trim()) && 
                        t.getDestination().equalsIgnoreCase(destination.trim()))
            .toList();
    }

    public void addUser(User user) {
        users.put(user.getId(), user);
    }

    public List<Booking> getUserBookings(String userId) {
        return bookings.values().stream()
            .filter(b -> b.getUserId().equals(userId))
            .toList();
    }
}