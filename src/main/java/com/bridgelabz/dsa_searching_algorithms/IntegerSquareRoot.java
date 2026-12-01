package com.bridgelabz.dsa_searching_algorithms;

/**
 * Find the floor of the square root of a nonnegative integer.
 * Use binary search without multiplying two large integers.
 */
public class IntegerSquareRoot {
    // Find the floor of the square root of a nonnegative integer.
    public static int floorSquareRoot(int number) {
        if (number < 0) throw new IllegalArgumentException("Number must be nonnegative"); int left = 0, right = number;
                while (left <= right) { int middle = left + (right - left) / 2; if (middle == 0 || middle <= number / middle) left = middle + 1; else right = middle - 1; }
                return right;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(floorSquareRoot(80));
    }
}
