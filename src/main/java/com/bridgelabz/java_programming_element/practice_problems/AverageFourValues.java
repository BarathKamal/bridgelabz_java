package com.bridgelabz.java_programming_element.practice_problems;

/**
 * Calculate the arithmetic mean of four numeric values.
 * Return a double to retain fractional averages.
 */
public class AverageFourValues {
    // Calculate the arithmetic mean of four numeric values.
    public static double average(double first, double second, double third, double fourth) {
        return (first + second + third + fourth) / 4.0;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(average(10, 12, 15, 17));
    }
}
