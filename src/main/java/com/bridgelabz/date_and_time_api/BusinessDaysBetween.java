package com.bridgelabz.date_and_time_api;

/**
 * Count weekdays between two dates without including the start date.
 * Skip Saturday and Sunday and include the ending date when it is a weekday.
 */
public class BusinessDaysBetween {
    // Count weekdays between two dates without including the start date.
    public static int count(java.time.LocalDate start, java.time.LocalDate end) {
        if (end.isBefore(start)) throw new IllegalArgumentException("End must not precede start"); int weekdays = 0;
                for (java.time.LocalDate day = start.plusDays(1); !day.isAfter(end); day = day.plusDays(1)) if (day.getDayOfWeek().getValue() <= 5) weekdays++;
                return weekdays;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(count(java.time.LocalDate.of(2026, 11, 27), java.time.LocalDate.of(2026, 12, 2)));
    }
}
