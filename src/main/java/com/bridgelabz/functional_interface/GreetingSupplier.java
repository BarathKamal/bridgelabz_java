/**
 * Create a greeting lazily from a supplied name.
 * Demonstrates a reusable functional interface solution.
 */
package com.bridgelabz.functional_interface;

public class GreetingSupplier {
    // Create a greeting lazily from a supplied name.
    static String greet(java.util.function.Supplier<String> nameSupplier) {
        String name = nameSupplier.get();
                return "Hello, " + (name == null || name.isBlank() ? "Guest" : name) + "!";
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(greet(() -> "Asha"));
    }
}
