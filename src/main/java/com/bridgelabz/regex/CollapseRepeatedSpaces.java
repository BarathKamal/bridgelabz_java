package com.bridgelabz.regex;

/**
 * Replace each run of whitespace with one ordinary space.
 * Trim whitespace from both ends of the result.
 */
public class CollapseRepeatedSpaces {
    // Replace each run of whitespace with one ordinary space.
    public static String normalize(String text) {
        return text == null ? "" : text.trim().replaceAll("\\s+", " ");
    }

    // Demonstrate the regular-expression problem with a sample value.
    public static void main(String[] args) {
        System.out.println(normalize("  Java   streams \t are useful  "));
    }
}
