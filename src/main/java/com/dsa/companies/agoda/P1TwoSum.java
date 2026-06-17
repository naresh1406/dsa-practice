package com.dsa.companies.agoda;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================
 *  LC #1 — Two Sum                                         [EASY]
 * ============================================================
 * Given an array nums and integer target, return indices of two numbers
 * that add up to target. Each input has exactly one solution.
 * Cannot use the same element twice.
 *
 * Example:
 *  Input : nums=[2,7,11,15], target=9
 *  Output: [0,1]
 *
 * Constraints:
 *  2 <= nums.length <= 10^4
 *  -10^9 <= nums[i] <= 10^9
 *  -10^9 <= target <= 10^9
 *  Only one valid answer exists.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: For each element, we need target - nums[i].
 * Use a HashMap: as we scan, store {value → index}.
 * Check if complement (target - current) is already in the map.
 *
 * TRICK: "Look back" pattern — add element to map AFTER checking.
 * This naturally prevents using the same index twice.
 *
 * SORTED VARIANT: If sorted, use two pointers. But original indices
 * need remapping — use HashMap approach for unsorted arrays.
 * ============================================================
 */
public class P1TwoSum {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Try every pair.
    // Time : O(n²)  |  Space: O(1)
    public int[] twoSumBrute(int[] nums, int target) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) return new int[]{i, j};
            }
        }
        return new int[]{};
    }

    // ── APPROACH 2: Sort + Two Pointers (loses original indices) ──────
    // Time : O(n log n)  |  Space: O(n) (for index tracking)
    public int[] twoSumTwoPointers(int[] nums, int target) {
        int n = nums.length;
        int[][] indexed = new int[n][2];
        for (int i = 0; i < n; i++) { indexed[i][0] = nums[i]; indexed[i][1] = i; }
        Arrays.sort(indexed, (a, b) -> a[0] - b[0]);

        int left = 0, right = n - 1;
        while (left < right) {
            int sum = indexed[left][0] + indexed[right][0];
            if (sum == target) return new int[]{indexed[left][1], indexed[right][1]};
            else if (sum < target) left++;
            else right--;
        }
        return new int[]{};
    }

    // ── APPROACH 3: Optimal — HashMap One-Pass ────────────────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: Check for complement before adding to map → no self-use.
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>(); // value → index
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i); // Add AFTER checking → avoids using same index
        }
        return new int[]{};
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1TwoSum sol = new P1TwoSum();
        System.out.println(Arrays.toString(sol.twoSum(new int[]{2,7,11,15}, 9)));   // [0,1]
        System.out.println(Arrays.toString(sol.twoSum(new int[]{3,2,4}, 6)));       // [1,2]
        System.out.println(Arrays.toString(sol.twoSum(new int[]{3,3}, 6)));         // [0,1]
    }
}
