/**
 * Find the longest word in a collection, if one exists.
 * Demonstrates a reusable streamapi solution.
 */
package com.bridgelabz.streamapi;

public class LongestWord {
    // Find the longest word in a collection, if one exists.
    static java.util.Optional<String> longestWord(java.util.List<String> words) {
        return words.stream().max(java.util.Comparator.comparingInt(String::length));
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(longestWord(java.util.List.of("map", "filter", "collect")));
    }
}
