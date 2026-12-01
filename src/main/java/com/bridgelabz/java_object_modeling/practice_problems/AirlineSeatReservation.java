package com.bridgelabz.java_object_modeling.practice_problems;

/**
 * Manage seat reservations for a small airline flight.
 * Prevent duplicate bookings and reject unavailable seat numbers.
 */
public class AirlineSeatReservation {
    private final java.util.Set<String> seats;
    private final java.util.Set<String> reserved = new java.util.HashSet<>();
    // Create a flight with a fixed set of available seat labels.
    public AirlineSeatReservation(java.util.Set<String> seats) { this.seats = new java.util.HashSet<>(seats); }
    // Reserve a seat when it exists and is not already taken.
    public boolean reserve(String seat) { return seats.contains(seat) && reserved.add(seat); }
    // Cancel an existing seat reservation.
    public boolean cancel(String seat) { return reserved.remove(seat); }
    // Return the number of seats that remain unreserved.
    public int availableSeats() { return seats.size() - reserved.size(); }
    // Demonstrate booking and checking a flight seat.
    public static void main(String[] args) { AirlineSeatReservation flight = new AirlineSeatReservation(java.util.Set.of("1A", "1B", "2A")); flight.reserve("1A"); System.out.println(flight.availableSeats()); }
}
