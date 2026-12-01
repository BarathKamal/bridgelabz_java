package com.bridgelabz.java_constructors.level_1;

/**
 * Create an appliance with a required model and optional warranty period.
 * Use a default warranty when none is provided.
 */
public class ApplianceConfiguration {
    private final String model; private final int warrantyYears;

    // Initialize this object's validated fields.
    public ApplianceConfiguration(String model, int warrantyYears) { if (model == null || model.isBlank() || warrantyYears < 0) throw new IllegalArgumentException("Invalid appliance"); this.model = model; this.warrantyYears = warrantyYears; }

    // Check whether the appliance remains under warranty.
    public boolean warrantyActive(int yearsOwned) { return yearsOwned >= 0 && yearsOwned < warrantyYears; }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { System.out.println(new ApplianceConfiguration("AC-X", 2).warrantyActive(1)); }
}
