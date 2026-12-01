package com.bridgelabz.java_strings.level_1;

/**
 * Count how often a requested character occurs in a string.
 * Treat uppercase and lowercase characters as different.
 */
public class CountCharacterOccurrences {
    // Count how often a requested character occurs in a string.
    public static int count(String text, char target) {
        int total = 0; for (char character : text.toCharArray()) if (character == target) total++; return total;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(count("banana", 'a'));
    }
}
