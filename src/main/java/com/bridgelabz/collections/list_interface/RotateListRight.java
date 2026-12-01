package com.bridgelabz.collections.list_interface;

/**
 * Rotate list values right by a number of positions.
 * Handle rotation amounts greater than the list length.
 */
public class RotateListRight {
    // Rotate list values right by a number of positions.
    static java.util.List<Integer> rotateRight(java.util.List<Integer> values, int distance) {
        if (values.isEmpty()) return new java.util.ArrayList<>();
                int shift = Math.floorMod(distance, values.size());
                java.util.List<Integer> result = new java.util.ArrayList<>(values);
                java.util.Collections.rotate(result, shift);
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(rotateRight(java.util.List.of(1, 2, 3, 4, 5), 2)); }
}
