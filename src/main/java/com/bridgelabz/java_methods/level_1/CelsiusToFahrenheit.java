package com.bridgelabz.java_methods.level_1;

/**
 * Convert a temperature from Celsius to Fahrenheit.
 * Preserve fractional values in the result.
 */
public class CelsiusToFahrenheit {
    // Convert a temperature from Celsius to Fahrenheit.
    public static double convert(double celsius) {
        return celsius * 9.0 / 5.0 + 32;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(convert(25));
    }
}
