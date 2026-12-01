package com.bridgelabz.java_programming_element.level_2;

/**
 * Estimate the fixed monthly payment for a loan.
 * Handle a zero-interest loan without dividing by zero.
 */
public class LoanMonthlyPayment {
    // Estimate the fixed monthly payment for a loan.
    public static double monthlyPayment(double principal, double annualRate, int months) {
        if (principal < 0 || annualRate < 0 || months <= 0) throw new IllegalArgumentException("Invalid loan values"); double rate = annualRate / 1200.0;
                if (rate == 0) return principal / months;
                return principal * rate / (1 - Math.pow(1 + rate, -months));
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(monthlyPayment(250000, 6.5, 240));
    }
}
