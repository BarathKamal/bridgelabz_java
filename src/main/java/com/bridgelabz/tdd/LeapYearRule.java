/**
 * Determine whether a year follows the Gregorian leap year rule.
 * Demonstrates a reusable tdd solution.
 */
package com.bridgelabz.tdd;

public class LeapYearRule {
    // Determine whether a year follows the Gregorian leap year rule.
    static boolean isLeapYear(int year) {
        if (year < 1) throw new IllegalArgumentException("Year must be positive");
                return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(isLeapYear(2024));
    }
}
