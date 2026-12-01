package com.bridgelabz.collections.set_interface;

/**
 * Find values that occur in every supplied list.
 * Return an empty set when no lists are supplied.
 */
public class CommonValuesAcrossLists {
    // Find values that occur in every supplied list.
    static java.util.Set<Integer> common(java.util.List<java.util.List<Integer>> lists) {
        if (lists.isEmpty()) return java.util.Set.of(); java.util.Set<Integer> result = new java.util.HashSet<>(lists.get(0));
                for (int i = 1; i < lists.size(); i++) result.retainAll(new java.util.HashSet<>(lists.get(i)));
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(common(java.util.List.of(java.util.List.of(1, 2, 3), java.util.List.of(2, 3), java.util.List.of(0, 2)))); }
}
