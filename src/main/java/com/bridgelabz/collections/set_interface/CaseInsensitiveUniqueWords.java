package com.bridgelabz.collections.set_interface;

/**
 * Deduplicate words while ignoring case and preserving first spelling.
 * Return words in their first-seen order.
 */
public class CaseInsensitiveUniqueWords {
    // Deduplicate words while ignoring case and preserving first spelling.
    static java.util.List<String> uniqueWords(java.util.List<String> words) {
        java.util.Set<String> seen = new java.util.HashSet<>(); java.util.List<String> result = new java.util.ArrayList<>();
                for (String word : words) if (seen.add(word.toLowerCase(java.util.Locale.ROOT))) result.add(word);
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(uniqueWords(java.util.List.of("Java", "maps", "JAVA", "Sets"))); }
}
