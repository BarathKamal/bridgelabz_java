/**
 * Wait for a set of worker tasks to finish with a countdown latch.
 * Demonstrates a reusable multi threading solution.
 */
package com.bridgelabz.multi_threading;

public class CountdownCompletion {
    // Wait for a set of worker tasks to finish with a countdown latch.
    static boolean awaitWorkers(int workerCount, long timeout, java.util.concurrent.TimeUnit unit) throws InterruptedException {
        var latch = new java.util.concurrent.CountDownLatch(workerCount);
                for (int i = 0; i < workerCount; i++) new Thread(latch::countDown).start();
                return latch.await(timeout, unit);
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) throws InterruptedException {
        System.out.println(awaitWorkers(3, 1, java.util.concurrent.TimeUnit.SECONDS));
    }
}
