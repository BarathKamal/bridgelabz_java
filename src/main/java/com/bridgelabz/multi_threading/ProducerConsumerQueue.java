/**
 * Pass produced integers safely to a consumer using a blocking queue.
 * Demonstrates a reusable multi threading solution.
 */
package com.bridgelabz.multi_threading;

public class ProducerConsumerQueue {
    // Pass produced integers safely to a consumer using a blocking queue.
    static java.util.List<Integer> consumeProduced(int count) throws InterruptedException {
        var queue = new java.util.concurrent.ArrayBlockingQueue<Integer>(Math.max(1, count));
                Thread producer = new Thread(() -> { for (int i = 1; i <= count; i++) try { queue.put(i); } catch (InterruptedException e) { Thread.currentThread().interrupt(); return; } });
                producer.start();
                java.util.List<Integer> items = new java.util.ArrayList<>();
                for (int i = 0; i < count; i++) items.add(queue.take());
                producer.join();
                return items;
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) throws InterruptedException {
        System.out.println(consumeProduced(5));
    }
}
