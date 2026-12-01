package com.bridgelabz.collections.set_interface;

/**
 * Return values that appear in exactly one of two sets.
 * Do not modify either input set.
 */
public class SymmetricDifference {
    // Return values that appear in exactly one of two sets.
    static <T> java.util.Set<T> symmetricDifference(java.util.Set<T> first, java.util.Set<T> second) {
        java.util.Set<T> result = new java.util.HashSet<>(first);
                for (T value : second) if (!result.add(value)) result.remove(value);
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(symmetricDifference(java.util.Set.of(1, 2, 3), java.util.Set.of(3, 4, 5))); }
}
