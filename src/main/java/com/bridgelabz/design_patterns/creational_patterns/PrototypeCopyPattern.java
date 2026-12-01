package com.bridgelabz.design_patterns.creational_patterns;

/**
 * Create a mutable copy of an existing list-based prototype.
 * Changes to the returned list must not change the prototype.
 */
public class PrototypeCopyPattern {
    // Create a mutable copy of an existing list-based prototype.
    public static java.util.List<String> copy(java.util.List<String> prototype) {
        return new java.util.ArrayList<>(prototype);
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(copy(java.util.List.of("header", "body", "footer")));
    }
}
