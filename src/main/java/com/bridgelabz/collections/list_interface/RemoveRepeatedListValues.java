package com.bridgelabz.collections.list_interface;

/**
 * Remove duplicate integers from a list while preserving first occurrence order.
 * Return a new list and leave the input unchanged.
 */
public class RemoveRepeatedListValues {
    // Remove duplicate integers from a list while preserving first occurrence order.
    static java.util.List<Integer> unique(java.util.List<Integer> values) {
        return new java.util.ArrayList<>(new java.util.LinkedHashSet<>(values));
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(unique(java.util.List.of(4, 2, 4, 3, 2))); }
}
