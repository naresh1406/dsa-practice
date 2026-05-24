package com.dsa.problems.arrays;

/**
 * ============================================================
 *  LC #121 — Best Time to Buy and Sell Stock        [EASY]
 * ============================================================
 * Maximise profit by buying once and selling once.
 *
 * Example: [7,1,5,3,6,4] → 5  (buy@1, sell@6)
 * ============================================================
 */
public class BestTimeToBuyStock {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Try every buy/sell pair where buy < sell.
    // Time: O(n²)  |  Space: O(1)
    public int maxProfitBrute(int[] prices) {
        int max = 0;
        for (int i = 0; i < prices.length; i++)
            for (int j = i + 1; j < prices.length; j++)
                max = Math.max(max, prices[j] - prices[i]);
        return max;
    }

    // ── Approach 2: Optimal — Single Pass ────────────────────────────
    // Track the minimum price seen so far; compute profit at each step.
    // Time: O(n)  |  Space: O(1)
    public int maxProfit(int[] prices) {
        int minPrice  = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            minPrice  = Math.min(minPrice, price);
            maxProfit = Math.max(maxProfit, price - minPrice);
        }
        return maxProfit;
    }
}
