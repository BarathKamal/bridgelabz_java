package com.bridgelabz.iostreams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * Copy a file to a destination path and replace any existing copy.
 * Return the destination path after the copy succeeds.
 */
public class CopyTextFile {
    // Copy the source file, replacing a destination file if present.
    static Path copy(Path source, Path destination) throws IOException {
        return Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
    }

    // Demonstrate copying a temporary text file.
    public static void main(String[] args) throws IOException {
        Path source = Files.createTempFile("copy-source", ".txt");
        Path destination = Files.createTempFile("copy-target", ".txt");
        try {
            Files.writeString(source, "backup contents");
            copy(source, destination);
            System.out.println(Files.readString(destination));
        } finally {
            Files.deleteIfExists(source);
            Files.deleteIfExists(destination);
        }
    }
}
