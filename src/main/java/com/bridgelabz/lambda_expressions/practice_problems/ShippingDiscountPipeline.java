package com.bridgelabz.lambda_expressions.practice_problems;

/**
 * Apply several discount rules to a shipping price in order.
 * Reject negative starting prices and return the final price.
 */
public class ShippingDiscountPipeline {
    // Apply several discount rules to a shipping price in order.
    public static double apply(double price, java.util.List<java.util.function.DoubleUnaryOperator> rules) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
                for (java.util.function.DoubleUnaryOperator rule : rules) price = rule.applyAsDouble(price);
                return price;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(apply(100, java.util.List.of(amount -> amount * 0.9, amount -> amount - 5)));
    }
}
