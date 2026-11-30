/**
 * Apply a percentage discount and reject invalid inputs.
 * Demonstrates a reusable tdd solution.
 */
package com.bridgelabz.tdd;

public class DiscountPolicy {
    // Apply a percentage discount and reject invalid inputs.
    static double discountedPrice(double price, double percent) {
        if (price < 0 || percent < 0 || percent > 100) throw new IllegalArgumentException("Invalid price or discount");
                return price * (1 - percent / 100.0);
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(discountedPrice(80, 25));
    }
}
