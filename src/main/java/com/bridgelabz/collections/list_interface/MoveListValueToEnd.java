package com.bridgelabz.collections.list_interface;

/**
 * Move every occurrence of a selected value to the end of a list.
 * Preserve the order of matching and nonmatching values.
 */
public class MoveListValueToEnd {
    // Move every occurrence of a selected value to the end of a list.
    static java.util.List<Integer> moveToEnd(java.util.List<Integer> values, int target) {
        java.util.List<Integer> result = new java.util.ArrayList<>(); int matches = 0;
                for (int value : values) if (value == target) matches++; else result.add(value);
                for (int i = 0; i < matches; i++) result.add(target);
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(moveToEnd(java.util.List.of(2, 1, 2, 3, 4, 2), 2)); }
}
