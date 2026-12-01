package com.bridgelabz.collections.queue_interface;

/**
 * Find the last remaining person in a circular counting game.
 * Count k people at a time and remove each kth person.
 */
public class JosephusQueueWinner {
    // Find the last remaining person in a circular counting game.
    static int winner(int people, int k) {
        if (people <= 0 || k <= 0) throw new IllegalArgumentException("Inputs must be positive");
                java.util.Queue<Integer> queue = new java.util.ArrayDeque<>(); for (int i = 1; i <= people; i++) queue.add(i);
                while (queue.size() > 1) { for (int i = 1; i < k; i++) queue.add(queue.remove()); queue.remove(); }
                return queue.remove();
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(winner(7, 3)); }
}
