/**
 * Run several independent tasks in a fixed thread pool and collect their results.
 * Demonstrates a reusable multi threading solution.
 */
package com.bridgelabz.multi_threading;

public class ExecutorTaskResults {
    // Run several independent tasks in a fixed thread pool and collect their results.
    static java.util.List<Integer> calculate(java.util.List<java.util.concurrent.Callable<Integer>> tasks) {
        var pool = java.util.concurrent.Executors.newFixedThreadPool(Math.max(1, tasks.size()));
                try { var futures = pool.invokeAll(tasks); java.util.List<Integer> results = new java.util.ArrayList<>(); for (var future : futures) results.add(future.get()); return results; }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new IllegalStateException(e); }
                catch (java.util.concurrent.ExecutionException e) { throw new IllegalStateException(e.getCause()); }
                finally { pool.shutdown(); }
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(calculate(java.util.List.of(() -> 2 + 3, () -> 4 * 5)));
    }
}
