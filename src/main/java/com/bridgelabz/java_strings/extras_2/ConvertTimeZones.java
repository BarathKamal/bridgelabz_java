package com.bridgelabz.java_strings.extras_2;

/**
 * Convert a local date and time from one time zone to another.
 * Return a zoned date-time with daylight-saving rules applied.
 */
public class ConvertTimeZones {
    // Convert a local date and time from one time zone to another.
    public static java.time.ZonedDateTime convert(java.time.LocalDateTime local, String sourceZone, String targetZone) {
        return local.atZone(java.time.ZoneId.of(sourceZone)).withZoneSameInstant(java.time.ZoneId.of(targetZone));
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(convert(java.time.LocalDateTime.of(2026, 12, 1, 9, 0), "Asia/Kolkata", "Europe/London"));
    }
}
