package com.dsa.companies.agoda;

import java.util.Arrays;

/**
 * ============================================================
 *  LC #322 — Coin Change                                   [MEDIUM]
 * ============================================================
 * Given an array coins of coin denominations and an integer amount,
 * return the fewest number of coins needed to make up that amount.
 * If the amount cannot be made, return -1. Infinite coins of each type.
 *
 * Example:
 *  Input : coins=[1,5,11], amount=15
 *  Output: 3  (5+5+5)  Note: NOT 11+1+1+1+1 (4 coins) — greedy fails here!
 *
 * Constraints:
 *  1 <= coins.length <= 12
 *  1 <= coins[i] <= 2^31 - 1
 *  0 <= amount <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Classic unbounded knapsack / BFS on amount graph.
 *  dp[i] = min coins to make amount i.
 *  dp[0] = 0; dp[i] = min(dp[i - coin] + 1) for each coin <= i.
 *
 * TRICK: Initialize dp array with amount+1 (acts as infinity).
 * Answer is dp[amount] if < amount+1, else -1.
 *
 * GREEDY FAILS: [1,5,11] with amount=15 → greedy gives 11+1+1+1+1=5 coins,
 *               DP gives 5+5+5=3 coins. Always use DP!
 *
 * ALTERNATIVE: BFS treats each amount as a node, coins as edges.
 *              BFS guarantees minimum steps (coins) to reach amount.
 * ============================================================
 */
public class P322CoinChange {

    // ── APPROACH 1: Brute Force — Recursion ──────────────────────────
    // Time : O(S^n) where S=amount, n=coins  |  Space: O(S)
    public int coinChangeBrute(int[] coins, int amount) {
        if (amount == 0) return 0;
        int minCoins = Integer.MAX_VALUE;
        for (int coin : coins) {
            if (coin <= amount) {
                int sub = coinChangeBrute(coins, amount - coin);
                if (sub != -1) minCoins = Math.min(minCoins, sub + 1);
            }
        }
        return minCoins == Integer.MAX_VALUE ? -1 : minCoins;
    }

    // ── APPROACH 2: Top-Down DP (Memoization) ────────────────────────
    // Time : O(S*n)  |  Space: O(S)
    public int coinChangeMemo(int[] coins, int amount) {
        int[] memo = new int[amount + 1];
        Arrays.fill(memo, -2); // -2 = not visited
        return memoHelper(coins, amount, memo);
    }

    private int memoHelper(int[] coins, int rem, int[] memo) {
        if (rem < 0) return -1;
        if (rem == 0) return 0;
        if (memo[rem] != -2) return memo[rem];
        int min = Integer.MAX_VALUE;
        for (int coin : coins) {
            int result = memoHelper(coins, rem - coin, memo);
            if (result >= 0) min = Math.min(min, result + 1);
        }
        memo[rem] = (min == Integer.MAX_VALUE) ? -1 : min;
        return memo[rem];
    }

    // ── APPROACH 3: Optimal — Bottom-Up DP ───────────────────────────
    // Time : O(S*n)  |  Space: O(S)
    // TRICK: dp[i] = min coins for amount i; init to amount+1 (∞ sentinel).
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1); // Use amount+1 as "impossible" sentinel
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    // ── APPROACH 4: BFS (level = number of coins used) ───────────────
    // Time : O(S*n)  |  Space: O(S)
    // TRICK: BFS guarantees shortest path (fewest coins).
    public int coinChangeBFS(int[] coins, int amount) {
        if (amount == 0) return 0;
        boolean[] visited = new boolean[amount + 1];
        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        queue.offer(0);
        visited[0] = true;
        int level = 0;

        while (!queue.isEmpty()) {
            level++;
            int size = queue.size();
            while (size-- > 0) {
                int curr = queue.poll();
                for (int coin : coins) {
                    int next = curr + coin;
                    if (next == amount) return level;
                    if (next < amount && !visited[next]) {
                        visited[next] = true;
                        queue.offer(next);
                    }
                }
            }
        }
        return -1;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P322CoinChange sol = new P322CoinChange();
        System.out.println(sol.coinChange(new int[]{1,5,11}, 15)); // 3
        System.out.println(sol.coinChange(new int[]{1,2,5}, 11));  // 3
        System.out.println(sol.coinChange(new int[]{2}, 3));        // -1
        System.out.println(sol.coinChange(new int[]{1}, 0));        // 0
    }
}
