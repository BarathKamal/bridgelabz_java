package com.bridgelabz.java_strings.level_3;

/**
 * Find the length of the longest substring with no repeated characters.
 * Use a sliding window to process the string in one pass.
 */
public class LongestUniqueSubstring {
    // Find the length of the longest substring with no repeated characters.
    public static int length(String text) {
        java.util.Map<Character, Integer> lastSeen = new java.util.HashMap<>(); int start = 0, best = 0;
                for (int i = 0; i < text.length(); i++) { char character = text.charAt(i); if (lastSeen.containsKey(character)) start = Math.max(start, lastSeen.get(character) + 1); lastSeen.put(character, i); best = Math.max(best, i - start + 1); }
                return best;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(length("abcabcbb"));
    }
}
