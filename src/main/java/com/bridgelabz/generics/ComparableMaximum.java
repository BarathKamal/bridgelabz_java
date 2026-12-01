package com.bridgelabz.generics;

/**
 * Find the greatest value from a collection of comparable values.
 * Return an empty optional when the input collection is empty.
 */
public class ComparableMaximum {
    // Return the greatest comparable value when one is present.
    static <T extends Comparable<? super T>> java.util.Optional<T> maximum(java.util.Collection<T> values) {
        return values.stream().max(T::compareTo);
    }

    // Run the generic maximum example.
    public static void main(String[] args) { System.out.println(maximum(java.util.List.of("pear", "apple", "plum"))); }
}
