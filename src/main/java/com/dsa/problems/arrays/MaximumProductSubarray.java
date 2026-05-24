package com.dsa.problems.arrays;

/**
 * ============================================================
 *  LC #152 — Maximum Product Subarray               [MEDIUM]
 * ============================================================
 * Find the subarray with the largest product.
 *
 * Example: [2,3,-2,4] → 6 ([2,3])  |  [-2,0,-1] → 0
 * ============================================================
 */
public class MaximumProductSubarray {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Try every subarray and compute its product.
    // Time: O(n²)  |  Space: O(1)
    public int maxProductBrute(int[] nums) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int prod = 1;
            for (int j = i; j < nums.length; j++) {
                prod *= nums[j];
                max = Math.max(max, prod);
            }
        }
        return max;
    }

    // ── Approach 2: Optimal — Track max & min ────────────────────────
    // A negative number flips max↔min. Track both.
    //   curMax = max(nums[i], curMax*nums[i], curMin*nums[i])
    //   curMin = min(nums[i], curMax*nums[i], curMin*nums[i])
    // Time: O(n)  |  Space: O(1)
    public int maxProduct(int[] nums) {
        int max = nums[0], curMax = nums[0], curMin = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int temp = curMax;
            curMax = Math.max(nums[i], Math.max(curMax * nums[i], curMin * nums[i]));
            curMin = Math.min(nums[i], Math.min(temp   * nums[i], curMin * nums[i]));
            max = Math.max(max, curMax);
        }
        return max;
    }
}
