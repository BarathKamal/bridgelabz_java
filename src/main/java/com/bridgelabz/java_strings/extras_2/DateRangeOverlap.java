package com.bridgelabz.java_strings.extras_2;

/**
 * Check whether two inclusive date ranges share at least one day.
 * Reject ranges whose start date follows their end date.
 */
public class DateRangeOverlap {
    // Check whether two inclusive date ranges share at least one day.
    public static boolean overlaps(java.time.LocalDate startA, java.time.LocalDate endA, java.time.LocalDate startB, java.time.LocalDate endB) {
        if (startA.isAfter(endA) || startB.isAfter(endB)) throw new IllegalArgumentException("Range start must not follow its end");
                return !endA.isBefore(startB) && !endB.isBefore(startA);
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(overlaps(java.time.LocalDate.of(2026, 6, 1), java.time.LocalDate.of(2026, 6, 5), java.time.LocalDate.of(2026, 6, 5), java.time.LocalDate.of(2026, 6, 8)));
    }
}
