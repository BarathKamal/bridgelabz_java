package com.bridgelabz.java_methods.level_1;

/**
 * Calculate the factorial of a nonnegative integer.
 * Use checked multiplication to detect long overflow.
 */
public class FactorialCalculator {
    // Calculate the factorial of a nonnegative integer.
    public static long factorial(int number) {
        if (number < 0) throw new IllegalArgumentException("Number must be nonnegative"); long result = 1;
                for (int factor = 2; factor <= number; factor++) result = Math.multiplyExact(result, factor);
                return result;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(factorial(10));
    }
}
