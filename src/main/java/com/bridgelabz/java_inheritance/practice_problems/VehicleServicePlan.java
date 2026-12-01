package com.bridgelabz.java_inheritance.practice_problems;

/**
 * Model a vehicle service plan and an electric vehicle specialization.
 * Compute service cost using values supplied by the subtype.
 */
public class VehicleServicePlan {
    // Hold common vehicle mileage information.
    static class Vehicle {
        protected final String registration;
        protected final int mileage;
        // Create a vehicle with its registration and mileage.
        Vehicle(String registration, int mileage) { this.registration = registration; this.mileage = mileage; }
        // Return the next service threshold in kilometers.
        int nextServiceAt() { return ((mileage / 10000) + 1) * 10000; }
    }
    // Add battery inspection to the standard service plan.
    static class ElectricVehicle extends Vehicle {
        private final int batteryCapacity;
        // Create an electric vehicle with battery capacity details.
        ElectricVehicle(String registration, int mileage, int batteryCapacity) { super(registration, mileage); this.batteryCapacity = batteryCapacity; }
        // Estimate service cost from mileage and battery size.
        double serviceEstimate() { return 40 + mileage / 1000.0 + batteryCapacity * 0.5; }
    }
    // Demonstrate base-class behavior and the electric specialization.
    public static void main(String[] args) { ElectricVehicle vehicle = new ElectricVehicle("EV-12", 24500, 72); System.out.println(vehicle.nextServiceAt() + ": " + vehicle.serviceEstimate()); }
}
