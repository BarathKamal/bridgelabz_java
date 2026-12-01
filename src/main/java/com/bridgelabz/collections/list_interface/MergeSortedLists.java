package com.bridgelabz.collections.list_interface;

/**
 * Merge two ascending lists into one ascending result.
 * Retain duplicate values from both input lists.
 */
public class MergeSortedLists {
    // Merge two ascending lists into one ascending result.
    static java.util.List<Integer> merge(java.util.List<Integer> first, java.util.List<Integer> second) {
        java.util.List<Integer> result = new java.util.ArrayList<>(first.size() + second.size()); int i = 0, j = 0;
                while (i < first.size() && j < second.size()) result.add(first.get(i) <= second.get(j) ? first.get(i++) : second.get(j++));
                while (i < first.size()) result.add(first.get(i++)); while (j < second.size()) result.add(second.get(j++));
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(merge(java.util.List.of(1, 4, 8), java.util.List.of(2, 3, 9))); }
}
