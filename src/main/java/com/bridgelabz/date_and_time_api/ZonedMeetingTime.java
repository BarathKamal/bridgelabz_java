package com.bridgelabz.date_and_time_api;

/**
 * Convert a meeting time between two named time zones.
 * Preserve the same instant while applying destination daylight-saving rules.
 */
public class ZonedMeetingTime {
    // Convert a meeting time between two named time zones.
    public static java.time.ZonedDateTime convert(java.time.ZonedDateTime meeting, String destinationZone) {
        return meeting.withZoneSameInstant(java.time.ZoneId.of(destinationZone));
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(convert(java.time.ZonedDateTime.of(2026, 12, 1, 9, 0, 0, 0, java.time.ZoneId.of("Asia/Kolkata")), "Europe/London"));
    }
}
