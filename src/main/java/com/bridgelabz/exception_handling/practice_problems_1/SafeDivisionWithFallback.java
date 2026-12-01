package com.bridgelabz.exception_handling.practice_problems_1;

/**
 * Divide two numbers and return a fallback when the divisor is zero.
 * Use an explicit exception to represent the invalid operation.
 */
public class SafeDivisionWithFallback {
    // Divide two numbers and return a fallback when the divisor is zero.
    static double divideOrDefault(double dividend, double divisor, double fallback) {
        try { if (divisor == 0) throw new ArithmeticException("Cannot divide by zero"); return dividend / divisor; } catch (ArithmeticException exception) { return fallback; }
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(divideOrDefault(12, 0, -1)); }
}
