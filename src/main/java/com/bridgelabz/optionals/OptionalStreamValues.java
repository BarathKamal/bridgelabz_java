/**
 * Collect only present optional values from a list.
 * Demonstrates a reusable optionals solution.
 */
package com.bridgelabz.optionals;

public class OptionalStreamValues {
    // Collect only present optional values from a list.
    static java.util.List<String> presentValues(java.util.List<java.util.Optional<String>> values) {
        return values.stream().flatMap(java.util.Optional::stream).toList();
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(presentValues(java.util.List.of(java.util.Optional.of("a"), java.util.Optional.empty(), java.util.Optional.of("b"))));
    }
}
