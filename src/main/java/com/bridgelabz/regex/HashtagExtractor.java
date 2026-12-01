package com.bridgelabz.regex;

/**
 * Extract hashtag words from a line of social media text.
 * Return each hashtag without its leading hash mark.
 */
public class HashtagExtractor {
    // Extract hashtag words from a line of social media text.
    public static java.util.List<String> extract(String text) {
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("#([\\p{L}0-9_]+)").matcher(text);
                java.util.List<String> tags = new java.util.ArrayList<>();
                while (matcher.find()) tags.add(matcher.group(1));
                return tags;
    }

    // Demonstrate the regular-expression problem with a sample value.
    public static void main(String[] args) {
        System.out.println(extract("Learning #Java and #Regex today"));
    }
}
