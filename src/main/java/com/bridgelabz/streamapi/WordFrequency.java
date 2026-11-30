/**
 * Count how many times each word appears in a collection.
 * Demonstrates a reusable streamapi solution.
 */
package com.bridgelabz.streamapi;

public class WordFrequency {
    // Count how many times each word appears in a collection.
    static java.util.Map<String, Long> frequency(java.util.List<String> words) {
        return words.stream().collect(java.util.stream.Collectors.groupingBy(word -> word, java.util.stream.Collectors.counting()));
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(frequency(java.util.List.of("red", "blue", "red")));
    }
}
