/**
 * Keep an age only when it represents an adult.
 * Demonstrates a reusable optionals solution.
 */
package com.bridgelabz.optionals;

public class AdultAgeFilter {
    // Keep an age only when it represents an adult.
    static java.util.Optional<Integer> adultAge(java.util.Optional<Integer> age) {
        return age.filter(value -> value >= 18);
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(adultAge(java.util.Optional.of(20)));
    }
}
