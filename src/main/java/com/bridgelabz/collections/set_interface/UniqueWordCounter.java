package com.bridgelabz.collections.set_interface;

/**
 * Count distinct words in a sentence without case sensitivity.
 * Ignore punctuation around words.
 */
public class UniqueWordCounter {
    // Count distinct words in a sentence without case sensitivity.
    static int count(String sentence) {
        java.util.Set<String> words = new java.util.HashSet<>();
                for (String word : sentence.toLowerCase(java.util.Locale.ROOT).split("[^\\p{L}]+")) if (!word.isBlank()) words.add(word);
                return words.size();
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(count("Java, sets; Java maps!")); }
}
