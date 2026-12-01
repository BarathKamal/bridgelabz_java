package com.bridgelabz.collections.map_interface;

/**
 * Remove entries whose integer values are below a threshold.
 * Return a new map and preserve the input map.
 */
public class RemoveMapEntriesBelowThreshold {
    // Remove entries whose integer values are below a threshold.
    static java.util.Map<String, Integer> keepAtLeast(java.util.Map<String, Integer> source, int threshold) {
        java.util.Map<String, Integer> result = new java.util.HashMap<>();
                source.forEach((key, value) -> { if (value >= threshold) result.put(key, value); });
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(keepAtLeast(java.util.Map.of("A", 5, "B", 2, "C", 8), 5)); }
}
