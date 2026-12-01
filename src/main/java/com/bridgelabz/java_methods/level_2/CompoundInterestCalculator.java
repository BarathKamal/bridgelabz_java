package com.bridgelabz.java_methods.level_2;

/**
 * Calculate balance after yearly compound interest is applied.
 * Accept a fractional number of years as a double.
 */
public class CompoundInterestCalculator {
    // Calculate balance after yearly compound interest is applied.
    public static double balance(double principal, double annualRate, double years) {
        if (principal < 0 || annualRate < 0 || years < 0) throw new IllegalArgumentException("Inputs must be nonnegative");
                return principal * Math.pow(1 + annualRate / 100.0, years);
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(balance(5000, 6, 4));
    }
}
