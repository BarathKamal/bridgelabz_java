/**
 * Coordinate two threads so they print numbers in alternating parity order.
 * Demonstrates a reusable multi threading solution.
 */
package com.bridgelabz.multi_threading;

public class EvenOddPrinter {
    // Coordinate two threads so they print numbers in alternating parity order.
    static java.util.List<Integer> evenOddSequence(int limit) {
        java.util.List<Integer> result = java.util.Collections.synchronizedList(new java.util.ArrayList<>());
                Object lock = new Object();
                Thread even = new Thread(() -> { for (int n = 0; n <= limit; n += 2) synchronized (lock) { result.add(n); lock.notifyAll(); if (n + 1 <= limit) try { lock.wait(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); return; } } });
                Thread odd = new Thread(() -> { for (int n = 1; n <= limit; n += 2) synchronized (lock) { result.add(n); lock.notifyAll(); if (n + 1 <= limit) try { lock.wait(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); return; } } });
                even.start(); odd.start();
                try { even.join(); odd.join(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new IllegalStateException(e); }
                java.util.Collections.sort(result);
                return result;
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(evenOddSequence(10));
    }
}
