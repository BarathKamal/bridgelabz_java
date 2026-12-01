package com.bridgelabz.date_and_time_api;

/**
 * Move a date forward to Monday when it falls on a weekend.
 * Leave dates from Monday through Friday unchanged.
 */
public class NextWorkingDate {
    // Move a date forward to Monday when it falls on a weekend.
    public static java.time.LocalDate nextWorkingDate(java.time.LocalDate date) {
        return switch (date.getDayOfWeek()) { case SATURDAY -> date.plusDays(2); case SUNDAY -> date.plusDays(1); default -> date; };
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(nextWorkingDate(java.time.LocalDate.of(2026, 11, 29)));
    }
}
