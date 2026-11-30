package com.bridgelabz.time_and_space_complexity;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Find the first character that occurs exactly once in a string.
 * Return an empty optional when every character repeats.
 */
// Time Complexity: O(n) average, where n is the string length.
// Space Complexity: O(k), where k is the number of distinct characters.
public class FirstNonRepeatingCharacter {
    // Count characters in order, then return the first character with count one.
    public static Optional<Character> find(String text) {
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char character : text.toCharArray()) counts.merge(character, 1, Integer::sum);
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) return Optional.of(entry.getKey());
        }
        return Optional.empty();
    }

    // Demonstrate finding the first unique character.
    public static void main(String[] args) {
        System.out.println(find("swiss"));
    }
}
