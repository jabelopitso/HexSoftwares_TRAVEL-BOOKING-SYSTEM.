# HexSoftware Travel Booking System

A console-based travel booking application built with Java that allows users to search and book flights, hotels, and transportation services.

## Features

- **Flight Booking**: Search and book flights between major cities
- **Hotel Reservations**: Find and reserve hotel rooms with flexible night stays
- **Transportation**: Book buses, trains, and shuttles between destinations
- **Booking Management**: View all your bookings with status tracking
- **Interactive Menu**: User-friendly console interface with help system

## Available Locations

- **NYC** (New York City)
- **LAX** (Los Angeles)
- **MIA** (Miami)

## Requirements

- Java 11 or higher
- Maven 3.6+

## Installation & Setup

1. Clone the repository:
```bash
git clone <repository-url>
cd HexSoftwares_TRAVEL-BOOKING-SYSTEM
```

2. Compile and run:
```bash
mvn compile exec:java -Dexec.mainClass="com.hexsoftware.travel.TravelBookingApp"
```

## Usage

1. **Start the application** - The system logs you in as "John Doe"
2. **Search services** - Use options 1-3 to find available flights, hotels, or transportation
3. **Book services** - Use options 4-6 with the service ID from your search results
4. **View bookings** - Option 7 shows all your confirmed reservations
5. **Get help** - Option 8 displays detailed usage instructions

## Sample Data

### Flights
- FL001: SkyAir NYC→LAX ($299.99)
- FL002: AirWings NYC→MIA ($199.99)
- FL003: JetStream LAX→NYC ($319.99)
- FL004: SkyAir MIA→LAX ($279.99)

### Hotels
- HT001: Grand Plaza (LAX) - $150/night
- HT002: Ocean View Resort (MIA) - $200/night
- HT003: City Center Hotel (NYC) - $180/night
- HT004: Budget Inn (LAX) - $80/night
- HT005: Luxury Suites (NYC) - $350/night

### Transportation
- TR001: Bus LAX→NYC ($25)
- TR002: Train NYC→MIA ($45)
- TR003: Shuttle MIA→LAX ($35)
- TR004: Bus NYC→LAX ($30)

## Project Structure

```
src/main/java/com/hexsoftware/travel/
├── model/
│   ├── Booking.java
│   ├── Flight.java
│   ├── Hotel.java
│   ├── Transportation.java
│   └── User.java
├── service/
│   └── TravelBookingService.java
└── TravelBookingApp.java
```

## Example Workflow

1. Search flights: NYC to LAX
2. Note flight ID (e.g., FL001)
3. Book flight using FL001
4. Search hotels in LAX
5. Book hotel for desired nights
6. View all bookings to confirm

## License

© 2024 HexSoftware. All rights reserved.