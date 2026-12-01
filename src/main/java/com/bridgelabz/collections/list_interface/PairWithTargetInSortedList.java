package com.bridgelabz.collections.list_interface;

/**
 * Find two values in a sorted list whose sum matches a target.
 * Return an empty list if no such pair exists.
 */
public class PairWithTargetInSortedList {
    // Find two values in a sorted list whose sum matches a target.
    static java.util.List<Integer> findPair(java.util.List<Integer> values, int target) {
        int left = 0, right = values.size() - 1;
                while (left < right) { int sum = values.get(left) + values.get(right); if (sum == target) return java.util.List.of(values.get(left), values.get(right)); if (sum < target) left++; else right--; }
                return java.util.List.of();
    }

    // Run the example for this problem.
    public static void main(String[] args) { System.out.println(findPair(java.util.List.of(1, 2, 4, 7, 11), 9)); }
}
