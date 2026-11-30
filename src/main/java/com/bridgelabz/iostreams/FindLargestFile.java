package com.bridgelabz.iostreams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Find the largest regular file directly inside a directory.
 * Return an empty optional when the directory has no files.
 */
public class FindLargestFile {
    // Return the direct child file with the greatest size in bytes.
    static Optional<Path> largestFile(Path directory) throws IOException {
        try (Stream<Path> entries = Files.list(directory)) {
            return entries.filter(Files::isRegularFile)
                    .max(Comparator.comparingLong(path -> {
                        try {
                            return Files.size(path);
                        } catch (IOException exception) {
                            throw new java.io.UncheckedIOException(exception);
                        }
                    }));
        }
    }

    // Demonstrate finding the larger of two temporary files.
    public static void main(String[] args) throws IOException {
        Path directory = Files.createTempDirectory("largest-file");
        Path small = directory.resolve("small.txt");
        Path large = directory.resolve("large.txt");
        try {
            Files.writeString(small, "tiny");
            Files.writeString(large, "this file is larger");
            System.out.println(largestFile(directory).map(Path::getFileName));
        } finally {
            Files.deleteIfExists(small);
            Files.deleteIfExists(large);
            Files.deleteIfExists(directory);
        }
    }
}
