package com.bridgelabz.java_strings.level_2;

/**
 * Reverse the order of words in a sentence.
 * Trim the input and use one space between output words.
 */
public class ReverseWordOrder {
    // Reverse the order of words in a sentence.
    public static String reverseWords(String sentence) {
        String trimmed = sentence.trim(); if (trimmed.isEmpty()) return ""; String[] words = trimmed.split("\\s+"); StringBuilder result = new StringBuilder();
                for (int i = words.length - 1; i >= 0; i--) { if (result.length() > 0) result.append(' '); result.append(words[i]); }
                return result.toString();
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(reverseWords("Java streams are useful"));
    }
}
