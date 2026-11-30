package com.bridgelabz.time_and_space_complexity;

import java.util.HashMap;
import java.util.Map;

/**
 * Find the indices of two numbers whose values add to a target.
 * Return an empty array when no matching pair exists.
 */
// Time Complexity: O(n) average, where n is the number of values.
// Space Complexity: O(n) for the value-to-index map.
public class TwoSum {
    // Return indices of the first pair that adds up to the target.
    public static int[] findPair(int[] values, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int index = 0; index < values.length; index++) {
            int needed = target - values[index];
            if (seen.containsKey(needed)) return new int[] {seen.get(needed), index};
            seen.put(values[index], index);
        }
        return new int[0];
    }

    // Demonstrate finding a pair in a small integer array.
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(findPair(new int[] {2, 7, 11, 15}, 9)));
    }
}
