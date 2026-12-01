package com.bridgelabz.java_methods.level_2;

/**
 * Find the greatest common divisor using recursive method calls.
 * Normalize negative inputs before applying the Euclidean rule.
 */
public class RecursiveGreatestCommonDivisor {
    // Find the greatest common divisor using recursive method calls.
    public static int gcd(int first, int second) {
        first = Math.abs(first); second = Math.abs(second);
                if (second == 0) return first;
                return gcd(second, first % second);
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(gcd(120, 84));
    }
}
