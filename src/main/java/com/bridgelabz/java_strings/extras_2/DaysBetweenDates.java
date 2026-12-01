package com.bridgelabz.java_strings.extras_2;

/**
 * Calculate the number of days between two calendar dates.
 * Return a positive count regardless of the date argument order.
 */
public class DaysBetweenDates {
    // Calculate the number of days between two calendar dates.
    public static long daysBetween(java.time.LocalDate first, java.time.LocalDate second) {
        return Math.abs(java.time.temporal.ChronoUnit.DAYS.between(first, second));
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(daysBetween(java.time.LocalDate.of(2026, 1, 1), java.time.LocalDate.of(2026, 2, 1)));
    }
}
