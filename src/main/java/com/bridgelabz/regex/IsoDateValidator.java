package com.bridgelabz.regex;

/**
 * Validate a date written in year-month-day form.
 * Reject impossible calendar dates as well as malformed text.
 */
public class IsoDateValidator {
    // Validate a date written in year-month-day form.
    public static boolean isValid(String value) {
        if (value == null || !value.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) return false;
                try { java.time.LocalDate.parse(value); return true; } catch (java.time.DateTimeException exception) { return false; }
    }

    // Demonstrate the regular-expression problem with a sample value.
    public static void main(String[] args) {
        System.out.println(isValid("2024-02-29"));
    }
}
