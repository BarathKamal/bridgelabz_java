package com.bridgelabz.iostreams;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * Append one entry to the end of a UTF-8 log file.
 * Create the file when it does not already exist.
 */
public class AppendLogEntry {
    // Append an entry followed by a platform-independent line break.
    static void append(Path file, String entry) throws IOException {
        Files.writeString(file, entry + System.lineSeparator(), StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    // Demonstrate appending two entries to a temporary log file.
    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("append-log", ".txt");
        try {
            append(file, "Application started");
            append(file, "User signed in");
            System.out.println(Files.readString(file, StandardCharsets.UTF_8));
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
