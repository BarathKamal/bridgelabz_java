package com.bridgelabz.java_control_flows.level_3;

/**
 * Check whether a number equals the sum of its digits raised to digit count.
 * Treat zero as a one-digit Armstrong number.
 */
public class ArmstrongNumber {
    // Check whether a number equals the sum of its digits raised to digit count.
    public static boolean isArmstrong(int number) {
        if (number < 0) return false; String digits = Integer.toString(number); int sum = 0;
                for (char digit : digits.toCharArray()) sum += (int) Math.pow(digit - '0', digits.length());
                return sum == number;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(isArmstrong(153));
    }
}
