package com.bridgelabz.java_arrays.level_1;

/**
 * Find the second-largest distinct number in an integer array.
 * Return an empty optional when fewer than two distinct numbers exist.
 */
public class SecondLargestArrayValue {
    // Find the second-largest distinct number in an integer array.
    public static java.util.OptionalInt secondLargest(int[] values) {
        int largest = Integer.MIN_VALUE, second = Integer.MIN_VALUE; boolean hasLargest = false, hasSecond = false;
                for (int value : values) { if (!hasLargest || value > largest) { if (hasLargest) { second = largest; hasSecond = true; } largest = value; hasLargest = true; } else if (value < largest && (!hasSecond || value > second)) { second = value; hasSecond = true; } }
                return hasSecond ? java.util.OptionalInt.of(second) : java.util.OptionalInt.empty();
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(secondLargest(new int[] {9, 4, 7, 9, 2}));
    }
}
