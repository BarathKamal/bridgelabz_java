package com.bridgelabz.date_and_time_api;

/**
 * Calculate an employee’s completed years, months, and days of service.
 * Use a reference date so the result can be reproduced.
 */
public class EmployeeServiceDuration {
    // Calculate an employee’s completed years, months, and days of service.
    public static java.time.Period serviceDuration(java.time.LocalDate joiningDate, java.time.LocalDate asOf) {
        if (joiningDate.isAfter(asOf)) throw new IllegalArgumentException("Joining date is in the future"); return java.time.Period.between(joiningDate, asOf);
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(serviceDuration(java.time.LocalDate.of(2020, 3, 15), java.time.LocalDate.of(2026, 12, 1)));
    }
}
