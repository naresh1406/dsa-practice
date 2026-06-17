package com.dsa.companies.binance;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================
 *  LC #322 — Coin Change                                   [MEDIUM]
 * ============================================================
 * Given coins[] (unlimited supply of each denomination) and a target
 * amount, return the FEWEST number of coins needed to make up that
 * amount. If it's impossible, return -1.
 *
 * Example:
 *  Input : coins = [1,2,5], amount = 11
 *  Output: 3   (5 + 5 + 1)
 *
 * Constraints:
 *  1 <= coins.length <= 12,  1 <= coins[i] <= 2^31-1,  0 <= amount <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: this is UNBOUNDED knapsack — each coin can be reused any
 * number of times, and we want the minimum count, not a yes/no reachability.
 *
 * WHY BRUTE FORCE FAILS: trying every combination of coins recursively
 * revisits the exact same sub-amount through many different coin orders
 * (e.g. amount 11 via 5+5+1 vs 1+5+5 vs ...) — that overlap is exponential
 * blowup with zero memoization.
 *
 * TRICK: define dp[x] = fewest coins to make amount x.
 *   dp[0] = 0 (base case: zero coins needed for amount zero)
 *   dp[x] = 1 + min( dp[x - coin] ) over every coin <= x that doesn't make
 *           dp[x-coin] unreachable.
 * Build bottom-up from 0..amount so every dp[x-coin] is already finalized
 * by the time we need it. Use a sentinel (amount+1, "impossible but won't
 * falsely win a min()") instead of -1/MAX_VALUE to avoid overflow when
 * we do `1 + dp[...]`.
 *
 * TRADING-DOMAIN TWIN: "minimum fee combinations" — given a set of
 * available fee-tier denominations, find the minimum number of tiers
 * that sum exactly to a target fee. This is LITERALLY the same recurrence;
 * recognizing that a "different sounding" interview question reduces to
 * a textbook pattern is exactly the skill being tested.
 * ============================================================
 */
public class P322CoinChange {

    // ── APPROACH 1: Brute Force — exhaustive recursion ──────────────────
    // At each step try every coin, recurse on the remainder. No memo, so
    // the same sub-amount is recomputed exponentially many times.
    // Time : O(coins^amount) worst case  |  Space: O(amount) recursion depth
    public int coinChangeBrute(int[] coins, int amount) {
        int result = bruteRec(coins, amount);
        return result == Integer.MAX_VALUE ? -1 : result;
    }

    private int bruteRec(int[] coins, int remaining) {
        if (remaining == 0) return 0;
        if (remaining < 0) return Integer.MAX_VALUE;
        int best = Integer.MAX_VALUE;
        for (int coin : coins) {
            int sub = bruteRec(coins, remaining - coin);
            if (sub != Integer.MAX_VALUE) {
                best = Math.min(best, sub + 1);
            }
        }
        return best;
    }

    // ── APPROACH 2: Top-down memoized DP ────────────────────────────────
    // Same recursion as Approach 1, but cache each remaining amount's answer
    // so each distinct sub-amount is solved only once.
    // Time : O(amount * coins.length)  |  Space: O(amount) for the cache
    public int coinChangeMemo(int[] coins, int amount) {
        Map<Integer, Integer> memo = new HashMap<>();
        int result = memoRec(coins, amount, memo);
        return result == Integer.MAX_VALUE ? -1 : result;
    }

    private int memoRec(int[] coins, int remaining, Map<Integer, Integer> memo) {
        if (remaining == 0) return 0;
        if (remaining < 0) return Integer.MAX_VALUE;
        if (memo.containsKey(remaining)) return memo.get(remaining);

        int best = Integer.MAX_VALUE;
        for (int coin : coins) {
            int sub = memoRec(coins, remaining - coin, memo);
            if (sub != Integer.MAX_VALUE) {
                best = Math.min(best, sub + 1);
            }
        }
        memo.put(remaining, best);
        return best;
    }

    // ── APPROACH 3: Optimal — bottom-up tabulation ──────────────────────
    // Time : O(amount * coins.length)  |  Space: O(amount)
    // TRICK: dp[x] = 1 + min(dp[x-coin]) for every coin <= x.
    // Sentinel amount+1 stands in for "unreachable" so it never wins a
    // min() comparison against a real, smaller count, and 1+sentinel
    // never overflows like 1+Integer.MAX_VALUE would.
    public int coinChange(int[] coins, int amount) {
        int sentinel = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, sentinel);
        dp[0] = 0;

        for (int x = 1; x <= amount; x++) {
            for (int coin : coins) {
                if (coin <= x) {
                    dp[x] = Math.min(dp[x], dp[x - coin] + 1);
                }
            }
        }
        return dp[amount] == sentinel ? -1 : dp[amount];
    }

    // ── TRADING VARIATION: Minimum Fee Combinations ─────────────────────
    // "Given available fee tiers (e.g. maker/taker rebate denominations)
    // and a target total fee, find the fewest tiers summing to it."
    // This is a thin alias over the SAME bottom-up algorithm above —
    // the insight is recognizing the isomorphism, not writing new code.
    public int minFeeCombinations(int[] feeTiers, int targetFee) {
        return coinChange(feeTiers, targetFee);
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P322CoinChange sol = new P322CoinChange();

        int[] coins1 = {1, 2, 5};
        System.out.println(sol.coinChangeBrute(coins1, 11));   // expected: 3
        System.out.println(sol.coinChangeMemo(coins1, 11));    // expected: 3
        System.out.println(sol.coinChange(coins1, 11));        // expected: 3

        int[] coins2 = {2};
        System.out.println(sol.coinChange(coins2, 3));         // expected: -1

        int[] coins3 = {1};
        System.out.println(sol.coinChange(coins3, 0));         // expected: 0

        int[] feeTiers = {1, 5, 10, 25};
        System.out.println(sol.minFeeCombinations(feeTiers, 41)); // expected: 4 (25+10+5+1)
    }
}
