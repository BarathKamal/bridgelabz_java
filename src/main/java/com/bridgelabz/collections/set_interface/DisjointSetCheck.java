package com.bridgelabz.collections.set_interface;

/**
 * Check whether two sets have no values in common.
 * Return as soon as a shared value is found.
 */
public class DisjointSetCheck {
    // Check whether two sets have no values in common.
    static <T> boolean areDisjoint(java.util.Set<T> first, java.util.Set<T> second) {
        java.util.Set<T> smaller = first.size() < second.size() ? first : second; java.util.Set<T> larger = smaller == first ? second : first;
                for (T value : smaller) if (larger.contains(value)) return false;
                return true;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(areDisjoint(java.util.Set.of("A", "B"), java.util.Set.of("C", "D"))); }
}
