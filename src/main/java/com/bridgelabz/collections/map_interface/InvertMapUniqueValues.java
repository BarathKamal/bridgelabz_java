package com.bridgelabz.collections.map_interface;

/**
 * Reverse a map so each original value becomes a key.
 * Reject input when two keys share the same value.
 */
public class InvertMapUniqueValues {
    // Reverse a map so each original value becomes a key.
    static <K, V> java.util.Map<V, K> invert(java.util.Map<K, V> source) {
        java.util.Map<V, K> result = new java.util.LinkedHashMap<>();
                for (java.util.Map.Entry<K, V> entry : source.entrySet()) if (result.putIfAbsent(entry.getValue(), entry.getKey()) != null) throw new IllegalArgumentException("Values must be unique");
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(invert(java.util.Map.of("one", 1, "two", 2))); }
}
