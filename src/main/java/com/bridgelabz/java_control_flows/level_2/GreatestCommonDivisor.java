package com.bridgelabz.java_control_flows.level_2;

/**
 * Find the greatest common divisor of two integers.
 * Use repeated remainders and support negative inputs.
 */
public class GreatestCommonDivisor {
    // Find the greatest common divisor of two integers.
    public static int gcd(int first, int second) {
        first = Math.abs(first); second = Math.abs(second);
                while (second != 0) { int remainder = first % second; first = second; second = remainder; }
                return first;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(gcd(84, 30));
    }
}
