package com.dsa.problems.dp;

/**
 * ============================================================
 *  LC #198 — House Robber                           [MEDIUM]
 * ============================================================
 * You cannot rob two adjacent houses. Maximize the amount robbed.
 *
 * Example: [1,2,3,1] → 4  |  [2,7,9,3,1] → 12
 * ============================================================
 */
public class HouseRobber {

    // ── Approach 1: Brute Force — Recursion ──────────────────────────
    // At each house: rob it or skip it.
    // Time: O(2^n)  |  Space: O(n) stack
    public int robBrute(int[] nums, int i) {
        if (i >= nums.length) return 0;
        return Math.max(
            nums[i] + robBrute(nums, i + 2), // rob current house
            robBrute(nums, i + 1)             // skip current house
        );
    }

    // ── Approach 2: Better — Top-Down DP ─────────────────────────────
    // Time: O(n)  |  Space: O(n)
    public int robMemo(int[] nums) {
        int[] memo = new int[nums.length];
        java.util.Arrays.fill(memo, -1);
        return robHelper(nums, 0, memo);
    }
    private int robHelper(int[] nums, int i, int[] memo) {
        if (i >= nums.length) return 0;
        if (memo[i] != -1) return memo[i];
        return memo[i] = Math.max(nums[i] + robHelper(nums, i + 2, memo), robHelper(nums, i + 1, memo));
    }

    // ── Approach 3: Better — Bottom-Up DP Array ──────────────────────
    // dp[i] = max rob from house i to end.
    // Time: O(n)  |  Space: O(n)
    public int robDP(int[] nums) {
        if (nums.length == 0) return 0;
        int n = nums.length;
        int[] dp = new int[n + 2];
        for (int i = n - 1; i >= 0; i--) dp[i] = Math.max(nums[i] + dp[i + 2], dp[i + 1]);
        return dp[0];
    }

    // ── Approach 4: Optimal — O(1) Space ─────────────────────────────
    // Only need the last two values.
    // Time: O(n)  |  Space: O(1)
    public int rob(int[] nums) {
        int rob1 = 0, rob2 = 0;
        for (int n : nums) {
            int temp = Math.max(n + rob1, rob2);
            rob1 = rob2; rob2 = temp;
        }
        return rob2;
    }
}
