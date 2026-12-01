package com.bridgelabz.java_strings.extras_2;

/**
 * Check whether a date falls on Saturday or Sunday.
 * Use the date’s day-of-week value.
 */
public class WeekendDateChecker {
    // Check whether a date falls on Saturday or Sunday.
    public static boolean isWeekend(java.time.LocalDate date) {
        java.time.DayOfWeek day = date.getDayOfWeek(); return day == java.time.DayOfWeek.SATURDAY || day == java.time.DayOfWeek.SUNDAY;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(isWeekend(java.time.LocalDate.of(2026, 11, 29)));
    }
}
