package com.bridgelabz.java_strings.extras_1;

/**
 * Count words in a sentence without regard to letter case.
 * Ignore punctuation and preserve the first-seen word order.
 */
public class WordFrequencyCounter {
    // Count words in a sentence without regard to letter case.
    public static java.util.Map<String, Integer> countWords(String sentence) {
        java.util.Map<String, Integer> counts = new java.util.LinkedHashMap<>();
                for (String word : sentence.toLowerCase(java.util.Locale.ROOT).split("[^\\p{L}0-9]+")) if (!word.isBlank()) counts.merge(word, 1, Integer::sum);
                return counts;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(countWords("Java is useful; Java is popular!"));
    }
}
