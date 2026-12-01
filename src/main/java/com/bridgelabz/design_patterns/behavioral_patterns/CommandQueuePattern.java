package com.bridgelabz.design_patterns.behavioral_patterns;

/**
 * Execute queued commands in their original order.
 * Return the result reported by each command after execution.
 */
public class CommandQueuePattern {
    // Execute queued commands in their original order.
    public static java.util.List<String> execute(java.util.Queue<java.util.function.Supplier<String>> commands) {
        java.util.List<String> results = new java.util.ArrayList<>();
                while (!commands.isEmpty()) results.add(commands.remove().get());
                return results;
    }

    // Run an example of this problem and display its result.
    public static void main(String[] args) {
        System.out.println(execute(new java.util.ArrayDeque<>(java.util.List.of(() -> "saved", () -> "notified"))));
    }
}
