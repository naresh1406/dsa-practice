package com.dsa.problems.arrays;

/**
 * ============================================================
 *  LC #55 — Jump Game                               [MEDIUM]
 * ============================================================
 * Given nums[i] = max jump from index i, can you reach the last index?
 *
 * Example: [2,3,1,1,4] → true  |  [3,2,1,0,4] → false
 * ============================================================
 */
public class JumpGame {

    // ── Approach 1: Brute Force — Recursion/DFS ──────────────────────
    // Explore all possible jump paths. TLE for large input.
    // Time: O(2^n)  |  Space: O(n) stack
    public boolean canJumpBrute(int[] nums, int pos) {
        if (pos >= nums.length - 1) return true;
        for (int step = 1; step <= nums[pos]; step++)
            if (canJumpBrute(nums, pos + step)) return true;
        return false;
    }

    // ── Approach 2: Better — DP ──────────────────────────────────────
    // dp[i] = can we reach index i?
    // Time: O(n²)  |  Space: O(n)
    public boolean canJumpDP(int[] nums) {
        boolean[] dp = new boolean[nums.length];
        dp[0] = true;
        for (int i = 1; i < nums.length; i++)
            for (int j = 0; j < i; j++)
                if (dp[j] && j + nums[j] >= i) { dp[i] = true; break; }
        return dp[nums.length - 1];
    }

    // ── Approach 3: Optimal — Greedy ─────────────────────────────────
    // Track the farthest index reachable so far.
    // If current index exceeds max reachable → can't proceed.
    // Time: O(n)  |  Space: O(1)
    public boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) return false;
            maxReach = Math.max(maxReach, i + nums[i]);
        }
        return true;
    }
}
