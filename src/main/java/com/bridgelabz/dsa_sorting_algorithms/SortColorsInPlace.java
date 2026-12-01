package com.bridgelabz.dsa_sorting_algorithms;

/**
 * Sort an array containing only zero, one, and two values.
 * Use three pointers and do not call a library sort.
 */
public class SortColorsInPlace {
    // Sort an array containing only zero, one, and two values.
    public static int[] sortColors(int[] values) {
        int low = 0, current = 0, high = values.length - 1;
                while (current <= high) { if (values[current] == 0) { int t = values[low]; values[low++] = values[current]; values[current++] = t; } else if (values[current] == 1) current++; else if (values[current] == 2) { int t = values[high]; values[high--] = values[current]; values[current] = t; } else throw new IllegalArgumentException("Values must be 0, 1, or 2"); }
                return values;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(sortColors(new int[] {2, 0, 2, 1, 1, 0})));
    }
}
