package com.bridgelabz.collections.queue_interface;

/**
 * Check whether a queue of characters reads the same in both directions.
 * Leave the input queue unchanged after checking it.
 */
public class QueuePalindrome {
    // Check whether a queue of characters reads the same in both directions.
    static boolean isPalindrome(java.util.Queue<Character> queue) {
        java.util.List<Character> values = new java.util.ArrayList<>(queue);
                for (int left = 0, right = values.size() - 1; left < right; left++, right--) if (!values.get(left).equals(values.get(right))) return false;
                return true;
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(isPalindrome(new java.util.ArrayDeque<>(java.util.List.of('r', 'a', 'd', 'a', 'r')))); }
}
