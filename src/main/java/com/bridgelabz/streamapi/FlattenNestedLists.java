/**
 * Flatten a list of lists into one list of values.
 * Demonstrates a reusable streamapi solution.
 */
package com.bridgelabz.streamapi;

public class FlattenNestedLists {
    // Flatten a list of lists into one list of values.
    static java.util.List<Integer> flatten(java.util.List<java.util.List<Integer>> groups) {
        return groups.stream().flatMap(java.util.Collection::stream).toList();
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(flatten(java.util.List.of(java.util.List.of(1, 2), java.util.List.of(3))));
    }
}
