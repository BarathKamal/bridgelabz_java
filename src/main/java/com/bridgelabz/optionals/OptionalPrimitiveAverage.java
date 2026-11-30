/**
 * Calculate the average of a list when it contains values.
 * Demonstrates a reusable optionals solution.
 */
package com.bridgelabz.optionals;

public class OptionalPrimitiveAverage {
    // Calculate the average of a list when it contains values.
    static java.util.OptionalDouble average(java.util.List<Integer> values) {
        return values.stream().mapToInt(Integer::intValue).average();
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(average(java.util.List.of(2, 4, 8)));
    }
}
