package com.dsa.companies.tiktok;

/**
 * ============================================================
 *  LC #121 — Best Time to Buy and Sell Stock                [EASY]
 * ============================================================
 * You are given an array `prices` where prices[i] is the price of a
 * stock on day i. You may complete at most ONE transaction (buy one
 * day, sell on a later day). Return the maximum profit, or 0 if no
 * profit is possible.
 *
 * Example:
 *  Input : prices = [7,1,5,3,6,4]
 *  Output: 5   (buy at 1, sell at 6)
 *
 * Constraints:
 *  1 <= prices.length <= 10^5, 0 <= prices[i] <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: For any fixed sell day, the best possible profit only
 * depends on the LOWEST price seen on any day BEFORE it — not which
 * specific earlier day, just the minimum. So instead of checking all
 * O(n^2) (buy day, sell day) pairs, walk left to right once, keep a
 * running minimum price seen so far, and at each day compute the
 * profit if we sold TODAY having bought at that running minimum.
 *
 * TRICK: this collapses "which day did we buy" into a single running
 * value, turning an O(n^2) pair-search into an O(n) single pass —
 * the same "replace an inner search loop with a running best" pattern
 * used in Kadane's algorithm for maximum subarray.
 * ============================================================
 */
public class P121BestTimeToBuyAndSellStock {

    // ── APPROACH 1: Brute Force — check every (buy, sell) pair ────────
    // Time : O(n^2)  |  Space: O(1)
    public int maxProfitBruteForce(int[] prices) {
        int best = 0;
        for (int buy = 0; buy < prices.length; buy++) {
            for (int sell = buy + 1; sell < prices.length; sell++) {
                best = Math.max(best, prices[sell] - prices[buy]);
            }
        }
        return best;
    }

    // ── APPROACH 2: Optimal — single pass, running minimum ────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: track the cheapest price seen so far; profit today is
    // price[i] - minSoFar, no need to remember WHICH day was the min.
    public int maxProfit(int[] prices) {
        int minPriceSoFar = Integer.MAX_VALUE;
        int maxProfitSoFar = 0;
        for (int price : prices) {
            minPriceSoFar = Math.min(minPriceSoFar, price);
            maxProfitSoFar = Math.max(maxProfitSoFar, price - minPriceSoFar);
        }
        return maxProfitSoFar;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P121BestTimeToBuyAndSellStock sol = new P121BestTimeToBuyAndSellStock();

        System.out.println(sol.maxProfitBruteForce(new int[]{7, 1, 5, 3, 6, 4})); // 5
        System.out.println(sol.maxProfit(new int[]{7, 1, 5, 3, 6, 4}));            // 5

        System.out.println(sol.maxProfitBruteForce(new int[]{7, 6, 4, 3, 1})); // 0 (prices only fall)
        System.out.println(sol.maxProfit(new int[]{7, 6, 4, 3, 1}));            // 0

        System.out.println(sol.maxProfitBruteForce(new int[]{2, 4, 1})); // 2
        System.out.println(sol.maxProfit(new int[]{2, 4, 1}));            // 2

        System.out.println(sol.maxProfitBruteForce(new int[]{1})); // 0 (single day, no transaction possible)
        System.out.println(sol.maxProfit(new int[]{1}));            // 0
    }
}
