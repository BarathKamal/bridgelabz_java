package com.bridgelabz.dsa_hashmap;

import java.util.HashMap;
import java.util.Map;

/**
 * Check whether characters in one string map consistently to another string.
 * Require a one-to-one mapping and equal string lengths.
 */
// Time Complexity: O(n) average, where n is the string length.
// Space Complexity: O(k), where k is the number of distinct characters.
public class IsomorphicStrings {
    // Track mappings in both directions to enforce a one-to-one match.
    public static boolean areIsomorphic(String first, String second) {
        if (first.length() != second.length()) return false;
        Map<Character, Character> forward = new HashMap<>();
        Map<Character, Character> reverse = new HashMap<>();
        for (int index = 0; index < first.length(); index++) {
            char left = first.charAt(index);
            char right = second.charAt(index);
            if (forward.containsKey(left) && forward.get(left) != right) return false;
            if (reverse.containsKey(right) && reverse.get(right) != left) return false;
            forward.put(left, right);
            reverse.put(right, left);
        }
        return true;
    }

    // Demonstrate checking a pair of strings for isomorphism.
    public static void main(String[] args) {
        System.out.println(areIsomorphic("paper", "title"));
    }
}
