package com.dsa.problems.dp;

import java.util.HashMap;

/**
 * ============================================================
 *  LC #70 — Climbing Stairs                         [EASY]
 * ============================================================
 * Each time you can climb 1 or 2 steps. How many distinct ways to reach n?
 *
 * Example: n=2 → 2   |   n=3 → 3
 * ============================================================
 */
public class ClimbingStairs {

    // ── Approach 1: Brute Force — Recursion (no memo) ────────────────
    // Explore all paths — 2^n calls.
    // Time: O(2^n)  |  Space: O(n) stack
    public int climbStairsBrute(int n) {
        if (n <= 2) return n;
        return climbStairsBrute(n - 1) + climbStairsBrute(n - 2);
    }

    // ── Approach 2: Better — Recursion + Memoization (Top-Down DP) ───
    // Cache already-computed sub-problems.
    // Time: O(n)  |  Space: O(n)
    private HashMap<Integer, Integer> memo = new HashMap<>();
    public int climbStairsMemo(int n) {
        if (n <= 2) return n;
        if (memo.containsKey(n)) return memo.get(n);
        int result = climbStairsMemo(n - 1) + climbStairsMemo(n - 2);
        memo.put(n, result);
        return result;
    }

    // ── Approach 3: Better — Bottom-Up DP with dp array ──────────────
    // Time: O(n)  |  Space: O(n)
    public int climbStairsDP(int n) {
        if (n <= 2) return n;
        int[] dp = new int[n + 1];
        dp[1] = 1; dp[2] = 2;
        for (int i = 3; i <= n; i++) dp[i] = dp[i - 1] + dp[i - 2];
        return dp[n];
    }

    // ── Approach 4: Optimal — O(1) Space DP ──────────────────────────
    // Only keep the last two values.
    // Time: O(n)  |  Space: O(1)
    public int climbStairs(int n) {
        if (n <= 2) return n;
        int prev2 = 1, prev1 = 2;
        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1; prev1 = curr;
        }
        return prev1;
    }
}
