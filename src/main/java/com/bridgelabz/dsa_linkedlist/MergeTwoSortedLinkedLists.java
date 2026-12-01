package com.bridgelabz.dsa_linkedlist;

/**
 * Merge two sorted linked lists into a new sorted linked list.
 * Preserve all input values and duplicates.
 */
public class MergeTwoSortedLinkedLists {
    // Merge two sorted linked lists into a new sorted linked list.
    public static java.util.LinkedList<Integer> merge(java.util.List<Integer> first, java.util.List<Integer> second) {
        java.util.LinkedList<Integer> result = new java.util.LinkedList<>(); int i = 0, j = 0;
                while (i < first.size() && j < second.size()) result.add(first.get(i) <= second.get(j) ? first.get(i++) : second.get(j++));
                while (i < first.size()) result.add(first.get(i++)); while (j < second.size()) result.add(second.get(j++));
                return result;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(merge(java.util.List.of(1, 4, 7), java.util.List.of(2, 3, 8)));
    }
}
