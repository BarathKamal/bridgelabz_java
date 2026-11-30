package com.bridgelabz.iostreams;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Count how often each word appears in a UTF-8 text file.
 * Treat words case-insensitively and ignore punctuation.
 */
public class WordFrequencyFromFile {
    // Read the file and return lowercase word counts.
    static Map<String, Integer> countWords(Path file) throws IOException {
        Map<String, Integer> counts = new HashMap<>();
        String text = Files.readString(file, StandardCharsets.UTF_8).toLowerCase(Locale.ROOT);
        for (String word : text.split("[^\\p{L}\\p{N}]+")) {
            if (!word.isBlank()) counts.merge(word, 1, Integer::sum);
        }
        return counts;
    }

    // Demonstrate counting repeated words in a temporary file.
    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("word-count", ".txt");
        try {
            Files.writeString(file, "Java streams; Java files.");
            System.out.println(countWords(file));
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
