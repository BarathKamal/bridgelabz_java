package com.bridgelabz.dsa_hashmap;

import java.util.HashMap;
import java.util.Map;

/**
 * Count contiguous subarrays whose values add up to a target sum.
 * Use prefix sums so negative values are supported.
 */
// Time Complexity: O(n) average, where n is the array length.
// Space Complexity: O(n) for stored prefix-sum frequencies.
public class CountSubarraysWithSum {
    // Count matching ranges by looking up earlier complementary prefix sums.
    public static int count(int[] values, int target) {
        Map<Long, Integer> prefixCounts = new HashMap<>();
        prefixCounts.put(0L, 1);
        long prefixSum = 0;
        int result = 0;
        for (int value : values) {
            prefixSum += value;
            result += prefixCounts.getOrDefault(prefixSum - target, 0);
            prefixCounts.merge(prefixSum, 1, Integer::sum);
        }
        return result;
    }

    // Demonstrate counting subarrays that match a target sum.
    public static void main(String[] args) {
        System.out.println(count(new int[] {1, 1, 1}, 2));
    }
}
