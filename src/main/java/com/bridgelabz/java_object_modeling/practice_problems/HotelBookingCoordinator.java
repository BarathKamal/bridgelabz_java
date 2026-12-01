package com.bridgelabz.java_object_modeling.practice_problems;

/**
 * Coordinate room bookings over a date interval in a small hotel.
 * Allow a room to be booked only when it has no overlapping stay.
 */
public class HotelBookingCoordinator {
    private final java.util.Map<String, java.util.List<java.time.LocalDate[]>> bookings = new java.util.HashMap<>();
    // Book a room for a nonempty interval when no reservation overlaps.
    public boolean book(String room, java.time.LocalDate checkIn, java.time.LocalDate checkOut) { if (!checkIn.isBefore(checkOut)) throw new IllegalArgumentException("Invalid date range"); java.util.List<java.time.LocalDate[]> stays = bookings.computeIfAbsent(room, ignored -> new java.util.ArrayList<>());
        for (java.time.LocalDate[] stay : stays) if (checkIn.isBefore(stay[1]) && stay[0].isBefore(checkOut)) return false; stays.add(new java.time.LocalDate[] {checkIn, checkOut}); return true; }
    // Return the number of reservations currently stored for a room.
    public int reservationCount(String room) { return bookings.getOrDefault(room, java.util.List.of()).size(); }
    // Demonstrate coordinating a room booking.
    public static void main(String[] args) { HotelBookingCoordinator hotel = new HotelBookingCoordinator(); System.out.println(hotel.book("101", java.time.LocalDate.of(2026, 12, 1), java.time.LocalDate.of(2026, 12, 3))); }
}
