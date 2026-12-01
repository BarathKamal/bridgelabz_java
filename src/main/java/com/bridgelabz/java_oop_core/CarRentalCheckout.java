package com.bridgelabz.java_oop_core;

/**
 * Calculate a rental checkout total from vehicle class and rental days.
 * Add optional insurance and reject invalid reservation details.
 */
public class CarRentalCheckout {
    private final java.util.Map<String, Double> dailyRates = java.util.Map.of("compact", 45.0, "suv", 75.0, "luxury", 120.0);
    // Calculate rental, insurance, and fee totals for a reservation.
    public double checkout(String vehicleClass, int days, boolean insurance) { if (days <= 0) throw new IllegalArgumentException("Days must be positive"); Double rate = dailyRates.get(vehicleClass.toLowerCase(java.util.Locale.ROOT)); if (rate == null) throw new IllegalArgumentException("Unknown vehicle class"); double rental = rate * days; return rental + (insurance ? 15 * days : 0) + rental * 0.08; }
    // Demonstrate checking out a rental vehicle.
    public static void main(String[] args) { System.out.println(new CarRentalCheckout().checkout("suv", 3, true)); }
}
