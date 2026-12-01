package com.bridgelabz.java_strings.level_2;

/**
 * Find the first character that appears exactly once.
 * Return an empty optional when every character repeats.
 */
public class FirstUniqueCharacter {
    // Find the first character that appears exactly once.
    public static java.util.Optional<Character> find(String text) {
        java.util.Map<Character, Integer> counts = new java.util.LinkedHashMap<>();
                for (char character : text.toCharArray()) counts.merge(character, 1, Integer::sum);
                for (java.util.Map.Entry<Character, Integer> entry : counts.entrySet()) if (entry.getValue() == 1) return java.util.Optional.of(entry.getKey());
                return java.util.Optional.empty();
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(find("swiss"));
    }
}
