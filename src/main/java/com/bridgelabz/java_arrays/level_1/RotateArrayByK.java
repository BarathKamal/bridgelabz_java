package com.bridgelabz.java_arrays.level_1;

/**
 * Rotate an integer array to the right by k positions.
 * Return a new array and handle rotations larger than its length.
 */
public class RotateArrayByK {
    // Rotate an integer array to the right by k positions.
    public static int[] rotate(int[] values, int k) {
        if (values.length == 0) return new int[0];
                int shift = Math.floorMod(k, values.length); int[] result = new int[values.length];
                for (int i = 0; i < values.length; i++) result[(i + shift) % values.length] = values[i];
                return result;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(rotate(new int[] {1, 2, 3, 4, 5}, 2));
    }
}
