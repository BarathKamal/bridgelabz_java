package com.bridgelabz.collections.list_interface;

/**
 * Split a list into consecutive batches of a requested size.
 * Keep the final batch shorter when values do not divide evenly.
 */
public class SplitListIntoBatches {
    // Split a list into consecutive batches of a requested size.
    static java.util.List<java.util.List<Integer>> split(java.util.List<Integer> values, int batchSize) {
        if (batchSize <= 0) throw new IllegalArgumentException("Batch size must be positive");
                java.util.List<java.util.List<Integer>> batches = new java.util.ArrayList<>();
                for (int start = 0; start < values.size(); start += batchSize) batches.add(new java.util.ArrayList<>(values.subList(start, Math.min(start + batchSize, values.size()))));
                return batches;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(split(java.util.List.of(1, 2, 3, 4, 5), 2)); }
}
