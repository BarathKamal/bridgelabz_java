/**
 * Create a normalized optional from a possibly null email address.
 * Demonstrates a reusable optionals solution.
 */
package com.bridgelabz.optionals;

public class OptionalNullableEmail {
    // Create a normalized optional from a possibly null email address.
    static java.util.Optional<String> normalizeEmail(String email) {
        return java.util.Optional.ofNullable(email).map(String::trim).filter(text -> !text.isEmpty()).map(text -> text.toLowerCase(java.util.Locale.ROOT));
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(normalizeEmail("  USER@example.com "));
    }
}
