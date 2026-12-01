package com.bridgelabz.collections.queue_interface;

/**
 * Return the maximum value for every consecutive window of size k.
 * Use a deque of indices to avoid scanning each window repeatedly.
 */
public class QueueWindowMaximum {
    // Return the maximum value for every consecutive window of size k.
    static java.util.List<Integer> maxima(int[] values, int k) {
        if (k <= 0 || k > values.length) throw new IllegalArgumentException("Invalid window size");
                java.util.Deque<Integer> indices = new java.util.ArrayDeque<>(); java.util.List<Integer> result = new java.util.ArrayList<>();
                for (int i = 0; i < values.length; i++) { while (!indices.isEmpty() && indices.peekFirst() <= i - k) indices.removeFirst(); while (!indices.isEmpty() && values[indices.peekLast()] <= values[i]) indices.removeLast(); indices.addLast(i); if (i >= k - 1) result.add(values[indices.peekFirst()]); }
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(maxima(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3)); }
}
