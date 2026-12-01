package com.bridgelabz.java_constructors.level_1;

/**
 * Create a person profile using required, optional, or default details.
 * Use constructor chaining to apply sensible defaults.
 */
public class PersonProfile {
    private final String name; private final int age; private final String city;

    // Create a profile with all available details.
    public PersonProfile(String name, int age, String city) { if (name == null || name.isBlank() || age < 0) throw new IllegalArgumentException("Invalid profile"); this.name = name; this.age = age; this.city = city == null ? "Unknown" : city; }
    // Create a profile with an unknown city.
    public PersonProfile(String name, int age) { this(name, age, "Unknown"); }

    // Format the profile name, age, and city for display.
    public String summary() { return name + " (" + age + ") from " + city; }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { System.out.println(new PersonProfile("Mira", 24, null).summary()); }
}
