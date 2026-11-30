/**
 * Return a supplied name or a default when the value is absent.
 * Demonstrates a reusable optionals solution.
 */
package com.bridgelabz.optionals;

public class OptionalDefaultName {
    // Return a supplied name or a default when the value is absent.
    static String displayName(java.util.Optional<String> name) {
        return name.orElse("Guest");
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(displayName(java.util.Optional.empty()));
    }
}
