/**
 * Convert every word in a list to uppercase with a stream.
 * Demonstrates a reusable streamapi solution.
 */
package com.bridgelabz.streamapi;

public class WordUppercaseMapper {
    // Convert every word in a list to uppercase with a stream.
    static java.util.List<String> uppercaseWords(java.util.List<String> words) {
        return words.stream().map(word -> word.toUpperCase(java.util.Locale.ROOT)).toList();
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(uppercaseWords(java.util.List.of("stream", "api")));
    }
}
