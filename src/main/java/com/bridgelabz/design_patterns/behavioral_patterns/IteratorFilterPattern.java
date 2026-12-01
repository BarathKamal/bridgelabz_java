package com.bridgelabz.design_patterns.behavioral_patterns;

/**
 * Use an iterator to collect values that satisfy a condition.
 * Do not require indexed access to the input collection.
 */
public class IteratorFilterPattern {
    // Use an iterator to collect values that satisfy a condition.
    public static <T> java.util.List<T> collect(java.lang.Iterable<T> values, java.util.function.Predicate<T> condition) {
        java.util.List<T> result = new java.util.ArrayList<>(); java.util.Iterator<T> iterator = values.iterator();
                while (iterator.hasNext()) { T value = iterator.next(); if (condition.test(value)) result.add(value); }
                return result;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(collect(java.util.List.of(1, 2, 3, 4, 5), value -> value % 2 == 1));
    }
}
