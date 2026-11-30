package com.bridgelabz.time_and_space_complexity;

import java.util.Arrays;

/**
 * Move all zero values to the end of an integer array in place.
 * Preserve the relative order of all nonzero values.
 */
// Time Complexity: O(n), where n is the number of values.
// Space Complexity: O(1) auxiliary space.
public class MoveZeroes {
    // Copy nonzero values forward, then fill the remaining positions with zero.
    public static int[] moveToEnd(int[] values) {
        int write = 0;
        for (int value : values) {
            if (value != 0) values[write++] = value;
        }
        while (write < values.length) values[write++] = 0;
        return values;
    }

    // Demonstrate moving zero values to the end of the array.
    public static void main(String[] args) {
        System.out.println(Arrays.toString(moveToEnd(new int[] {0, 1, 0, 3, 12})));
    }
}
