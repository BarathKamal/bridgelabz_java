package com.bridgelabz.java_keywords.practice_problems;

/**
 * Create a profile through overloaded constructors that share validation.
 * Use this to supply defaults without repeating initialization logic.
 */
public class ConstructorChainingProfile {
    private final String name;
    private final String city;
    private final boolean active;
    // Initialize all profile fields in the full constructor.
    public ConstructorChainingProfile(String name, String city, boolean active) { if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is required"); this.name = name; this.city = city == null ? "Unknown" : city; this.active = active; }
    // Create an active profile with an unknown city.
    public ConstructorChainingProfile(String name) { this(name, "Unknown", true); }
    // Return a display label for the profile.
    public String label() { return name + " - " + city + (active ? " (active)" : " (inactive)"); }
    // Demonstrate constructor chaining for profile defaults.
    public static void main(String[] args) { System.out.println(new ConstructorChainingProfile("Ana").label()); }
}
