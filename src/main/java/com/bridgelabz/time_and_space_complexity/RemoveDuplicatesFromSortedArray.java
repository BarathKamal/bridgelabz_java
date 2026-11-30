package com.bridgelabz.time_and_space_complexity;

import java.util.Arrays;

/**
 * Remove duplicate values from an ascending sorted array in place.
 * Return the length of the unique prefix at the start of the array.
 */
// Time Complexity: O(n), where n is the number of values.
// Space Complexity: O(1) auxiliary space.
public class RemoveDuplicatesFromSortedArray {
    // Compact unique values into the front of the input array.
    public static int uniqueLength(int[] values) {
        if (values.length == 0) return 0;
        int write = 1;
        for (int read = 1; read < values.length; read++) {
            if (values[read] != values[write - 1]) values[write++] = values[read];
        }
        return write;
    }

    // Demonstrate in-place duplicate removal and print its unique prefix.
    public static void main(String[] args) {
        int[] values = {1, 1, 2, 2, 3};
        int length = uniqueLength(values);
        System.out.println(Arrays.toString(Arrays.copyOf(values, length)));
    }
}
