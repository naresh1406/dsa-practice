package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #198 — House Robber                                  [MEDIUM]
 * ============================================================
 * You are a professional robber. Houses along a street each have
 * some amount of money. Adjacent houses have security systems that
 * alert police if both are robbed in the same night.
 * Given an integer array nums representing the amount of money at
 * each house, return the maximum amount you can rob tonight.
 *
 * Example:
 *  Input : nums = [2,7,9,3,1]
 *  Output: 12  (rob house 0, 2, 4 → 2+9+1=12)
 *
 * Constraints:
 *  1 <= nums.length <= 100
 *  0 <= nums[i] <= 400
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: dp[i] = max money robbing houses 0..i.
 *  dp[i] = max(dp[i-1],            // Skip house i
 *              dp[i-2] + nums[i])  // Rob house i
 *
 * TRICK: Only need the previous two dp values → O(1) space.
 * Variables: prev2 = dp[i-2], prev1 = dp[i-1].
 *
 * PATTERN: Classic 1D DP with rolling variables.
 * ============================================================
 */
public class P198HouseRobber {

    // ── APPROACH 1: Recursion with Memoization ────────────────────────
    // Time : O(n)  |  Space: O(n)
    public int robMemo(int[] nums) {
        int[] memo = new int[nums.length];
        java.util.Arrays.fill(memo, -1);
        return robHelper(nums, nums.length - 1, memo);
    }

    private int robHelper(int[] nums, int i, int[] memo) {
        if (i < 0) return 0;
        if (memo[i] != -1) return memo[i];
        memo[i] = Math.max(robHelper(nums, i - 1, memo),
                           robHelper(nums, i - 2, memo) + nums[i]);
        return memo[i];
    }

    // ── APPROACH 2: Bottom-Up DP ──────────────────────────────────────
    // Time : O(n)  |  Space: O(n)
    public int robDP(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        int[] dp = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < n; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }
        return dp[n - 1];
    }

    // ── APPROACH 3: Optimal — O(1) Space ─────────────────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: Rolling two variables instead of array.
    public int rob(int[] nums) {
        int prev2 = 0, prev1 = 0;
        for (int num : nums) {
            int curr = Math.max(prev1, prev2 + num);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P198HouseRobber sol = new P198HouseRobber();
        System.out.println(sol.rob(new int[]{1, 2, 3, 1}));    // 4
        System.out.println(sol.rob(new int[]{2, 7, 9, 3, 1})); // 12
        System.out.println(sol.rob(new int[]{2, 1}));           // 2
    }
}
