package com.bridgelabz.java_programming_element.practice_problems;

/**
 * Calculate a rectangle’s diagonal from its side lengths.
 * Reject negative side lengths.
 */
public class RectangleDiagonal {
    // Calculate a rectangle’s diagonal from its side lengths.
    public static double diagonal(double width, double height) {
        if (width < 0 || height < 0) throw new IllegalArgumentException("Sides cannot be negative"); return Math.hypot(width, height);
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(diagonal(3, 4));
    }
}
