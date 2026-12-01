package com.bridgelabz.design_patterns.structural_patterns;

/**
 * Calculate total file size from direct files and child-directory sizes.
 * Use one aggregate operation for both individual files and directories.
 */
public class DirectoryCompositePattern {
    // Calculate total file size from direct files and child-directory sizes.
    public static long totalSize(java.util.List<Long> files, java.util.List<Long> childDirectories) {
        long total = 0; for (long size : files) { if (size < 0) throw new IllegalArgumentException("File size cannot be negative"); total += size; }
                for (long size : childDirectories) { if (size < 0) throw new IllegalArgumentException("Directory size cannot be negative"); total += size; }
                return total;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(totalSize(java.util.List.of(10L, 20L), java.util.List.of(35L, 5L)));
    }
}
