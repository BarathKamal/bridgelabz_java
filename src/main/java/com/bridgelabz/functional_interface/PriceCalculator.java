/**
 * Calculate a final price using a supplied discount rule.
 * Demonstrates a reusable functional interface solution.
 */
package com.bridgelabz.functional_interface;

public class PriceCalculator {
    // Calculate a final price using a supplied discount rule.
    static double finalPrice(double price, java.util.function.DoubleUnaryOperator discountRule) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
                return discountRule.applyAsDouble(price);
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(finalPrice(100.0, price -> price * 0.9));
    }
}
