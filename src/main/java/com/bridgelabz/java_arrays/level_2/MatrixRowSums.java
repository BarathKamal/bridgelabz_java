package com.bridgelabz.java_arrays.level_2;

/**
 * Calculate the sum of every row in a rectangular integer matrix.
 * Return one total for each matrix row.
 */
public class MatrixRowSums {
    // Calculate the sum of every row in a rectangular integer matrix.
    public static int[] rowSums(int[][] matrix) {
        int[] sums = new int[matrix.length];
                for (int row = 0; row < matrix.length; row++) for (int value : matrix[row]) sums[row] += value;
                return sums;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(rowSums(new int[][] {{1, 2}, {3, 4}, {5, 6}}));
    }
}
