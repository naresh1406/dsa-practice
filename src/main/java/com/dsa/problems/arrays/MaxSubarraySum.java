package com.dsa.problems.arrays;

/**
 * ============================================================
 *  LC #53 — Maximum Subarray                        [MEDIUM]
 * ============================================================
 * Find the contiguous subarray with the largest sum.
 *
 * Example: [-2,1,-3,4,-1,2,1,-5,4] → 6  ([4,-1,2,1])
 * ============================================================
 */
public class MaxSubarraySum {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Try every subarray, compute its sum.
    // Time: O(n²)  |  Space: O(1)
    public int maxSubArrayBrute(int[] nums) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                max = Math.max(max, sum);
            }
        }
        return max;
    }

    // ── Approach 2: Optimal — Kadane's Algorithm ─────────────────────
    // At each index, either extend the running subarray or start fresh.
    //   currentSum = max(nums[i], currentSum + nums[i])
    // Time: O(n)  |  Space: O(1)
    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum     = nums[0];
        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum     = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }
}
