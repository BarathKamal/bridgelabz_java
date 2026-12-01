package com.bridgelabz.collections.list_interface;

/**
 * Combine two lists by alternating values from each list.
 * Append any remaining values from the longer list at the end.
 */
public class InterleaveTwoLists {
    // Combine two lists by alternating values from each list.
    static java.util.List<String> interleave(java.util.List<String> first, java.util.List<String> second) {
        java.util.List<String> result = new java.util.ArrayList<>();
                for (int i = 0; i < Math.max(first.size(), second.size()); i++) { if (i < first.size()) result.add(first.get(i)); if (i < second.size()) result.add(second.get(i)); }
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(interleave(java.util.List.of("A", "C"), java.util.List.of("B", "D", "E"))); }
}
