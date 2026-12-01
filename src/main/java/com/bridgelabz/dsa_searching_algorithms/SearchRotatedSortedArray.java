package com.bridgelabz.dsa_searching_algorithms;

/**
 * Find a target in a sorted array rotated at an unknown position.
 * Assume all array values are distinct and return -1 when absent.
 */
public class SearchRotatedSortedArray {
    // Find a target in a sorted array rotated at an unknown position.
    public static int search(int[] values, int target) {
        int left = 0, right = values.length - 1;
                while (left <= right) { int middle = left + (right - left) / 2; if (values[middle] == target) return middle; if (values[left] <= values[middle]) { if (values[left] <= target && target < values[middle]) right = middle - 1; else left = middle + 1; } else { if (values[middle] < target && target <= values[right]) left = middle + 1; else right = middle - 1; } }
                return -1;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(search(new int[] {4, 5, 6, 7, 0, 1, 2}, 0));
    }
}
