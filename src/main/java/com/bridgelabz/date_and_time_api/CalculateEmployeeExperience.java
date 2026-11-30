
/*
 * Calculate an employee's work experience from the joining date
 * and display the duration in years, months, and days.
 */
package com.bridgelabz.date_and_time_api;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class CalculateEmployeeExperience {

    static void calculateExperience(LocalDate joiningDate, LocalDate currentDate) {

        // Validate the joining date
        if (joiningDate.isAfter(currentDate)) {
            throw new IllegalArgumentException("Joining date cannot be in the future");
        }

        // Calculate experience in years, months and days
        Period experience = Period.between(joiningDate, currentDate);

        // Calculate total days worked
        long totalDays = ChronoUnit.DAYS.between(joiningDate, currentDate);

        System.out.println("Employee Experience:");
        System.out.println("Years: " + experience.getYears());
        System.out.println("Months: " + experience.getMonths());
        System.out.println("Days: " + experience.getDays());
        System.out.println("Total Days: " + totalDays);
    }

    public static void main(String[] args) {

        // Sample employee joining date
        LocalDate joiningDate = LocalDate.of(2022, 5, 15);

        // Sample current date
        LocalDate currentDate = LocalDate.of(2026, 11, 30);

        calculateExperience(joiningDate, currentDate);
    }
}
