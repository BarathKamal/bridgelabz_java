package com.bridgelabz.time_and_space_complexity;

/**
 * Find the greatest sum of any non-empty contiguous section of an array.
 * Require at least one value in the input array.
 */
// Time Complexity: O(n), where n is the number of values.
// Space Complexity: O(1) auxiliary space.
public class MaximumSubarraySum {
    // Track the best sum ending at each position and the overall best sum.
    public static int maximumSum(int[] values) {
        if (values.length == 0) throw new IllegalArgumentException("Array must not be empty");
        int current = values[0];
        int best = values[0];
        for (int index = 1; index < values.length; index++) {
            current = Math.max(values[index], current + values[index]);
            best = Math.max(best, current);
        }
        return best;
    }

    // Demonstrate finding the largest contiguous subarray sum.
    public static void main(String[] args) {
        System.out.println(maximumSum(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4}));
    }
}
