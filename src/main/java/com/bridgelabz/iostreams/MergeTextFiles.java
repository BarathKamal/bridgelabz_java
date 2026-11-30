package com.bridgelabz.iostreams;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

/**
 * Merge the lines from several text files into one output file.
 * Keep the original file order and separate lines with newlines.
 */
public class MergeTextFiles {
    // Write all source lines to the destination in the given file order.
    static void merge(List<Path> sources, Path destination) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(destination, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            for (Path source : sources) {
                for (String line : Files.readAllLines(source, StandardCharsets.UTF_8)) {
                    writer.write(line);
                    writer.newLine();
                }
            }
        }
    }

    // Demonstrate merging two small temporary text files.
    public static void main(String[] args) throws IOException {
        Path first = Files.createTempFile("merge-first", ".txt");
        Path second = Files.createTempFile("merge-second", ".txt");
        Path output = Files.createTempFile("merge-output", ".txt");
        try {
            Files.writeString(first, "alpha\nbeta");
            Files.writeString(second, "gamma");
            merge(List.of(first, second), output);
            System.out.println(Files.readString(output));
        } finally {
            Files.deleteIfExists(first);
            Files.deleteIfExists(second);
            Files.deleteIfExists(output);
        }
    }
}
