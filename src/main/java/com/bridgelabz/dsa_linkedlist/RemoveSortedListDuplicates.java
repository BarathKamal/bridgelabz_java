package com.bridgelabz.dsa_linkedlist;

/**
 * Remove repeated values from a sorted linked list.
 * Keep the first node for each distinct value.
 */
public class RemoveSortedListDuplicates {
    // Remove repeated values from a sorted linked list.
    public static java.util.LinkedList<Integer> removeDuplicates(java.util.List<Integer> values) {
        java.util.LinkedList<Integer> result = new java.util.LinkedList<>();
                for (int value : values) if (result.isEmpty() || result.getLast() != value) result.add(value);
                return result;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(removeDuplicates(java.util.List.of(1, 1, 2, 3, 3, 4)));
    }
}
