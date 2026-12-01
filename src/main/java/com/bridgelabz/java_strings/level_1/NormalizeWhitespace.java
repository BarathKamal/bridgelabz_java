package com.bridgelabz.java_strings.level_1;

/**
 * Replace every whitespace run with one space and trim the result.
 * Return an empty string when the input is null.
 */
public class NormalizeWhitespace {
    // Replace every whitespace run with one space and trim the result.
    public static String normalize(String text) {
        return text == null ? "" : text.trim().replaceAll("\\s+", " ");
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(normalize("  Java   is\n readable  "));
    }
}
