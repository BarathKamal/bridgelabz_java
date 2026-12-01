package com.bridgelabz.dsa_searching_algorithms;

/**
 * Find the first index whose sorted-array value is at least a target.
 * Return the array length when all values are smaller.
 */
public class LowerBoundSearch {
    // Find the first index whose sorted-array value is at least a target.
    public static int lowerBound(int[] values, int target) {
        int left = 0, right = values.length;
                while (left < right) { int middle = left + (right - left) / 2; if (values[middle] < target) left = middle + 1; else right = middle; }
                return left;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(lowerBound(new int[] {1, 2, 2, 4, 7}, 3));
    }
}
