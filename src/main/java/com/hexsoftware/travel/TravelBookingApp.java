package com.hexsoftware.travel;

import com.hexsoftware.travel.model.*;
import com.hexsoftware.travel.service.TravelBookingService;
import java.util.Scanner;

public class TravelBookingApp {
    private static TravelBookingService bookingService = new TravelBookingService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        User user = new User("U001", "John Doe", "john@example.com");
        bookingService.addUser(user);

        System.out.println("=== Welcome to HexSoftware Travel Booking System ===");
        System.out.println("Logged in as: " + user.getName() + " (" + user.getEmail() + ")");
        System.out.println("Available locations: NYC, LAX, MIA");
        
        while (true) {
            System.out.println("\n1. Search Flights\n2. Search Hotels\n3. Search Transportation\n4. Book Flight\n5. Book Hotel\n6. Book Transportation\n7. View Bookings\n8. Help\n9. Exit");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    searchFlights();
                    break;
                case 2:
                    searchHotels();
                    break;
                case 3:
                    searchTransportation();
                    break;
                case 4:
                    bookFlight(user.getId());
                    break;
                case 5:
                    bookHotel(user.getId());
                    break;
                case 6:
                    bookTransportation(user.getId());
                    break;
                case 7:
                    viewBookings(user.getId());
                    break;
                case 8:
                    showHelp();
                    break;
                case 9:
                    System.out.println("Thank you for using our service!");
                    return;
                default:
                    System.out.println("Invalid option");
                    break;
            }
        }
    }

    private static void searchFlights() {
        System.out.print("Origin: ");
        String origin = scanner.nextLine();
        System.out.print("Destination: ");
        String destination = scanner.nextLine();
        
        var flights = bookingService.searchFlights(origin, destination);
        if (flights.isEmpty()) {
            System.out.println("No flights found for " + origin + " to " + destination);
        } else {
            System.out.println("\nAvailable Flights:");
            flights.forEach(flight -> 
                System.out.println(flight.getId() + " - " + flight.getAirline() + 
                    " | $" + flight.getPrice() + " | Seats: " + flight.getAvailableSeats()));
        }
    }

    private static void searchHotels() {
        System.out.print("Location: ");
        String location = scanner.nextLine();
        
        var hotels = bookingService.searchHotels(location);
        if (hotels.isEmpty()) {
            System.out.println("No hotels found in " + location);
        } else {
            System.out.println("\nAvailable Hotels:");
            hotels.forEach(hotel -> 
                System.out.println(hotel.getId() + " - " + hotel.getName() + 
                    " | $" + hotel.getPricePerNight() + "/night | Rooms: " + hotel.getAvailableRooms()));
        }
    }

    private static void searchTransportation() {
        System.out.print("Origin: ");
        String origin = scanner.nextLine();
        System.out.print("Destination: ");
        String destination = scanner.nextLine();
        
        var transports = bookingService.searchTransportation(origin, destination);
        if (transports.isEmpty()) {
            System.out.println("No transportation found for " + origin + " to " + destination);
        } else {
            System.out.println("\nAvailable Transportation:");
            transports.forEach(transport -> 
                System.out.println(transport.getId() + " - " + transport.getType() + 
                    " | $" + transport.getPrice() + " | Seats: " + transport.getAvailableSeats()));
        }
    }

    private static void bookFlight(String userId) {
        System.out.print("Flight ID: ");
        String flightId = scanner.nextLine();
        
        Booking booking = bookingService.bookFlight(userId, flightId);
        if (booking != null) {
            System.out.println("Flight booked! Booking ID: " + booking.getId());
        } else {
            System.out.println("Booking failed - flight not available");
        }
    }

    private static void bookHotel(String userId) {
        System.out.print("Hotel ID: ");
        String hotelId = scanner.nextLine();
        System.out.print("Number of nights: ");
        int nights = scanner.nextInt();
        
        Booking booking = bookingService.bookHotel(userId, hotelId, nights);
        if (booking != null) {
            System.out.println("Hotel booked! Booking ID: " + booking.getId() + " Total: $" + booking.getTotalPrice());
        } else {
            System.out.println("Booking failed - hotel not available");
        }
    }

    private static void bookTransportation(String userId) {
        System.out.print("Transportation ID: ");
        String transportId = scanner.nextLine();
        
        Booking booking = bookingService.bookTransportation(userId, transportId);
        if (booking != null) {
            System.out.println("Transportation booked! Booking ID: " + booking.getId());
        } else {
            System.out.println("Booking failed - transportation not available");
        }
    }

    private static void viewBookings(String userId) {
        var bookings = bookingService.getUserBookings(userId);
        if (bookings.isEmpty()) {
            System.out.println("You have no bookings yet.");
        } else {
            System.out.println("\nYour Bookings:");
            bookings.forEach(booking -> 
                System.out.println(booking.getId() + " - " + booking.getServiceType() + 
                    " | $" + booking.getTotalPrice() + " | Status: " + booking.getStatus() + 
                    " | Booked: " + booking.getBookingTime().toLocalDate()));
        }
    }

    private static void showHelp() {
        System.out.println("\n=== HELP - HexSoftware Travel Booking System ===");
        System.out.println("1. Search Flights - Find available flights by origin and destination");
        System.out.println("2. Search Hotels - Find hotels by location");
        System.out.println("3. Search Transportation - Find transport options between cities");
        System.out.println("4. Book Flight - Reserve a flight using Flight ID");
        System.out.println("5. Book Hotel - Reserve hotel rooms with number of nights");
        System.out.println("6. Book Transportation - Reserve transportation using Transport ID");
        System.out.println("7. View Bookings - See all your current bookings");
        System.out.println("8. Help - Show this help menu");
        System.out.println("9. Exit - Close the application");
        System.out.println("\nTip: Search for services first, note the ID, then use that ID to book.");
    }
}