package com.bridgelabz.java_strings.extras_2;

/**
 * Add a number of weekdays to a date while skipping weekends.
 * A zero count returns the original date.
 */
public class AddBusinessDays {
    // Add a number of weekdays to a date while skipping weekends.
    public static java.time.LocalDate addBusinessDays(java.time.LocalDate date, int days) {
        if (days < 0) throw new IllegalArgumentException("Days cannot be negative"); java.time.LocalDate result = date; int added = 0;
                while (added < days) { result = result.plusDays(1); if (result.getDayOfWeek().getValue() <= 5) added++; }
                return result;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(addBusinessDays(java.time.LocalDate.of(2026, 11, 27), 3));
    }
}
