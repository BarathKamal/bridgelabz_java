package com.bridgelabz.collections.map_interface;

/**
 * Calculate stock differences for each product between two inventories.
 * A positive result means the second inventory has more stock.
 */
public class InventoryMapDifference {
    // Calculate stock differences for each product between two inventories.
    static java.util.Map<String, Integer> difference(java.util.Map<String, Integer> before, java.util.Map<String, Integer> after) {
        java.util.Set<String> products = new java.util.HashSet<>(before.keySet()); products.addAll(after.keySet());
                java.util.Map<String, Integer> result = new java.util.HashMap<>();
                for (String product : products) result.put(product, after.getOrDefault(product, 0) - before.getOrDefault(product, 0));
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(difference(java.util.Map.of("pens", 8, "books", 2), java.util.Map.of("pens", 5, "rulers", 4))); }
}
