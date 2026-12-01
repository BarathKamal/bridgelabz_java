package com.bridgelabz.java_strings.extras_2;

/**
 * Find the next date matching a requested day of the week.
 * If the date already matches, return the following week’s occurrence.
 */
public class NextWeekday {
    // Find the next date matching a requested day of the week.
    public static java.time.LocalDate next(java.time.LocalDate date, java.time.DayOfWeek day) {
        java.time.LocalDate result = date.with(java.time.temporal.TemporalAdjusters.next(day)); return result;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(next(java.time.LocalDate.of(2026, 11, 30), java.time.DayOfWeek.MONDAY));
    }
}
