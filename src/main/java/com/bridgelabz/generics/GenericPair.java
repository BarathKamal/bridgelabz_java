package com.bridgelabz.generics;

/**
 * Store and return two values of possibly different types.
 * Use type parameters so callers retain the original value types.
 */
public class GenericPair {
    // Create a readable label from a typed pair.
    static final class Pair<A, B> { private final A first; private final B second;
        // Create an immutable pair of values.
        Pair(A first, B second) { this.first = first; this.second = second; }
        // Return the first value in the pair.
        A first() { return first; }
        // Return the second value in the pair.
        B second() { return second; }
    }
    // Format the paired name and score as a readable sentence.
    static String describe(Pair<String, Integer> pair) {
        return pair.first() + " has score " + pair.second();
    }

    // Create, swap, and describe one generic pair.
    public static void main(String[] args) { System.out.println(describe(new Pair<>("Asha", 95))); }
}
