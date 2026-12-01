package com.bridgelabz.java_strings.level_2;

/**
 * Encode consecutive repeated characters as a character and its run length.
 * Leave single-character runs with a count of one.
 */
public class RunLengthEncoder {
    // Encode consecutive repeated characters as a character and its run length.
    public static String encode(String text) {
        if (text.isEmpty()) return text; StringBuilder result = new StringBuilder(); int run = 1;
                for (int i = 1; i <= text.length(); i++) { if (i < text.length() && text.charAt(i) == text.charAt(i - 1)) run++; else { result.append(text.charAt(i - 1)).append(run); run = 1; } }
                return result.toString();
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(encode("aaabbc"));
    }
}
