package com.bridgelabz.design_patterns.structural_patterns;

/**
 * Adapt a Fahrenheit temperature source to a Celsius reading.
 * Keep the conversion behind a simple Celsius-facing method.
 */
public class FahrenheitAdapter {
    // Adapt a Fahrenheit temperature source to a Celsius reading.
    public static double celsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(celsius(98.6));
    }
}
