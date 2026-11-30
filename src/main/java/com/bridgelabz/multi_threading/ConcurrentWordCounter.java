/**
 * Count words from several inputs using a concurrent map.
 * Demonstrates a reusable multi threading solution.
 */
package com.bridgelabz.multi_threading;

public class ConcurrentWordCounter {
    // Count words from several inputs using a concurrent map.
    static java.util.Map<String, Integer> countWords(java.util.List<String> lines) {
        var counts = new java.util.concurrent.ConcurrentHashMap<String, Integer>();
                var threads = new java.util.ArrayList<Thread>();
                for (String line : lines) { Thread t = new Thread(() -> { for (String word : line.toLowerCase(java.util.Locale.ROOT).split("\\W+")) if (!word.isBlank()) counts.merge(word, 1, Integer::sum); }); threads.add(t); t.start(); }
                for (Thread t : threads) try { t.join(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new IllegalStateException(e); }
                return counts;
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(countWords(java.util.List.of("java is fun", "java is useful")));
    }
}
