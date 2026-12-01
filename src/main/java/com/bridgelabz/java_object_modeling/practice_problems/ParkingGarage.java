package com.bridgelabz.java_object_modeling.practice_problems;

/**
 * Track vehicle parking in a garage with a fixed number of spaces.
 * Prevent duplicate parking and reject entries when the garage is full.
 */
public class ParkingGarage {
    private final int capacity;
    private final java.util.Set<String> vehicles = new java.util.HashSet<>();
    // Create a garage with a positive number of spaces.
    public ParkingGarage(int capacity) { if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive"); this.capacity = capacity; }
    // Park a vehicle when the garage has room and it is not already inside.
    public boolean park(String licensePlate) { if (vehicles.contains(licensePlate) || vehicles.size() == capacity) return false; return vehicles.add(licensePlate); }
    // Remove a parked vehicle and report whether it was present.
    public boolean leave(String licensePlate) { return vehicles.remove(licensePlate); }
    // Return the count of currently free spaces.
    public int freeSpaces() { return capacity - vehicles.size(); }
    // Demonstrate parking and retrieving a vehicle.
    public static void main(String[] args) { ParkingGarage garage = new ParkingGarage(2); garage.park("AB-123"); System.out.println(garage.freeSpaces()); }
}
