package com.bridgelabz.time_and_space_complexity;

import java.util.Arrays;

/**
 * Rotate an integer array to the right by a requested number of places.
 * Modify the input array in place and support rotations larger than its length.
 */
// Time Complexity: O(n), where n is the number of values.
// Space Complexity: O(1) auxiliary space.
public class RotateArray {
    // Normalize the rotation distance and reverse three array sections.
    public static int[] rotateRight(int[] values, int distance) {
        if (values.length == 0) return values;
        int rotations = Math.floorMod(distance, values.length);
        reverse(values, 0, values.length - 1);
        reverse(values, 0, rotations - 1);
        reverse(values, rotations, values.length - 1);
        return values;
    }

    // Reverse the values between the two inclusive indices.
    private static void reverse(int[] values, int left, int right) {
        while (left < right) {
            int temporary = values[left];
            values[left++] = values[right];
            values[right--] = temporary;
        }
    }

    // Demonstrate rotating an array to the right.
    public static void main(String[] args) {
        System.out.println(Arrays.toString(rotateRight(new int[] {1, 2, 3, 4, 5}, 2)));
    }
}
