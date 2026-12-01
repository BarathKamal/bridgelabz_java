package com.bridgelabz.java_strings.extras_1;

/**
 * Find the longest prefix shared by every string in a list.
 * Return an empty string when the list has no common starting characters.
 */
public class LongestCommonPrefix {
    // Find the longest prefix shared by every string in a list.
    public static String commonPrefix(java.util.List<String> words) {
        if (words.isEmpty()) return ""; String prefix = words.get(0);
                for (String word : words) while (!word.startsWith(prefix)) { if (prefix.isEmpty()) return ""; prefix = prefix.substring(0, prefix.length() - 1); }
                return prefix;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(commonPrefix(java.util.List.of("interview", "internet", "internal")));
    }
}
