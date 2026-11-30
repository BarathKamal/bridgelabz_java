package com.bridgelabz.time_and_space_complexity;

/**
 * Find a target value in an ascending sorted array.
 * Return its index, or -1 when the target is absent.
 */
// Time Complexity: O(log n), where n is the number of values.
// Space Complexity: O(1) auxiliary space.
public class BinarySearch {
    // Search a sorted array by repeatedly halving the search range.
    public static int search(int[] values, int target) {
        int low = 0;
        int high = values.length - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            if (values[middle] == target) return middle;
            if (values[middle] < target) low = middle + 1;
            else high = middle - 1;
        }
        return -1;
    }

    // Demonstrate searching for a value in a sorted array.
    public static void main(String[] args) {
        System.out.println(search(new int[] {1, 3, 5, 7, 9}, 7));
    }
}
