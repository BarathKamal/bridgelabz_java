package com.bridgelabz.collections.queue_interface;

/**
 * Simulate a round-robin service queue for a fixed number of turns.
 * Move each served item to the back until its work is complete.
 */
public class QueueRoundRobin {
    // Simulate a round-robin service queue for a fixed number of turns.
    static java.util.List<String> run(java.util.Map<String, Integer> work, int quantum) {
        if (quantum <= 0) throw new IllegalArgumentException("Quantum must be positive");
                java.util.Queue<String> queue = new java.util.ArrayDeque<>(work.keySet()); java.util.Map<String, Integer> remaining = new java.util.HashMap<>(work); java.util.List<String> completed = new java.util.ArrayList<>();
                while (!queue.isEmpty()) { String task = queue.remove(); int left = remaining.get(task) - quantum; if (left <= 0) completed.add(task); else { remaining.put(task, left); queue.add(task); } }
                return completed;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(run(java.util.Map.of("compile", 5, "test", 2, "package", 4), 2)); }
}
