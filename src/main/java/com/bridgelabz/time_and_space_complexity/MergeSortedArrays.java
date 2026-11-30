package com.bridgelabz.time_and_space_complexity;

import java.util.Arrays;

/**
 * Merge two ascending sorted arrays into one ascending sorted array.
 * Include every input value, including duplicates.
 */
// Time Complexity: O(n + m), for arrays of lengths n and m.
// Space Complexity: O(n + m) for the merged result.
public class MergeSortedArrays {
    // Compare the next values from both arrays and append the smaller one.
    public static int[] merge(int[] first, int[] second) {
        int[] result = new int[first.length + second.length];
        int left = 0;
        int right = 0;
        int output = 0;
        while (left < first.length && right < second.length) {
            result[output++] = first[left] <= second[right] ? first[left++] : second[right++];
        }
        while (left < first.length) result[output++] = first[left++];
        while (right < second.length) result[output++] = second[right++];
        return result;
    }

    // Demonstrate merging two sorted arrays.
    public static void main(String[] args) {
        System.out.println(Arrays.toString(merge(new int[] {1, 4, 8}, new int[] {2, 3, 9})));
    }
}
