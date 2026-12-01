package com.bridgelabz.java_programming_element.practice_problems;

/**
 * Calculate the sum of the first n terms of an arithmetic progression.
 * Use the first term and common difference as inputs.
 */
public class ArithmeticProgressionSum {
    // Calculate the sum of the first n terms of an arithmetic progression.
    public static long sum(long first, long difference, int terms) {
        if (terms < 0) throw new IllegalArgumentException("Term count cannot be negative"); if (terms == 0) return 0; long last = first + (long) (terms - 1) * difference;
                return (long) terms * (first + last) / 2;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(sum(3, 4, 8));
    }
}
