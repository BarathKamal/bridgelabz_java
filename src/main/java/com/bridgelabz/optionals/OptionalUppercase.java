/**
 * Convert an optional string to uppercase while preserving absence.
 * Demonstrates a reusable optionals solution.
 */
package com.bridgelabz.optionals;

public class OptionalUppercase {
    // Convert an optional string to uppercase while preserving absence.
    static java.util.Optional<String> uppercase(java.util.Optional<String> value) {
        return value.map(text -> text.toUpperCase(java.util.Locale.ROOT));
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(uppercase(java.util.Optional.of("java")));
    }
}
