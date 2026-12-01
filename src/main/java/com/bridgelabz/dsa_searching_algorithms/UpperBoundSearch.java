package com.bridgelabz.dsa_searching_algorithms;

/**
 * Find the first index whose sorted-array value is greater than a target.
 * Return the array length when no value is greater.
 */
public class UpperBoundSearch {
    // Find the first index whose sorted-array value is greater than a target.
    public static int upperBound(int[] values, int target) {
        int left = 0, right = values.length;
                while (left < right) { int middle = left + (right - left) / 2; if (values[middle] <= target) left = middle + 1; else right = middle; }
                return left;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(upperBound(new int[] {1, 2, 2, 4, 7}, 2));
    }
}
