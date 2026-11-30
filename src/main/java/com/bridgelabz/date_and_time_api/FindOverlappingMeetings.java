
/*
 * Identify overlapping meeting schedules between two employees
 * and calculate the common meeting duration.
 */
package com.bridgelabz.date_and_time_api;

import java.time.LocalDateTime;
import java.time.Duration;

public class FindOverlappingMeetings {

    static void checkOverlap(LocalDateTime start1, LocalDateTime end1,
                             LocalDateTime start2, LocalDateTime end2) {

        // Validate meeting intervals
        if (!start1.isBefore(end1) || !start2.isBefore(end2)) {
            throw new IllegalArgumentException("Invalid meeting duration");
        }

        // Find the later starting time
        LocalDateTime overlapStart = start1.isAfter(start2) ? start1 : start2;

        // Find the earlier ending time
        LocalDateTime overlapEnd = end1.isBefore(end2) ? end1 : end2;

        // Check whether the meetings overlap
        if (overlapStart.isBefore(overlapEnd)) {

            // Calculate overlapping duration
            Duration duration = Duration.between(overlapStart, overlapEnd);

            System.out.println("Meetings Overlap");
            System.out.println("Overlap Duration: " + duration.toMinutes() + " minutes");

        } else {
            System.out.println("Meetings do not overlap");
        }
    }

    public static void main(String[] args) {

        // Employee 1 meeting schedule
        LocalDateTime start1 = LocalDateTime.of(2026, 12, 1, 10, 0);
        LocalDateTime end1 = LocalDateTime.of(2026, 12, 1, 11, 30);

        // Employee 2 meeting schedule
        LocalDateTime start2 = LocalDateTime.of(2026, 12, 1, 11, 0);
        LocalDateTime end2 = LocalDateTime.of(2026, 12, 1, 12, 0);

        checkOverlap(start1, end1, start2, end2);
    }
}
