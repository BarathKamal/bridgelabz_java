/**
 * Compute an expensive fallback only when an optional value is missing.
 * Demonstrates a reusable optionals solution.
 */
package com.bridgelabz.optionals;

public class OptionalOrElseGet {
    // Compute an expensive fallback only when an optional value is missing.
    static String resolve(java.util.Optional<String> value, java.util.function.Supplier<String> fallback) {
        return value.orElseGet(fallback);
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(resolve(java.util.Optional.empty(), () -> "generated"));
    }
}
