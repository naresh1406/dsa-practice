package com.dsa.companies.noon;

import java.util.Arrays;

/**
 * ============================================================
 *  LC #322 — Coin Change                                  [MEDIUM]
 * ============================================================
 * Given coin denominations and a target amount, return the FEWEST
 * number of coins needed to make up that amount, using an UNLIMITED
 * supply of each coin. Return -1 if it's impossible.
 *
 * Example:
 *  Input : coins=[1,2,5], amount=11
 *  Output: 3   (5+5+1)
 *
 * Constraints:
 *  1 <= coins.length <= 12 ; 1 <= amount <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: This is the UNBOUNDED knapsack pattern (each coin can
 * be reused any number of times) — contrast with 0/1 Knapsack where
 * each item is used at most once. Define dp[x] = minimum coins to
 * make amount x. For each coin c <= x:
 *    dp[x] = min(dp[x], 1 + dp[x - c])
 * because if the LAST coin used to make x is c, the rest of the
 * problem is "make x-c optimally", and we try every possible last
 * coin.
 *
 * TRICK 1 (Top-down memoization): cache dp[x] directly — much more
 * intuitive than the bottom-up direction here since "minCoins(x)
 * depends on minCoins(x - c)" reads naturally top-down.
 *
 * TRICK 2 (Bottom-up DP): fill dp[0..amount] in increasing order of x
 * (dp[0]=0 base case — zero coins needed for amount 0), trying every
 * coin at each x. UNBOUNDED reuse is automatic here because we don't
 * track "which coins used" — we just allow the SAME coin to
 * contribute to dp[x] and again later to dp[x'] for x' > x. (Contrast
 * with 0/1 knapsack's 1D optimization, which iterates capacity
 * HIGH->LOW specifically to PREVENT reuse — Coin Change iterates
 * LOW->HIGH deliberately to ALLOW it.)
 *
 * WHY BFS ALSO WORKS (alternative framing): think of amounts 0..target
 * as graph nodes, with an edge x -> x+coin for every coin. "Fewest
 * coins" = shortest path from 0 to amount in this unweighted graph —
 * BFS visits amounts in increasing distance (=coin count) order. Same
 * O(amount * coins) complexity, just a different mental model that
 * generalizes well if asked "what if you also wanted to RECONSTRUCT
 * which coins were used" (track parent pointers during BFS).
 * ============================================================
 */
public class P322CoinChange {

    // ── APPROACH 1: Brute Force Recursion ─────────────────────────────
    // Time : O(coins^amount) worst case  |  Space: O(amount) recursion depth
    public int coinChangeBrute(int[] coins, int amount) {
        int result = bruteHelper(coins, amount);
        return result == Integer.MAX_VALUE ? -1 : result;
    }

    private int bruteHelper(int[] coins, int remaining) {
        if (remaining == 0) return 0;
        if (remaining < 0) return Integer.MAX_VALUE;

        int best = Integer.MAX_VALUE;
        for (int coin : coins) {
            int sub = bruteHelper(coins, remaining - coin);
            if (sub != Integer.MAX_VALUE) best = Math.min(best, 1 + sub);
        }
        return best;
    }

    // ── APPROACH 2: Top-Down Memoization ──────────────────────────────
    // Time : O(amount * coins.length)  |  Space: O(amount)
    public int coinChangeMemo(int[] coins, int amount) {
        Integer[] memo = new Integer[amount + 1];
        int result = memoHelper(coins, amount, memo);
        return result == Integer.MAX_VALUE ? -1 : result;
    }

    private int memoHelper(int[] coins, int remaining, Integer[] memo) {
        if (remaining == 0) return 0;
        if (remaining < 0) return Integer.MAX_VALUE;
        if (memo[remaining] != null) return memo[remaining];

        int best = Integer.MAX_VALUE;
        for (int coin : coins) {
            int sub = memoHelper(coins, remaining - coin, memo);
            if (sub != Integer.MAX_VALUE) best = Math.min(best, 1 + sub);
        }
        return memo[remaining] = best;
    }

    // ── APPROACH 3: Bottom-Up DP (Optimal) ─────────────────────────────
    // Time : O(amount * coins.length)  |  Space: O(amount)
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int x = 1; x <= amount; x++) {
            for (int coin : coins) {
                if (coin <= x && dp[x - coin] != Integer.MAX_VALUE) {
                    dp[x] = Math.min(dp[x], dp[x - coin] + 1);
                }
            }
        }
        return dp[amount] == Integer.MAX_VALUE ? -1 : dp[amount];
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P322CoinChange sol = new P322CoinChange();

        System.out.println(sol.coinChange(new int[]{1, 2, 5}, 11));       // 3
        System.out.println(sol.coinChangeMemo(new int[]{1, 2, 5}, 11));   // 3
        System.out.println(sol.coinChangeBrute(new int[]{1, 2, 5}, 11));  // 3

        System.out.println(sol.coinChange(new int[]{2}, 3));              // -1
        System.out.println(sol.coinChange(new int[]{1}, 0));              // 0
    }
}
