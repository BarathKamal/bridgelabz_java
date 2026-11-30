/**
 * Build a readable summary by combining an order ID and total.
 * Demonstrates a reusable functional interface solution.
 */
package com.bridgelabz.functional_interface;

public class OrderSummary {
    // Build a readable summary by combining an order ID and total.
    static String summarize(String orderId, double total, java.util.function.BiFunction<String, Double, String> formatter) {
        if (total < 0) throw new IllegalArgumentException("Total cannot be negative");
                return formatter.apply(orderId, total);
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(summarize("A12", 25.5, (id, total) -> id + ": $" + total));
    }
}
