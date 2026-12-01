package com.bridgelabz.dsa_hashmap;

/**
 * Count index pairs whose absolute value difference equals k.
 * Count each pair of array positions once.
 */
public class CountPairsWithDifference {
    // Count index pairs whose absolute value difference equals k.
    public static int countPairs(int[] values, int k) {
        if (k < 0) return 0; java.util.Map<Integer, Integer> counts = new java.util.HashMap<>(); for (int value : values) counts.merge(value, 1, Integer::sum); int pairs = 0;
                if (k == 0) { for (int frequency : counts.values()) pairs += frequency * (frequency - 1) / 2; } else for (int value : counts.keySet()) { long other = (long) value + k; if (other <= Integer.MAX_VALUE) pairs += counts.get(value) * counts.getOrDefault((int) other, 0); }
                return pairs;
    }

    // Run an example of this problem and display the result.
    public static void main(String[] args) {
        System.out.println(countPairs(new int[] {1, 5, 3, 4, 2}, 2));
    }
}
