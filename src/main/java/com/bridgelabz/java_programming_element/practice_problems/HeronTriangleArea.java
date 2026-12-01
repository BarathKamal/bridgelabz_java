package com.bridgelabz.java_programming_element.practice_problems;

/**
 * Calculate a triangle area from its three side lengths.
 * Reject sides that cannot form a triangle.
 */
public class HeronTriangleArea {
    // Calculate a triangle area from its three side lengths.
    public static double area(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0 || a + b <= c || a + c <= b || b + c <= a) throw new IllegalArgumentException("Invalid triangle sides"); double semi = (a + b + c) / 2;
                return Math.sqrt(semi * (semi - a) * (semi - b) * (semi - c));
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(area(5, 6, 7));
    }
}
