package com.bridgelabz.java_strings.extras_2;

/**
 * Find the next occurrence of a month and day after a reference date.
 * Handle a February 29 birthday by using the next valid calendar date.
 */
public class NextBirthdayDate {
    // Find the next occurrence of a month and day after a reference date.
    public static java.time.LocalDate nextBirthday(java.time.LocalDate today, java.time.MonthDay birthday) {
        java.time.LocalDate next = birthday.atYear(today.getYear()); if (!next.isAfter(today)) next = birthday.atYear(today.getYear() + 1);
                return next;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(nextBirthday(java.time.LocalDate.of(2026, 12, 1), java.time.MonthDay.of(2, 29)));
    }
}
