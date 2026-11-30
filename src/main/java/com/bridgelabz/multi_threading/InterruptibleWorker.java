/**
 * Stop a background worker by interrupting its sleep loop.
 * Demonstrates a reusable multi threading solution.
 */
package com.bridgelabz.multi_threading;

public class InterruptibleWorker {
    // Stop a background worker by interrupting its sleep loop.
    static Thread startAndStopWorker(long runMillis) throws InterruptedException {
        Thread worker = new Thread(() -> { try { while (!Thread.currentThread().isInterrupted()) Thread.sleep(20); } catch (InterruptedException e) { Thread.currentThread().interrupt(); } });
                worker.start();
                Thread.sleep(runMillis);
                worker.interrupt();
                worker.join();
                return worker;
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) throws InterruptedException {
        System.out.println(startAndStopWorker(50));
    }
}
