package com.dsa.problems.dp;

import java.util.Arrays;
import java.util.HashMap;

/**
 * ============================================================
 *  LC #322 — Coin Change                            [MEDIUM]
 * ============================================================
 * Return fewest coins to make amount. -1 if impossible.
 *
 * Example: coins=[1,2,5], amount=11 → 3 (5+5+1)
 * ============================================================
 */
public class CoinChange {

    // ── Approach 1: Brute Force — Recursion ──────────────────────────
    // Try every coin at each step recursively.
    // Time: O(S^n)  |  Space: O(n) stack
    public int coinChangeBrute(int[] coins, int amount) {
        if (amount == 0) return 0;
        if (amount < 0) return -1;
        int min = Integer.MAX_VALUE;
        for (int coin : coins) {
            int res = coinChangeBrute(coins, amount - coin);
            if (res >= 0) min = Math.min(min, res + 1);
        }
        return min == Integer.MAX_VALUE ? -1 : min;
    }

    // ── Approach 2: Better — Top-Down DP (Memoization) ───────────────
    // Cache results of sub-amounts.
    // Time: O(S*n)  |  Space: O(S)
    public int coinChangeMemo(int[] coins, int amount) {
        return helper(coins, amount, new HashMap<>());
    }
    private int helper(int[] coins, int rem, HashMap<Integer, Integer> memo) {
        if (rem == 0) return 0;
        if (rem < 0) return -1;
        if (memo.containsKey(rem)) return memo.get(rem);
        int min = Integer.MAX_VALUE;
        for (int coin : coins) {
            int res = helper(coins, rem - coin, memo);
            if (res >= 0) min = Math.min(min, res + 1);
        }
        int result = (min == Integer.MAX_VALUE) ? -1 : min;
        memo.put(rem, result);
        return result;
    }

    // ── Approach 3: Optimal — Bottom-Up DP ───────────────────────────
    // dp[i] = min coins to make amount i.
    // Time: O(S*n)  |  Space: O(S)
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int i = 1; i <= amount; i++)
            for (int coin : coins)
                if (coin <= i) dp[i] = Math.min(dp[i], dp[i - coin] + 1);
        return dp[amount] > amount ? -1 : dp[amount];
    }
}
