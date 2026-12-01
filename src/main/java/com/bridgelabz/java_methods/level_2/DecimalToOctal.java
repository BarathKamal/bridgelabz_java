package com.bridgelabz.java_methods.level_2;

/**
 * Convert a nonnegative decimal integer to an octal string.
 * Use repeated division by eight.
 */
public class DecimalToOctal {
    // Convert a nonnegative decimal integer to an octal string.
    public static String toOctal(int number) {
        if (number < 0) throw new IllegalArgumentException("Number must be nonnegative"); if (number == 0) return "0"; StringBuilder digits = new StringBuilder();
                while (number > 0) { digits.append(number % 8); number /= 8; }
                return digits.reverse().toString();
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(toOctal(100));
    }
}
