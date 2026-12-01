package com.bridgelabz.collections.queue_interface;

/**
 * Interleave the first and second halves of an even-length queue.
 * Keep each half in its original order.
 */
public class InterleaveQueueHalves {
    // Interleave the first and second halves of an even-length queue.
    static java.util.Queue<Integer> interleaveHalves(java.util.Queue<Integer> queue) {
        if (queue.size() % 2 != 0) throw new IllegalArgumentException("Queue size must be even");
                int half = queue.size() / 2; java.util.Queue<Integer> first = new java.util.ArrayDeque<>();
                for (int i = 0; i < half; i++) first.add(queue.remove());
                while (!first.isEmpty()) { queue.add(first.remove()); queue.add(queue.remove()); }
                return queue;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(interleaveHalves(new java.util.ArrayDeque<>(java.util.List.of(1, 2, 3, 4, 5, 6)))); }
}
