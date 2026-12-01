package com.bridgelabz.java_methods.level_2;

/**
 * Check whether an integer reads the same in reverse order.
 * Negative values are not palindromes.
 */
public class NumberPalindromeChecker {
    // Check whether an integer reads the same in reverse order.
    public static boolean isPalindrome(int number) {
        if (number < 0) return false; int original = number, reversed = 0;
                while (number > 0) { reversed = reversed * 10 + number % 10; number /= 10; }
                return original == reversed;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(isPalindrome(12321));
    }
}
