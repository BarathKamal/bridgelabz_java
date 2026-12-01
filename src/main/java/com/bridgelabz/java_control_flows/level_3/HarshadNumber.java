package com.bridgelabz.java_control_flows.level_3;

/**
 * Check whether a positive integer is divisible by the sum of its digits.
 * Return false for zero and negative values.
 */
public class HarshadNumber {
    // Check whether a positive integer is divisible by the sum of its digits.
    public static boolean isHarshad(int number) {
        if (number <= 0) return false; int remaining = number, sum = 0;
                while (remaining > 0) { sum += remaining % 10; remaining /= 10; }
                return number % sum == 0;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(isHarshad(18));
    }
}
