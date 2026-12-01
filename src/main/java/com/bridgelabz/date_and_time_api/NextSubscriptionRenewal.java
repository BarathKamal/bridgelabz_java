package com.bridgelabz.date_and_time_api;

/**
 * Find the next monthly renewal date on or after a reference date.
 * Use the original day of month, capped to the final day of shorter months.
 */
public class NextSubscriptionRenewal {
    // Find the next monthly renewal date on or after a reference date.
    public static java.time.LocalDate nextRenewal(java.time.LocalDate firstRenewal, java.time.LocalDate today) {
        if (firstRenewal.isAfter(today)) return firstRenewal; java.time.YearMonth month = java.time.YearMonth.from(today); int day = Math.min(firstRenewal.getDayOfMonth(), month.lengthOfMonth()); java.time.LocalDate candidate = month.atDay(day);
                if (candidate.isBefore(today)) { month = month.plusMonths(1); candidate = month.atDay(Math.min(firstRenewal.getDayOfMonth(), month.lengthOfMonth())); }
                return candidate;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(nextRenewal(java.time.LocalDate.of(2026, 1, 31), java.time.LocalDate.of(2026, 2, 10)));
    }
}
