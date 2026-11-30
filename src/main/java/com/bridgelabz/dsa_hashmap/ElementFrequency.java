package com.bridgelabz.dsa_hashmap;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Count how many times each integer appears in an input array.
 * Preserve the order in which distinct values first appear.
 */
// Time Complexity: O(n) average, where n is the array length.
// Space Complexity: O(k), where k is the number of distinct integers.
public class ElementFrequency {
    // Build and return a frequency map for the input values.
    public static Map<Integer, Integer> count(int[] values) {
        Map<Integer, Integer> frequencies = new LinkedHashMap<>();
        for (int value : values) frequencies.merge(value, 1, Integer::sum);
        return frequencies;
    }

    // Demonstrate counting frequencies in an integer array.
    public static void main(String[] args) {
        System.out.println(count(new int[] {4, 2, 4, 3, 2, 4}));
    }
}
