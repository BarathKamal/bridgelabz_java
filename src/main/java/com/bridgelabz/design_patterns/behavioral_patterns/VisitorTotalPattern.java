package com.bridgelabz.design_patterns.behavioral_patterns;

/**
 * Apply a visitor function to each numeric item and sum the results.
 * Use a supplied function to keep the operation separate from the data.
 */
public class VisitorTotalPattern {
    // Apply a visitor function to each numeric item and sum the results.
    public static double visitAll(java.util.List<Double> values, java.util.function.ToDoubleFunction<Double> visitor) {
        double total = 0; for (double value : values) total += visitor.applyAsDouble(value); return total;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(visitAll(java.util.List.of(2.0, 3.0, 4.0), value -> value * value));
    }
}
