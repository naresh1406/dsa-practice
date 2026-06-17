package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #55 — Jump Game                                     [MEDIUM]
 * ============================================================
 * Given an array nums where nums[i] is the maximum jump length from
 * position i, determine if you can reach the last index from index 0.
 *
 * Example:
 *  Input : nums = [2,3,1,1,4]   → true  (0→1→4)
 *  Input : nums = [3,2,1,0,4]   → false (always stuck at index 3)
 *
 * Constraints:
 *  1 <= nums.length <= 10^4
 *  0 <= nums[i] <= 10^5
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT (Greedy): Track the farthest reachable index.
 * If current index > farthest reachable, we're stuck → false.
 *
 * TRICK: Single pass — maintain maxReach. If i > maxReach at any
 * point, return false. Otherwise update maxReach = max(maxReach, i + nums[i]).
 *
 * ALTERNATIVE (Backward): Walk from the end.
 * Maintain 'goal' = last index. If we can reach goal from i, update goal = i.
 * If goal reaches 0, return true.
 *
 * PATTERN: Greedy reachability — O(n) time, O(1) space.
 * ============================================================
 */
public class P55JumpGame {

    // ── APPROACH 1: DP — Bottom-Up ────────────────────────────────────
    // dp[i] = can we reach index i?
    // Time : O(n²)  |  Space: O(n)
    public boolean canJumpDP(int[] nums) {
        int n = nums.length;
        boolean[] dp = new boolean[n];
        dp[0] = true;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && j + nums[j] >= i) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[n - 1];
    }

    // ── APPROACH 2: Greedy — Forward Scan ────────────────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: Track maxReach; if i > maxReach, unreachable.
    public boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) return false;          // Can't reach i
            maxReach = Math.max(maxReach, i + nums[i]); // Extend reach
        }
        return true;
    }

    // ── APPROACH 3: Greedy — Backward Goal Tracking ──────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: Walk backward; if i can reach goal, set goal = i.
    public boolean canJumpBackward(int[] nums) {
        int goal = nums.length - 1;
        for (int i = nums.length - 2; i >= 0; i--) {
            if (i + nums[i] >= goal) goal = i; // i is new goal
        }
        return goal == 0; // Can we trace back to start?
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P55JumpGame sol = new P55JumpGame();
        System.out.println(sol.canJump(new int[]{2, 3, 1, 1, 4})); // true
        System.out.println(sol.canJump(new int[]{3, 2, 1, 0, 4})); // false
        System.out.println(sol.canJump(new int[]{0}));              // true
        System.out.println(sol.canJump(new int[]{2, 0, 0}));        // true
    }
}
