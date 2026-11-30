/**
 * Calculate shipping based on order total and express delivery choice.
 * Demonstrates a reusable tdd solution.
 */
package com.bridgelabz.tdd;

public class ShippingFee {
    // Calculate shipping based on order total and express delivery choice.
    static double shippingCost(double total, boolean express) {
        if (total < 0) throw new IllegalArgumentException("Total cannot be negative");
                if (total >= 50) return express ? 5.0 : 0.0;
                return express ? 12.0 : 6.0;
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(shippingCost(35, false));
    }
}
