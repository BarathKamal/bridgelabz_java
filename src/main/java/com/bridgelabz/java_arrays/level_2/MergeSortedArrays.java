package com.bridgelabz.java_arrays.level_2;

/**
 * Merge two sorted integer arrays into one sorted result.
 * Preserve duplicate values from both arrays.
 */
public class MergeSortedArrays {
    // Merge two sorted integer arrays into one sorted result.
    public static int[] merge(int[] first, int[] second) {
        int[] result = new int[first.length + second.length]; int i = 0, j = 0, k = 0;
                while (i < first.length && j < second.length) result[k++] = first[i] <= second[j] ? first[i++] : second[j++];
                while (i < first.length) result[k++] = first[i++]; while (j < second.length) result[k++] = second[j++];
                return result;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(merge(new int[] {1, 4, 8}, new int[] {2, 3, 9}));
    }
}
