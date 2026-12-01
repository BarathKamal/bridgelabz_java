package com.bridgelabz.java_strings.level_3;

/**
 * Check whether a phrase is a palindrome ignoring case and punctuation.
 * Compare only letters and digits.
 */
public class PhrasePalindrome {
    // Check whether a phrase is a palindrome ignoring case and punctuation.
    public static boolean isPalindrome(String phrase) {
        String cleaned = phrase.toLowerCase(java.util.Locale.ROOT).replaceAll("[^\\p{L}0-9]", ""); int left = 0, right = cleaned.length() - 1;
                while (left < right) if (cleaned.charAt(left++) != cleaned.charAt(right--)) return false;
                return true;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama!"));
    }
}
