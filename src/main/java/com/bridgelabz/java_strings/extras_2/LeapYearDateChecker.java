package com.bridgelabz.java_strings.extras_2;

/**
 * Check whether the year of a date contains February 29.
 * Use the calendar rules implemented by the Java date API.
 */
public class LeapYearDateChecker {
    // Check whether the year of a date contains February 29.
    public static boolean hasLeapYear(java.time.LocalDate date) {
        return date.isLeapYear();
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(hasLeapYear(java.time.LocalDate.of(2024, 3, 1)));
    }
}
