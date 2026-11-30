/**
 * Apply a function to each string and return the transformed values.
 * Demonstrates a reusable functional interface solution.
 */
package com.bridgelabz.functional_interface;

public class StringMapper {
    // Apply a function to each string and return the transformed values.
    static java.util.List<String> mapStrings(java.util.List<String> values, java.util.function.Function<String, String> mapper) {
        return values.stream().map(mapper).toList();
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(mapStrings(java.util.List.of("java", "code"), String::toUpperCase));
    }
}
