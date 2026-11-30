/**
 * Classify an integer with a reusable custom functional interface.
 * Demonstrates a reusable functional interface solution.
 */
package com.bridgelabz.functional_interface;

public class NumberClassifier {
    // Classify an integer with a reusable custom functional interface.
    static String classify(int value) {
        java.util.function.Predicate<Integer> isEven = number -> number % 2 == 0;
        return isEven.test(value) ? "even" : "odd";
    }

    // Run a small example of this problem's solution.
    public static void main(String[] args) {
        System.out.println(classify(8));
    }
}
