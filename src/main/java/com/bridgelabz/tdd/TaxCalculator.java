/**
 * Calculate tax using progressive income brackets.
 * Demonstrates a reusable tdd solution.
 */
package com.bridgelabz.tdd;

public class TaxCalculator {
    // Calculate tax using progressive income brackets.
    static double taxFor(double income) {
        if (income < 0) throw new IllegalArgumentException("Income cannot be negative");
                double first = Math.min(income, 10000) * 0.10;
                double second = Math.max(0, Math.min(income - 10000, 30000)) * 0.20;
                double third = Math.max(0, income - 40000) * 0.30;
                return first + second + third;
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(taxFor(50000));
    }
}
