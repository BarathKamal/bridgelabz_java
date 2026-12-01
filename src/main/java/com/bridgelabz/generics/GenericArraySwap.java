package com.bridgelabz.generics;

/**
 * Swap two elements in an array of any reference type.
 * Reject indices outside the array bounds.
 */
public class GenericArraySwap {
    // Swap two elements after validating both array positions.
    static <T> T[] swap(T[] values, int first, int second) {
        if (first < 0 || second < 0 || first >= values.length || second >= values.length) throw new IndexOutOfBoundsException();
                T temporary = values[first]; values[first] = values[second]; values[second] = temporary;
                return values;
    }

    // Run the generic array swap example.
    public static void main(String[] args) { System.out.println(java.util.Arrays.toString(swap(new String[] {"first", "second"}, 0, 1))); }
}
