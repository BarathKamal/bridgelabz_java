package com.bridgelabz.java_constructors.level_2;

/**
 * Create a car specification with optional transmission details.
 * Default the transmission to automatic when omitted.
 */
public class CarSpecification {
    private final String model; private final int year; private final String transmission;

    // Create a car description with a transmission choice.
    public CarSpecification(String model, int year, String transmission) { if (model == null || model.isBlank() || year < 1886) throw new IllegalArgumentException("Invalid car specification"); this.model = model; this.year = year; this.transmission = transmission == null ? "Automatic" : transmission; }
    // Create a car with automatic transmission by default.
    public CarSpecification(String model, int year) { this(model, year, null); }

    // Format the car model, year, and transmission details.
    public String description() { return year + " " + model + " (" + transmission + ")"; }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { System.out.println(new CarSpecification("City", 2025, null).description()); }
}
