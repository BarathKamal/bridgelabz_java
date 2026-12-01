package com.bridgelabz.collections.map_interface;

/**
 * Group all map keys that share the same value.
 * Preserve key encounter order within each group.
 */
public class GroupMapKeysByValue {
    // Group all map keys that share the same value.
    static java.util.Map<Integer, java.util.List<String>> group(java.util.Map<String, Integer> source) {
        java.util.Map<Integer, java.util.List<String>> result = new java.util.LinkedHashMap<>();
                source.forEach((key, value) -> result.computeIfAbsent(value, ignored -> new java.util.ArrayList<>()).add(key));
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(group(java.util.Map.of("Ana", 1, "Bo", 2, "Cal", 1))); }
}
