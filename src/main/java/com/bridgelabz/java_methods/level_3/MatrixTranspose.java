package com.bridgelabz.java_methods.level_3;

/**
 * Create the transpose of a rectangular matrix.
 * Rows in the input become columns in the returned matrix.
 */
public class MatrixTranspose {
    // Create the transpose of a rectangular matrix.
    public static int[][] transpose(int[][] matrix) {
        if (matrix.length == 0) return new int[0][0]; int columns = matrix[0].length; int[][] result = new int[columns][matrix.length];
                for (int row = 0; row < matrix.length; row++) { if (matrix[row].length != columns) throw new IllegalArgumentException("Matrix must be rectangular"); for (int column = 0; column < columns; column++) result[column][row] = matrix[row][column]; }
                return result;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(transpose(new int[][] {{1, 2, 3}, {4, 5, 6}}));
    }
}
