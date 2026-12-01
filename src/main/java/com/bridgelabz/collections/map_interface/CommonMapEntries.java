package com.bridgelabz.collections.map_interface;

/**
 * Find key-value entries that are identical in two maps.
 * Return the shared entries in a new map.
 */
public class CommonMapEntries {
    // Find key-value entries that are identical in two maps.
    static java.util.Map<String, Integer> common(java.util.Map<String, Integer> first, java.util.Map<String, Integer> second) {
        java.util.Map<String, Integer> result = new java.util.HashMap<>();
                first.forEach((key, value) -> { if (java.util.Objects.equals(second.get(key), value) && second.containsKey(key)) result.put(key, value); });
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(common(java.util.Map.of("A", 1, "B", 2), java.util.Map.of("A", 1, "B", 9))); }
}
