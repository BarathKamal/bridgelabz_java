package com.bridgelabz.java_methods.level_3;

/**
 * Count each character in a string while preserving encounter order.
 * Treat uppercase and lowercase characters as distinct values.
 */
public class CharacterFrequencyMap {
    // Count each character in a string while preserving encounter order.
    public static java.util.Map<Character, Integer> frequencies(String text) {
        java.util.Map<Character, Integer> result = new java.util.LinkedHashMap<>();
                for (char character : text.toCharArray()) result.merge(character, 1, Integer::sum);
                return result;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(frequencies("banana"));
    }
}
