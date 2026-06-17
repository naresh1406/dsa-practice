package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #122 — Best Time to Buy and Sell Stock II           [MEDIUM]
 * ============================================================
 * You can buy and sell the stock multiple times (but must sell before
 * buying again). Find the maximum profit. You may hold at most one share
 * at a time, but you may buy and sell on the same day.
 *
 * Example:
 *  Input : prices = [7,1,5,3,6,4]
 *  Output: 7  (buy@1 sell@5 → profit 4; buy@3 sell@6 → profit 3; total=7)
 *
 * Constraints:
 *  1 <= prices.length <= 3*10^4
 *  0 <= prices[i] <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT (Greedy): Sum of all positive differences.
 * If tomorrow > today, buy today and sell tomorrow.
 * This is equivalent to collecting every upslope of the price curve.
 *
 * PROOF: Any multi-day holding equals sum of consecutive daily gains.
 * Buy@day1 sell@day3 = (p3-p2) + (p2-p1). So just sum all positives.
 *
 * TRICK: Walk through prices, add price[i]-price[i-1] whenever positive.
 * One loop, O(n) time, O(1) space.
 * ============================================================
 */
public class P122BestTimeToBuyAndSellStockII {

    // ── APPROACH 1: Peak-Valley (Explicit) ────────────────────────────
    // Find valleys to buy and peaks to sell.
    // Time : O(n)  |  Space: O(1)
    public int maxProfitPeakValley(int[] prices) {
        int profit = 0, i = 0, n = prices.length;
        while (i < n - 1) {
            // Find valley (local minimum)
            while (i < n - 1 && prices[i] >= prices[i + 1]) i++;
            int buy = prices[i];
            // Find peak (local maximum)
            while (i < n - 1 && prices[i] <= prices[i + 1]) i++;
            profit += prices[i] - buy;
        }
        return profit;
    }

    // ── APPROACH 2: Optimal — Greedy Daily Gains ──────────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: Collect every positive daily difference.
    public int maxProfit(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1]; // Pocket daily gain
            }
        }
        return profit;
    }

    // ── APPROACH 3: DP State Machine ──────────────────────────────────
    // Time : O(n)  |  Space: O(1)
    // States: hold (have stock), notHold (no stock)
    // Generalizes to any buy/sell stock problem.
    public int maxProfitDP(int[] prices) {
        int hold = -prices[0]; // Max profit when holding stock
        int notHold = 0;       // Max profit when not holding stock
        for (int i = 1; i < prices.length; i++) {
            int newHold = Math.max(hold, notHold - prices[i]); // Keep or buy
            int newNotHold = Math.max(notHold, hold + prices[i]); // Keep or sell
            hold = newHold;
            notHold = newNotHold;
        }
        return notHold;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P122BestTimeToBuyAndSellStockII sol = new P122BestTimeToBuyAndSellStockII();
        System.out.println(sol.maxProfit(new int[]{7, 1, 5, 3, 6, 4})); // 7
        System.out.println(sol.maxProfit(new int[]{1, 2, 3, 4, 5}));    // 4
        System.out.println(sol.maxProfit(new int[]{7, 6, 4, 3, 1}));    // 0
    }
}
