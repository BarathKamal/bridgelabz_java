package com.bridgelabz.java_control_flows.level_3;

/**
 * Convert a nonnegative integer to a binary string.
 * Return zero as the single character 0.
 */
public class DecimalToBinary {
    // Convert a nonnegative integer to a binary string.
    public static String toBinary(int number) {
        if (number < 0) throw new IllegalArgumentException("Number must be nonnegative"); if (number == 0) return "0"; StringBuilder bits = new StringBuilder();
                while (number > 0) { bits.append(number % 2); number /= 2; }
                return bits.reverse().toString();
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(toBinary(45));
    }
}
