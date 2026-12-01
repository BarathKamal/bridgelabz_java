package com.bridgelabz.dsa_searching_algorithms;

/**
 * Find the first and last indices of a target in a sorted array.
 * Return {-1, -1} when the target does not appear.
 */
public class FirstAndLastOccurrence {
    // Find the first and last matching positions using binary search.
    public static int[] findRange(int[] values, int target) {
        int first = bound(values, target, false); if (first == values.length || values[first] != target) return new int[] {-1, -1};
        return new int[] {first, bound(values, target, true) - 1};
    }

    // Find either the first or the first position after target occurrences.
    private static int bound(int[] values, int target, boolean afterTarget) {
        int left = 0, right = values.length;
        while (left < right) { int middle = left + (right - left) / 2; if (values[middle] < target || (afterTarget && values[middle] == target)) left = middle + 1; else right = middle; }
        return left;
    }

    // Demonstrate finding both endpoints of a repeated value.
    public static void main(String[] args) { System.out.println(java.util.Arrays.toString(findRange(new int[] {1, 2, 2, 2, 4, 5}, 2))); }
}
