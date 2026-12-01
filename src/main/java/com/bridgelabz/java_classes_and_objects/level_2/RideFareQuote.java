package com.bridgelabz.java_classes_and_objects.level_2;

/**
 * Estimate a ride fare from distance, base fee, and per-kilometer rate.
 * Apply a surcharge percentage after calculating the base fare.
 */
public class RideFareQuote {
    private final double distanceKm; private final double baseFare; private final double ratePerKm;

    // Initialize this object's validated fields.
    public RideFareQuote(double distanceKm, double baseFare, double ratePerKm) { if (distanceKm < 0 || baseFare < 0 || ratePerKm < 0) throw new IllegalArgumentException("Fare inputs must be nonnegative"); this.distanceKm = distanceKm; this.baseFare = baseFare; this.ratePerKm = ratePerKm; }

    // Calculate the fare from distance and surcharge.
    public double total(double surchargePercent) { if (surchargePercent < 0) throw new IllegalArgumentException("Surcharge cannot be negative"); return (baseFare + distanceKm * ratePerKm) * (1 + surchargePercent / 100.0); }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { RideFareQuote quote = new RideFareQuote(12, 30, 14); System.out.println(quote.total(10)); }
}
