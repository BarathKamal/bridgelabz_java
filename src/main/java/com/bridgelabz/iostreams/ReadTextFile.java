package com.bridgelabz.iostreams;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Read all UTF-8 text from a file into one string.
 * Return an empty string when the file contains no characters.
 */
public class ReadTextFile {
    // Read a file's complete contents as UTF-8 text.
    static String readText(Path file) throws IOException {
        return Files.readString(file, StandardCharsets.UTF_8);
    }

    // Demonstrate reading text from a temporary file.
    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("read-text", ".txt");
        try {
            Files.writeString(file, "First line\nSecond line", StandardCharsets.UTF_8);
            System.out.println(readText(file));
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
