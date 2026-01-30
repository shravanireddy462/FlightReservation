package model;

import java.time.LocalDateTime;

public class Flight {
    private String flightNumber;
    private String destination;
    private LocalDateTime departureTime;
    private int availableSeats;

    public Flight(String flightNumber, String destination, LocalDateTime departureTime, int availableSeats) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.availableSeats = availableSeats;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void reduceSeats(int seats) {
        availableSeats = availableSeats - seats;
    }

    public String toString() {
        return flightNumber + " to " + destination +
                " at " + departureTime +
                " | Seats left: " + availableSeats;
    }
}

