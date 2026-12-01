package com.bridgelabz.java_methods.level_3;

/**
 * Return three integer values in ascending order.
 * Do not modify the caller’s input values.
 */
public class SortThreeNumbers {
    // Return three integer values in ascending order.
    public static int[] sort(int first, int second, int third) {
        int[] values = {first, second, third}; java.util.Arrays.sort(values); return values;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(sort(8, 2, 5)));
    }
}
