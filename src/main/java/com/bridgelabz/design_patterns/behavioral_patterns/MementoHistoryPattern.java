package com.bridgelabz.design_patterns.behavioral_patterns;

/**
 * Save a sequence of editor states and restore a chosen snapshot.
 * Reject snapshot indices outside the saved history.
 */
public class MementoHistoryPattern {
    // Save a sequence of editor states and restore a chosen snapshot.
    public static String restore(java.util.List<String> snapshots, int index) {
        if (index < 0 || index >= snapshots.size()) throw new IndexOutOfBoundsException("Unknown snapshot"); return snapshots.get(index);
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(restore(java.util.List.of("draft", "review", "published"), 0));
    }
}
