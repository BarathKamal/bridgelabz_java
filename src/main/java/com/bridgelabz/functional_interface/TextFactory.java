/**
 * Create a text value through a supplier and validate the result.
 * Demonstrates a reusable functional interface solution.
 */
package com.bridgelabz.functional_interface;

public class TextFactory {
    // Create a text value through a supplier and validate the result.
    static String createText(java.util.function.Supplier<String> factory) {
        String text = factory.get();
                if (text == null) throw new IllegalArgumentException("Factory returned null");
                return text;
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(createText(() -> new String("created")));
    }
}
