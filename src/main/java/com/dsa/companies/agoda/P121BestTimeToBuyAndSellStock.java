package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #121 — Best Time to Buy and Sell Stock              [EASY]
 * ============================================================
 * You are given an array prices where prices[i] is the price of a
 * given stock on day i. You want to maximize profit by choosing a
 * single day to buy and a single day in the future to sell.
 * Return the maximum profit you can achieve. If no profit, return 0.
 *
 * Example:
 *  Input : prices = [7,1,5,3,6,4]
 *  Output: 5  (buy at 1, sell at 6)
 *
 * Constraints:
 *  1 <= prices.length <= 10^5
 *  0 <= prices[i] <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Track the minimum price seen so far (best buy day).
 * At every day, compute profit = current price - minSoFar.
 * This is essentially Kadane's algorithm on the difference array.
 *
 * TRICK: You DON'T need two loops. One pass: keep rolling minimum
 * and update max profit. O(n) time, O(1) space.
 * ============================================================
 */
public class P121BestTimeToBuyAndSellStock {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Try every pair (buy, sell) where buy < sell.
    // Time : O(n²)  |  Space: O(1)
    public int maxProfitBrute(int[] prices) {
        int maxProfit = 0;
        for (int i = 0; i < prices.length - 1; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                maxProfit = Math.max(maxProfit, prices[j] - prices[i]);
            }
        }
        return maxProfit;
    }

    // ── APPROACH 2: Optimal — Single Pass ────────────────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: Track minPrice as we scan. Profit = prices[i] - minPrice.
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;          // Found a cheaper buy day
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice); // Better sell day
            }
        }
        return maxProfit;
    }

    // ── APPROACH 3: Kadane's Variant on Difference Array ─────────────
    // Time : O(n)  |  Space: O(1)
    // Convert to daily gains array, then find max subarray sum.
    public int maxProfitKadane(int[] prices) {
        int maxProfit = 0, currentProfit = 0;
        for (int i = 1; i < prices.length; i++) {
            int dailyGain = prices[i] - prices[i - 1];
            currentProfit = Math.max(0, currentProfit + dailyGain);
            maxProfit = Math.max(maxProfit, currentProfit);
        }
        return maxProfit;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P121BestTimeToBuyAndSellStock sol = new P121BestTimeToBuyAndSellStock();
        System.out.println(sol.maxProfit(new int[]{7, 1, 5, 3, 6, 4})); // 5
        System.out.println(sol.maxProfit(new int[]{7, 6, 4, 3, 1}));    // 0
    }
}
