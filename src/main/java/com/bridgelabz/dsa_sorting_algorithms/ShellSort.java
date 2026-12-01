package com.bridgelabz.dsa_sorting_algorithms;

/**
 * Sort an integer array in place using diminishing insertion-sort gaps.
 * Finish with a gap of one to ensure the complete array is ordered.
 */
public class ShellSort {
    // Sort an integer array in place using diminishing insertion-sort gaps.
    public static int[] sort(int[] values) {
        for (int gap = values.length / 2; gap > 0; gap /= 2) for (int i = gap; i < values.length; i++) { int value = values[i], j = i; while (j >= gap && values[j - gap] > value) { values[j] = values[j - gap]; j -= gap; } values[j] = value; }
                return values;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(sort(new int[] {9, 2, 7, 3, 1, 8})));
    }
}
