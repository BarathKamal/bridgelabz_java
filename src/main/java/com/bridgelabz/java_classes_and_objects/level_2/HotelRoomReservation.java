package com.bridgelabz.java_classes_and_objects.level_2;

/**
 * Represent a reservation with a room rate and number of nights.
 * Calculate the full stay cost including a fixed service fee.
 */
public class HotelRoomReservation {
    private final String roomNumber; private final double nightlyRate; private final int nights;

    // Initialize this object's validated fields.
    public HotelRoomReservation(String roomNumber, double nightlyRate, int nights) { if (nightlyRate < 0 || nights <= 0) throw new IllegalArgumentException("Invalid reservation"); this.roomNumber = roomNumber; this.nightlyRate = nightlyRate; this.nights = nights; }

    // Calculate the reservation cost and service fee.
    public double totalCost(double serviceFee) { if (serviceFee < 0) throw new IllegalArgumentException("Fee cannot be negative"); return nightlyRate * nights + serviceFee; }
    // Return the reserved room number.
    public String roomNumber() { return roomNumber; }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { HotelRoomReservation booking = new HotelRoomReservation("302", 120, 3); System.out.println(booking.totalCost(15)); }
}
