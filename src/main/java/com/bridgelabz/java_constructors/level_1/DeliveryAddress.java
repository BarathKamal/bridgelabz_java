package com.bridgelabz.java_constructors.level_1;

/**
 * Construct a validated postal address from required address fields.
 * Normalize whitespace in each stored field.
 */
public class DeliveryAddress {
    private final String street; private final String city; private final String postalCode;

    // Initialize this object's validated fields.
    public DeliveryAddress(String street, String city, String postalCode) { if (street == null || city == null || postalCode == null || street.isBlank() || city.isBlank() || postalCode.isBlank()) throw new IllegalArgumentException("Address fields are required"); this.street = street.trim(); this.city = city.trim(); this.postalCode = postalCode.trim(); }

    // Format the street, city, and postal code as one address.
    public String formatted() { return street + ", " + city + " " + postalCode; }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { System.out.println(new DeliveryAddress("12 Main St", "Pune", "411001").formatted()); }
}
