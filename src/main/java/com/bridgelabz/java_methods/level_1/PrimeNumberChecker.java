package com.bridgelabz.java_methods.level_1;

/**
 * Determine whether an integer is a prime number.
 * Check divisors only through the square root of the input.
 */
public class PrimeNumberChecker {
    // Determine whether an integer is a prime number.
    public static boolean isPrime(int number) {
        if (number < 2) return false;
                for (int divisor = 2; divisor <= number / divisor; divisor++) if (number % divisor == 0) return false;
                return true;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(isPrime(97));
    }
}
