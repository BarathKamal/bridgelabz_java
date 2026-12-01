package com.bridgelabz.dsa_sorting_algorithms;

/**
 * Sort integer values with a counting array.
 * Support negative values and reject an excessive value range.
 */
public class CountingSort {
    // Sort integer values with a counting array.
    public static int[] sort(int[] values) {
        if (values.length == 0) return values; int min = java.util.Arrays.stream(values).min().orElseThrow(), max = java.util.Arrays.stream(values).max().orElseThrow(); long range = (long) max - min + 1; if (range > 1_000_000) throw new IllegalArgumentException("Value range is too large"); int[] counts = new int[(int) range];
                for (int value : values) counts[value - min]++; int index = 0; for (int i = 0; i < counts.length; i++) while (counts[i]-- > 0) values[index++] = i + min; return values;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(sort(new int[] {4, -2, 1, 4, 0, -2})));
    }
}
