/**
 * Return a value or throw a descriptive exception when it is absent.
 * Demonstrates a reusable optionals solution.
 */
package com.bridgelabz.optionals;

public class OptionalFallbackError {
    // Return a value or throw a descriptive exception when it is absent.
    static String requireValue(java.util.Optional<String> value) {
        return value.orElseThrow(() -> new IllegalArgumentException("Required value is missing"));
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(requireValue(java.util.Optional.of("ready")));
    }
}
