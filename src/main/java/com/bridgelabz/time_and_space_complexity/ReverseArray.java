package com.bridgelabz.time_and_space_complexity;

import java.util.Arrays;

/**
 * Reverse the elements of an integer array in place.
 * Return the same array after its order has been reversed.
 */
// Time Complexity: O(n), where n is the number of values.
// Space Complexity: O(1) auxiliary space.
public class ReverseArray {
    // Swap values from the two ends until the array is reversed.
    public static int[] reverse(int[] values) {
        int left = 0;
        int right = values.length - 1;
        while (left < right) {
            int temporary = values[left];
            values[left++] = values[right];
            values[right--] = temporary;
        }
        return values;
    }

    // Demonstrate reversing an integer array.
    public static void main(String[] args) {
        System.out.println(Arrays.toString(reverse(new int[] {1, 2, 3, 4, 5})));
    }
}
