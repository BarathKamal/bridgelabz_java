/**
 * Run a task represented by a standard Runnable functional interface.
 * Demonstrates a reusable functional interface solution.
 */
package com.bridgelabz.functional_interface;

public class TaskRunner {
    // Run a task represented by a standard Runnable functional interface.
    static void runTask(Runnable task) {
        task.run();
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        runTask(() -> System.out.println("Task completed"));
    }
}
