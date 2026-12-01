package com.bridgelabz.collections.queue_interface;

/**
 * Return the first non-repeating character after each incoming character.
 * Use a queue to keep candidates in arrival order.
 */
public class FirstUniqueInStream {
    // Return the first non-repeating character after each incoming character.
    static java.util.List<Character> firstUnique(String stream) {
        java.util.Map<Character, Integer> counts = new java.util.HashMap<>(); java.util.Queue<Character> candidates = new java.util.ArrayDeque<>(); java.util.List<Character> result = new java.util.ArrayList<>();
                for (char ch : stream.toCharArray()) { counts.merge(ch, 1, Integer::sum); candidates.add(ch); while (!candidates.isEmpty() && counts.get(candidates.peek()) > 1) candidates.remove(); result.add(candidates.isEmpty() ? null : candidates.peek()); }
                return result;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(firstUnique("aabc")); }
}
