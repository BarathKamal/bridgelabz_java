/**
 * Safely increment and read a shared counter across threads.
 * Demonstrates a reusable multi threading solution.
 */
package com.bridgelabz.multi_threading;

public class SynchronizedCounter {
    // Safely increment and read a shared counter across threads.
    static final class Counter { private int value; // Shared count protected by synchronized methods.
        // Increment the shared count safely.
        synchronized void increment() { value++; }
        // Return the shared count safely.
        synchronized int value() { return value; }
    }
    // Run concurrent increments and return the final synchronized count.
    static int countInParallel(int workers, int increments) {
        Counter counter = new Counter();
                java.util.List<Thread> threads = new java.util.ArrayList<>();
                for (int i = 0; i < workers; i++) { Thread t = new Thread(() -> { for (int j = 0; j < increments; j++) counter.increment(); }); threads.add(t); t.start(); }
                for (Thread t : threads) { try { t.join(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new IllegalStateException(e); } }
                return counter.value();
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(countInParallel(4, 1000));
    }
}
