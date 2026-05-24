package com.dsa.problems.arrays;

import java.util.HashMap;

/**
 * ============================================================
 *  LC #1 — Two Sum                                  [EASY]
 * ============================================================
 * Given an array of integers and a target, return indices of
 * the two numbers that add up to target.
 *
 * Example: nums=[2,7,11,15], target=9 → [0,1]
 * ============================================================
 */
public class TwoSum {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Try every pair of elements.
    // Time: O(n²)  |  Space: O(1)
    public int[] twoSumBrute(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target)
                    return new int[]{i, j};
            }
        }
        return new int[]{};
    }

    // ── Approach 2: Optimal — HashMap (One Pass) ─────────────────────
    // For each number, check if its complement is already in the map.
    // Time: O(n)  |  Space: O(n)
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>(); // value → index
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement))
                return new int[]{map.get(complement), i};
            map.put(nums[i], i);
        }
        return new int[]{};
    }
}
