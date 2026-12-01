package com.bridgelabz.java_constructors.level_1;

/**
 * Create a subscription with monthly or custom-duration billing.
 * Reject zero or negative subscription durations.
 */
public class ServiceSubscription {
    private final String customer; private final double monthlyFee; private final int months;

    // Initialize this object's validated fields.
    public ServiceSubscription(String customer, double monthlyFee, int months) { if (monthlyFee < 0 || months <= 0) throw new IllegalArgumentException("Invalid subscription"); this.customer = customer; this.monthlyFee = monthlyFee; this.months = months; }

    // Calculate the subscription fee for all billing months.
    public double totalFee() { return monthlyFee * months; }
    // Check whether this subscription is billed monthly.
    public boolean renewsAutomatically() { return months == 1; }

    // Demonstrate constructing and using this object.
    public static void main(String[] args) { System.out.println(new ServiceSubscription("Dev", 15, 6).totalFee()); }
}
