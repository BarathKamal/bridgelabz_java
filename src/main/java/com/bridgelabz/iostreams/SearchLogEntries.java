package com.bridgelabz.iostreams;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

/**
 * Find log lines that contain a requested phrase without case sensitivity.
 * Return matching lines in their original order.
 */
public class SearchLogEntries {
    // Select log lines that contain the phrase, ignoring letter case.
    static List<String> search(Path logFile, String phrase) throws IOException {
        String query = phrase.toLowerCase(Locale.ROOT);
        return Files.readAllLines(logFile, StandardCharsets.UTF_8).stream()
                .filter(line -> line.toLowerCase(Locale.ROOT).contains(query))
                .toList();
    }

    // Demonstrate finding matching entries in a temporary log.
    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("search-log", ".txt");
        try {
            Files.writeString(file, "INFO service ready\nERROR disk full\nINFO retrying");
            System.out.println(search(file, "error"));
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
