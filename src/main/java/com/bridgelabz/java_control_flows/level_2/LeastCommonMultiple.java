package com.bridgelabz.java_control_flows.level_2;

/**
 * Find the least common multiple of two nonzero integers.
 * Return a nonnegative result and avoid multiplying before division.
 */
public class LeastCommonMultiple {
    // Find the least common multiple of two nonzero integers.
    public static long lcm(int first, int second) {
        if (first == 0 || second == 0) return 0; int a = Math.abs(first), b = Math.abs(second), x = a, y = b;
                while (y != 0) { int r = x % y; x = y; y = r; }
                return (long) a / x * b;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(lcm(12, 18));
    }
}
