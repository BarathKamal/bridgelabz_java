package com.bridgelabz.java_control_flows.level_3;

/**
 * Convert a binary digit string to its decimal integer value.
 * Reject empty strings and characters other than zero and one.
 */
public class BinaryToDecimal {
    // Convert a binary digit string to its decimal integer value.
    public static long toDecimal(String binary) {
        if (binary == null || binary.isEmpty() || !binary.matches("[01]+")) throw new IllegalArgumentException("Invalid binary value"); long value = 0;
                for (char bit : binary.toCharArray()) value = Math.addExact(Math.multiplyExact(value, 2), bit - '0');
                return value;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(toDecimal("101101"));
    }
}
