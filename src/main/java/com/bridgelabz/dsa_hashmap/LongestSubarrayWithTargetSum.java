package com.bridgelabz.dsa_hashmap;

/**
 * Find the longest contiguous subarray whose values add to a target.
 * Use prefix sums so negative values are supported.
 */
public class LongestSubarrayWithTargetSum {
    // Find the longest contiguous subarray whose values add to a target.
    public static int longest(int[] values, int target) {
        java.util.Map<Long, Integer> firstIndex = new java.util.HashMap<>(); firstIndex.put(0L, -1); long sum = 0; int longest = 0;
                for (int i = 0; i < values.length; i++) { sum += values[i]; if (firstIndex.containsKey(sum - target)) longest = Math.max(longest, i - firstIndex.get(sum - target)); firstIndex.putIfAbsent(sum, i); }
                return longest;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(longest(new int[] {1, -1, 5, -2, 3}, 3));
    }
}
