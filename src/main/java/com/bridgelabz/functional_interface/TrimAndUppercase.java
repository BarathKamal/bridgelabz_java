/**
 * Compose string cleanup with uppercase conversion.
 * Demonstrates a reusable functional interface solution.
 */
package com.bridgelabz.functional_interface;

public class TrimAndUppercase {
    // Compose string cleanup with uppercase conversion.
    static String normalize(String text) {
        return text == null ? "" : text.trim().toUpperCase(java.util.Locale.ROOT);
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(normalize("  java  "));
    }
}
