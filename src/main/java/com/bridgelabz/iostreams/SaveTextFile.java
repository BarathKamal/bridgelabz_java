package com.bridgelabz.iostreams;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * Save a text value to a file using UTF-8 encoding.
 * Replace any existing file contents with the new text.
 */
public class SaveTextFile {
    // Write text to a file, replacing any existing contents.
    static void writeText(Path file, String text) throws IOException {
        Files.writeString(file, text, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    // Demonstrate saving text to a temporary file and reading it back.
    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("save-text", ".txt");
        try {
            writeText(file, "Hello, Java IO!");
            System.out.println(Files.readString(file, StandardCharsets.UTF_8));
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
