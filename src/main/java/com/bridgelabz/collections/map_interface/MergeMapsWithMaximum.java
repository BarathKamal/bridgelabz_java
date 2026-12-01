package com.bridgelabz.collections.map_interface;

/**
 * Merge two integer maps by keeping the larger value for each key.
 * Include keys found in either input map.
 */
public class MergeMapsWithMaximum {
    // Merge two integer maps by keeping the larger value for each key.
    static java.util.Map<String, Integer> mergeMaximum(java.util.Map<String, Integer> first, java.util.Map<String, Integer> second) {
        java.util.Map<String, Integer> result = new java.util.HashMap<>(first);
                second.forEach((key, value) -> result.merge(key, value, Math::max));
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(mergeMaximum(java.util.Map.of("A", 3, "B", 4), java.util.Map.of("A", 7, "C", 2))); }
}
