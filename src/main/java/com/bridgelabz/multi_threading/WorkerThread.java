/**
 * Start a thread that prints a supplied worker message.
 * Demonstrates a reusable multi threading solution.
 */
package com.bridgelabz.multi_threading;

public class WorkerThread {
    // Start a thread that prints a supplied worker message.
    static Thread startWorker(String message) {
        Thread worker = new Thread(() -> System.out.println(message));
                worker.start();
                return worker;
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(startWorker("Worker running"));
    }
}
