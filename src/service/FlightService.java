package service;

import model.Flight;
import model.Reservation;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FlightService {

    private List<Flight> flights = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public FlightService(List<Flight> flights) {
        this.flights.addAll(flights);
    }

    public List<Flight> searchFlights(String destination, LocalDateTime dateTime) {
        List<Flight> result = new ArrayList<>();
        LocalDate day = dateTime.toLocalDate();

        for (Flight f : flights) {
            if (f.getDestination().equalsIgnoreCase(destination)
                    && f.getDepartureTime().toLocalDate().equals(day)
                    && f.getAvailableSeats() > 0) {
                result.add(f);
            }
        }
        return result;
    }

    public Reservation bookFlight(String customerName, Flight flight, int seats) {
        if (flight.getAvailableSeats() < seats) {
            return null; // not enough seats
        }

        flight.reduceSeats(seats);
        Reservation r = new Reservation(customerName, flight, seats);
        reservations.add(r);
        return r;
    }

    public List<Reservation> getReservationsForCustomer(String name) {
        List<Reservation> result = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getCustomerName().equalsIgnoreCase(name)) {
                result.add(r);
            }
        }
        return result;
    }

    public List<Flight> getAllFlights() {
        return flights;
    }
}

