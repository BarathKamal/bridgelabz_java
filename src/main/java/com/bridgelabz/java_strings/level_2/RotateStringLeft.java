package com.bridgelabz.java_strings.level_2;

/**
 * Rotate a string left by a requested number of characters.
 * Normalize negative and oversized rotation amounts.
 */
public class RotateStringLeft {
    // Rotate a string left by a requested number of characters.
    public static String rotateLeft(String text, int distance) {
        if (text.isEmpty()) return text; int shift = Math.floorMod(distance, text.length());
                return text.substring(shift) + text.substring(0, shift);
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(rotateLeft("abcdef", 2));
    }
}
