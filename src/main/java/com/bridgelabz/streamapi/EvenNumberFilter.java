/**
 * Filter a list to retain only its even numbers.
 * Demonstrates a reusable streamapi solution.
 */
package com.bridgelabz.streamapi;

public class EvenNumberFilter {
    // Filter a list to retain only its even numbers.
    static java.util.List<Integer> evenNumbers(java.util.List<Integer> numbers) {
        return numbers.stream().filter(number -> number % 2 == 0).toList();
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(evenNumbers(java.util.List.of(1, 2, 3, 4, 5, 6)));
    }
}
