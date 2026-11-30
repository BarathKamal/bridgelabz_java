
/*
 * Calculate subscription expiry and remaining validity
 * while handling month-end dates correctly.
 */
package com.bridgelabz.date_and_time_api;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class SubscriptionExpiry {

    static void calculateExpiry(LocalDate startDate, int months, LocalDate currentDate) {

        // Validate subscription duration
        if (months <= 0) {
            throw new IllegalArgumentException("Subscription duration must be positive");
        }

        // Calculate expiry date without rolling into the following month
        LocalDate expiryDate = startDate.plusMonths(months);

        // Check whether subscription has expired
        boolean expired = currentDate.isAfter(expiryDate);

        // Calculate remaining validity days
        long remainingDays = ChronoUnit.DAYS.between(currentDate, expiryDate);

        System.out.println("Subscription Start Date: " + startDate);
        System.out.println("Subscription Expiry Date: " + expiryDate);

        if (expired) {
            System.out.println("Subscription Status: Expired");
            System.out.println("Expired Days: " + Math.abs(remainingDays));
        } else if (remainingDays == 0) {
            System.out.println("Subscription Status: Expires Today");
        } else {
            System.out.println("Subscription Status: Active");
            System.out.println("Remaining Days: " + remainingDays);
        }
    }

    public static void main(String[] args) {

        // Sample subscription details
        LocalDate startDate = LocalDate.of(2026, 1, 31);
        int subscriptionMonths = 3;

        // Sample current date
        LocalDate currentDate = LocalDate.of(2026, 3, 15);

        calculateExpiry(startDate, subscriptionMonths, currentDate);
    }
}
