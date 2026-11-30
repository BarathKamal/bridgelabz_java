
/*
 * Calculate the next occurrence of a recurring annual event
 * based on its month, day and a reference date.
 */
package com.bridgelabz.date_and_time_api;

import java.time.LocalDate;
import java.time.MonthDay;

public class NextRecurringEvent {

    static LocalDate getNextOccurrence(MonthDay event, LocalDate referenceDate) {

        // Construct the event date for the reference year
        LocalDate eventDate = event.atYear(referenceDate.getYear());

        // Move the event to the following year if it has already passed
        if (!eventDate.isAfter(referenceDate)) {
            eventDate = event.atYear(referenceDate.getYear() + 1);
        }

        return eventDate;
    }

    public static void main(String[] args) {

        // Recurring event - December 15
        MonthDay birthday = MonthDay.of(12, 15);

        // Reference date
        LocalDate referenceDate = LocalDate.of(2026, 12, 20);

        LocalDate nextEvent = getNextOccurrence(birthday, referenceDate);

        System.out.println("Reference Date: " + referenceDate);
        System.out.println("Next Event Date: " + nextEvent);
    }
}
