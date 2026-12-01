package com.bridgelabz.collections.queue_interface;

/**
 * Reverse the first k values in a queue in place.
 * Keep the remaining values in their original order.
 */
public class ReverseFirstKQueueItems {
    // Reverse the first k values in a queue in place.
    static java.util.Queue<Integer> reverseFirstK(java.util.Queue<Integer> queue, int k) {
        if (k < 0 || k > queue.size()) throw new IllegalArgumentException("Invalid k");
                java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();
                for (int i = 0; i < k; i++) stack.push(queue.remove());
                while (!stack.isEmpty()) queue.add(stack.pop());
                for (int i = 0; i < queue.size() - k; i++) queue.add(queue.remove());
                return queue;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(reverseFirstK(new java.util.ArrayDeque<>(java.util.List.of(1, 2, 3, 4, 5)), 3)); }
}
