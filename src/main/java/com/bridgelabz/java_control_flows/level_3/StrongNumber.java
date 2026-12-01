package com.bridgelabz.java_control_flows.level_3;

/**
 * Check whether a number equals the sum of factorials of its digits.
 * Reject negative input.
 */
public class StrongNumber {
    // Check whether a number equals the sum of factorials of its digits.
    public static boolean isStrong(int number) {
        if (number < 0) return false; int remaining = number, sum = 0;
                do { int digit = remaining % 10, factorial = 1; for (int i = 2; i <= digit; i++) factorial *= i; sum += factorial; remaining /= 10; } while (remaining > 0);
                return sum == number;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(isStrong(145));
    }
}
