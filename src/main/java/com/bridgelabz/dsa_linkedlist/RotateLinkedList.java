package com.bridgelabz.dsa_linkedlist;

/**
 * Rotate a linked list to the right by k positions.
 * Return a new list and support rotations greater than its length.
 */
public class RotateLinkedList {
    // Rotate a linked list to the right by k positions.
    public static java.util.LinkedList<Integer> rotate(java.util.List<Integer> values, int k) {
        java.util.LinkedList<Integer> result = new java.util.LinkedList<>(values); if (result.isEmpty()) return result; int shift = Math.floorMod(k, result.size());
                for (int i = 0; i < shift; i++) result.addFirst(result.removeLast());
                return result;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(rotate(java.util.List.of(1, 2, 3, 4, 5), 2));
    }
}
