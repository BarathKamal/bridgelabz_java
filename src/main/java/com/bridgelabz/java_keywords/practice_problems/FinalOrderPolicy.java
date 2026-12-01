package com.bridgelabz.java_keywords.practice_problems;

/**
 * Calculate an order total using an immutable tax rate policy.
 * Keep the configured rate fixed after construction.
 */
public class FinalOrderPolicy {
    private final double taxRate;
    // Create a policy with a validated fixed tax rate.
    public FinalOrderPolicy(double taxRate) { if (taxRate < 0) throw new IllegalArgumentException("Tax rate cannot be negative"); this.taxRate = taxRate; }
    // Return the total including the configured tax.
    public double totalWithTax(double subtotal) { if (subtotal < 0) throw new IllegalArgumentException("Subtotal cannot be negative"); return subtotal * (1 + taxRate / 100.0); }
    // Demonstrate calculating an order total with a fixed policy.
    public static void main(String[] args) { System.out.println(new FinalOrderPolicy(8).totalWithTax(120)); }
}
