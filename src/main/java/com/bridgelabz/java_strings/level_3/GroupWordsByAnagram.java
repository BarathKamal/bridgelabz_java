package com.bridgelabz.java_strings.level_3;

/**
 * Group words whose letters have the same sorted arrangement.
 * Preserve the order of words and groups as first encountered.
 */
public class GroupWordsByAnagram {
    // Group words whose letters have the same sorted arrangement.
    public static java.util.List<java.util.List<String>> group(String[] words) {
        java.util.Map<String, java.util.List<String>> groups = new java.util.LinkedHashMap<>();
                for (String word : words) { char[] keyChars = word.toLowerCase(java.util.Locale.ROOT).toCharArray(); java.util.Arrays.sort(keyChars); groups.computeIfAbsent(new String(keyChars), ignored -> new java.util.ArrayList<>()).add(word); }
                return new java.util.ArrayList<>(groups.values());
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(group(new String[] {"eat", "tea", "tan", "ate", "nat", "bat"}));
    }
}
