package com.dsa.problems.dp;

/**
 * ============================================================
 *  LC #213 — House Robber II                        [MEDIUM]
 * ============================================================
 * Houses are in a circle (first and last are adjacent).
 * Cannot rob adjacent houses. Maximize amount.
 *
 * Example: [2,3,2] → 3  |  [1,2,3,1] → 4
 *
 * Key insight: Run House Robber I twice:
 *   1. On nums[0..n-2] (exclude last house)
 *   2. On nums[1..n-1] (exclude first house)
 *   Answer = max of both.
 * ============================================================
 */
public class HouseRobberII {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Try all subsets that don't include adjacent OR circular adjacent.
    // Time: O(2^n)  — impractical

    // ── Approach 2: Optimal — Run Rob I twice ────────────────────────
    // Time: O(n)  |  Space: O(1)
    public int rob(int[] nums) {
        if (nums.length == 1) return nums[0];
        return Math.max(
            robRange(nums, 0, nums.length - 2),
            robRange(nums, 1, nums.length - 1)
        );
    }

    private int robRange(int[] nums, int start, int end) {
        int rob1 = 0, rob2 = 0;
        for (int i = start; i <= end; i++) {
            int temp = Math.max(nums[i] + rob1, rob2);
            rob1 = rob2; rob2 = temp;
        }
        return rob2;
    }
}
