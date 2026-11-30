/**
 * Validate and transform a username through an optional pipeline.
 * Demonstrates a reusable optionals solution.
 */
package com.bridgelabz.optionals;

public class OptionalValidationChain {
    // Validate and transform a username through an optional pipeline.
    static java.util.Optional<String> validUsername(String username) {
        return java.util.Optional.ofNullable(username).map(String::trim).filter(value -> value.length() >= 4).filter(value -> value.matches("[A-Za-z0-9_]+"));
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(validUsername("  learner_1 "));
    }
}
