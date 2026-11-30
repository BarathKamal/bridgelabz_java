package com.bridgelabz.dsa_hashmap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Group words that contain the same letters in different orders.
 * Keep groups and words in the order they first appear.
 */
// Time Complexity: O(w * c log c), for w words of at most c characters.
// Space Complexity: O(w * c) for the grouped words and their keys.
public class GroupAnagrams {
    // Use each word's sorted characters as its anagram group key.
    public static List<List<String>> group(String[] words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    // Demonstrate grouping words that are anagrams.
    public static void main(String[] args) {
        System.out.println(group(new String[] {"eat", "tea", "tan", "ate", "nat", "bat"}));
    }
}
