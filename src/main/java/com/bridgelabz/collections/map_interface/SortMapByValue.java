package com.bridgelabz.collections.map_interface;

/**
 * Return map entries ordered by ascending integer values.
 * Use key order to break ties consistently.
 */
public class SortMapByValue {
    // Return map entries ordered by ascending integer values.
    static java.util.Map<String, Integer> sortByValue(java.util.Map<String, Integer> source) {
        java.util.Map<String, Integer> result = new java.util.LinkedHashMap<>();
                source.entrySet().stream().sorted(java.util.Map.Entry.<String, Integer>comparingByValue().thenComparing(java.util.Map.Entry.comparingByKey())).forEach(entry -> result.put(entry.getKey(), entry.getValue()));
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(sortByValue(java.util.Map.of("pear", 3, "apple", 2, "plum", 2))); }
}
