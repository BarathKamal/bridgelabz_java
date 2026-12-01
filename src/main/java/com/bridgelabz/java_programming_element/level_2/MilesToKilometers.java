package com.bridgelabz.java_programming_element.level_2;

/**
 * Convert miles to kilometers using the standard conversion factor.
 * Reject negative distances.
 */
public class MilesToKilometers {
    // Convert miles to kilometers using the standard conversion factor.
    public static double convert(double miles) {
        if (miles < 0) throw new IllegalArgumentException("Distance cannot be negative"); return miles * 1.609344;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(convert(12.5));
    }
}
