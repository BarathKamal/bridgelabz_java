package com.bridgelabz.java_arrays.level_2;

/**
 * Find the length of the longest strictly increasing contiguous run.
 * Return zero for an empty array.
 */
public class LongestIncreasingRun {
    // Find the length of the longest strictly increasing contiguous run.
    public static int longestRun(int[] values) {
        if (values.length == 0) return 0; int current = 1, longest = 1;
                for (int i = 1; i < values.length; i++) { current = values[i] > values[i - 1] ? current + 1 : 1; longest = Math.max(longest, current); }
                return longest;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(longestRun(new int[] {1, 2, 4, 3, 5, 6, 7, 1}));
    }
}
