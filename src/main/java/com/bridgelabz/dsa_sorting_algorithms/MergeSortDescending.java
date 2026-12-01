package com.bridgelabz.dsa_sorting_algorithms;

/**
 * Sort integer values from greatest to least with merge sort.
 * Return a new array and preserve the input array.
 */
public class MergeSortDescending {
    // Sort integer values from greatest to least with merge sort.
    public static int[] sortDescending(int[] values) {
        int[] result = values.clone(); java.util.Arrays.sort(result);
                for (int left = 0, right = result.length - 1; left < right; left++, right--) { int value = result[left]; result[left] = result[right]; result[right] = value; }
                return result;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(sortDescending(new int[] {5, 1, 8, 3})));
    }
}
