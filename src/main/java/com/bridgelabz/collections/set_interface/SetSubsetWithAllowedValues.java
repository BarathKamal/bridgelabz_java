package com.bridgelabz.collections.set_interface;

/**
 * Check whether every requested value belongs to an allowed set.
 * Use set membership to handle repeated requests efficiently.
 */
public class SetSubsetWithAllowedValues {
    // Check whether every requested value belongs to an allowed set.
    static <T> boolean containsAll(java.util.Set<T> allowed, java.util.List<T> requested) {
        return allowed.containsAll(requested);
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(containsAll(java.util.Set.of("read", "write", "delete"), java.util.List.of("read", "write"))); }
}
