package com.bridgelabz.iostreams;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Count the number of lines in a UTF-8 text file.
 * An empty file has zero lines in this exercise.
 */
public class CountFileLines {
    // Count the lines by streaming them through a buffered reader.
    static long countLines(Path file) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            return reader.lines().count();
        }
    }

    // Demonstrate counting lines in a temporary file.
    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("line-count", ".txt");
        try {
            Files.writeString(file, "one\ntwo\nthree\n", StandardCharsets.UTF_8);
            System.out.println(countLines(file));
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
