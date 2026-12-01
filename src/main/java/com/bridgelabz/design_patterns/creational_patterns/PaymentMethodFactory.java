package com.bridgelabz.design_patterns.creational_patterns;

/**
 * Create a payment action based on a requested payment method.
 * Reject unsupported method names.
 */
public class PaymentMethodFactory {
    // Create a payment action based on a requested payment method.
    public static java.util.function.DoubleConsumer create(String method, java.util.List<String> receipts) {
        return switch (method.toLowerCase(java.util.Locale.ROOT)) { case "cash" -> amount -> receipts.add("cash:" + amount); case "card" -> amount -> receipts.add("card:" + amount); default -> throw new IllegalArgumentException("Unsupported payment method"); };
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        java.util.List<String> receipts = new java.util.ArrayList<>();
        create("card", receipts).accept(25.0);
        System.out.println(receipts);
    }
}
