package com.bridgelabz.java_methods.level_1;

/**
 * Calculate simple interest from principal, annual rate, and years.
 * Reject negative input values.
 */
public class SimpleInterestCalculator {
    // Calculate simple interest from principal, annual rate, and years.
    public static double interest(double principal, double annualRate, double years) {
        if (principal < 0 || annualRate < 0 || years < 0) throw new IllegalArgumentException("Inputs must be nonnegative");
                return principal * annualRate * years / 100.0;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(interest(10000, 7.5, 3));
    }
}
