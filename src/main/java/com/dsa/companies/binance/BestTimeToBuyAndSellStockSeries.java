package com.dsa.companies.binance;

import java.util.Arrays;

/**
 * ============================================================
 *  LC #121 / #122 / #123 / #188 — Best Time to Buy and Sell Stock SERIES [EASY → HARD]
 * ============================================================
 * A family of four problems, all sharing one array `prices` where
 * prices[i] = price of the stock on day i. They differ only in how many
 * transactions you're allowed to make:
 *
 *   LC 121 — at most 1  transaction
 *   LC 122 — UNLIMITED  transactions
 *   LC 123 — at most 2  transactions
 *   LC 188 — at most K  transactions   (generalizes all of the above)
 *
 * You may not hold more than one share at a time (must sell before you buy
 * again), and you may buy/sell on the same day is not allowed to net a
 * profit twice in one tick.
 *
 * Example (LC 123, k=2):
 *  Input : prices = [3,3,5,0,0,3,1,4]
 *  Output: 6   (buy@0 sell@2 = 2, buy@3 sell@6... actually optimal:
 *               buy@3(0) sell@5(3)=3, buy@6(1) sell@7(4)=3 → total 6)
 *
 * Constraints:
 *  1 <= prices.length <= 10^5,  0 <= prices[i] <= 10^4,  0 <= k <= 100
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION  (this is the trading-desk favorite series)
 * ============================================================
 * KEY INSIGHT: All four problems are the SAME state machine — you are always
 * in one of a small number of states ("not holding, having done j sells" or
 * "holding, having done j buys") and each day you decide: stay, or transition.
 * The number of transactions allowed just controls how many (buy,sell) state
 * PAIRS you track:
 *
 *   LC 121 (k=1):  1 pair  → collapses to "track min price seen, max profit so far"
 *   LC 122 (k=∞):  effectively infinite pairs → collapses to a GREEDY:
 *                  since transactions are free and unlimited, you simply
 *                  capture every single positive day-over-day delta —
 *                  summing all upswings is mathematically equal to taking
 *                  the best combination of non-overlapping buy/sell pairs.
 *   LC 123 (k=2):  exactly 2 pairs → 4 explicit state variables
 *                  (buy1, sell1, buy2, sell2), updated in lock-step each day.
 *   LC 188 (k=K):  generalizes LC123's 4 variables into two arrays of size
 *                  K+1: buy[j] = max profit after j-th buy, sell[j] = max
 *                  profit after j-th sell. LC121 is just LC188 with k=1,
 *                  and LC123 is LC188 with k=2 unrolled by hand.
 *
 * WHY BRUTE FORCE FAILS: naively trying every subset of non-overlapping
 * (buy,sell) pairs is exponential — for unlimited transactions that's
 * choosing among O(n) disjoint intervals, and for the k-bounded versions
 * it's a combinatorial explosion over which days to act on.
 *
 * TRICK (state machine, applies to all 4):
 *   buy[j]  = best profit so far, having completed j buys (and not yet sold
 *             the j-th share) = max(buy[j], sell[j-1] - price[i])
 *   sell[j] = best profit so far, having completed j sells
 *             = max(sell[j], buy[j] + price[i])
 *   Process days left→right, updating j = 1..k each day. This naturally
 *   enforces "buy before sell" ordering because buy[j] depends on sell[j-1]
 *   computed from a STRICTLY earlier or equal-but-already-updated state.
 *
 * EDGE CASE / OPTIMIZATION FOR LC 188: if k >= n/2, you cannot possibly
 * make more than floor(n/2) profitable transactions (each needs >= 2 days),
 * so any k that large is equivalent to UNLIMITED transactions — short
 * circuit straight to the LC122 greedy and skip the O(n*k) DP entirely.
 * ============================================================
 */
public class BestTimeToBuyAndSellStockSeries {

    // ════════════════════════════════════════════════════════════════
    //  LC 121 — At most 1 transaction
    // ════════════════════════════════════════════════════════════════

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Try every (buy day, sell day) pair with buy < sell.
    // Time : O(n²)  |  Space: O(1)
    public int maxProfitOneTxnBrute(int[] prices) {
        int maxProfit = 0;
        for (int buy = 0; buy < prices.length; buy++) {
            for (int sell = buy + 1; sell < prices.length; sell++) {
                maxProfit = Math.max(maxProfit, prices[sell] - prices[buy]);
            }
        }
        return maxProfit;
    }

    // ── APPROACH 2: Optimal — track running min ───────────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: the best sell day's profit is always (price[i] - cheapest
    // price seen so far). One linear pass, no need to look ahead.
    public int maxProfitOneTxn(int[] prices) {
        if (prices.length == 0) return 0;
        int minPriceSoFar = prices[0];
        int maxProfit = 0;
        for (int price : prices) {
            minPriceSoFar = Math.min(minPriceSoFar, price);
            maxProfit = Math.max(maxProfit, price - minPriceSoFar);
        }
        return maxProfit;
    }

    // ════════════════════════════════════════════════════════════════
    //  LC 122 — Unlimited transactions
    // ════════════════════════════════════════════════════════════════

    // ── APPROACH 1: Brute Force — exhaustive recursion ─────────────────
    // At each day, decide: do nothing, or if not holding buy, or if
    // holding sell. Explores all 3^n-ish decision paths.
    // Time : O(2^n)  |  Space: O(n) recursion stack
    public int maxProfitUnlimitedBrute(int[] prices) {
        return rec(prices, 0, false);
    }

    private int rec(int[] prices, int day, boolean holding) {
        if (day == prices.length) return 0;
        // option 1: do nothing today
        int best = rec(prices, day + 1, holding);
        if (!holding) {
            // option 2: buy today
            best = Math.max(best, -prices[day] + rec(prices, day + 1, true));
        } else {
            // option 3: sell today
            best = Math.max(best, prices[day] + rec(prices, day + 1, false));
        }
        return best;
    }

    // ── APPROACH 2: Optimal — greedy sum of upswings ───────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: since you can buy/sell as often as you like with no cost,
    // capturing EVERY positive day-over-day delta is provably equivalent
    // to picking the optimal set of non-overlapping (buy,sell) intervals —
    // any profitable run [a..b] decomposes into its daily deltas, and a
    // losing day-to-day step never helps, so just sum the gains.
    public int maxProfitUnlimited(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }
        return profit;
    }

    // ════════════════════════════════════════════════════════════════
    //  LC 123 — At most 2 transactions
    // ════════════════════════════════════════════════════════════════

    // ── APPROACH: O(n) state machine with 4 explicit variables ─────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: buy1 = best profit after first buy, sell1 = best profit
    // after first sell, buy2 = best profit after second buy (profit can
    // be negative here since it reuses sell1's gains), sell2 = best
    // profit after second sell = final answer.
    // Update order buy1→sell1→buy2→sell2 matters: buy2 must see TODAY's
    // sell1 only if that's better, which the single left-to-right pass
    // handles automatically since within one day buying again before
    // selling again is never beneficial (no free intermediate cash).
    public int maxProfitTwoTxn(int[] prices) {
        if (prices.length == 0) return 0;
        int buy1 = Integer.MIN_VALUE, sell1 = 0;
        int buy2 = Integer.MIN_VALUE, sell2 = 0;
        for (int price : prices) {
            buy1  = Math.max(buy1, -price);
            sell1 = Math.max(sell1, buy1 + price);
            buy2  = Math.max(buy2, sell1 - price);
            sell2 = Math.max(sell2, buy2 + price);
        }
        return sell2;
    }

    // ════════════════════════════════════════════════════════════════
    //  LC 188 — At most K transactions (generalizes 121/123)
    // ════════════════════════════════════════════════════════════════

    // ── APPROACH 1: Brute Force — exhaustive recursion bounded by k ────
    // Same decision tree as LC122's brute force, but capped at k buys.
    // Time : O(2^n) (bounded by k transactions, still exponential in n)
    // Space: O(n) recursion stack
    public int maxProfitKTxnBrute(int[] prices, int k) {
        return recK(prices, 0, false, k);
    }

    private int recK(int[] prices, int day, boolean holding, int txnsLeft) {
        if (day == prices.length || txnsLeft == 0) return 0;
        int best = recK(prices, day + 1, holding, txnsLeft);
        if (!holding) {
            best = Math.max(best, -prices[day] + recK(prices, day + 1, true, txnsLeft));
        } else {
            // a sell consumes one of the k allotted transactions
            best = Math.max(best, prices[day] + recK(prices, day + 1, false, txnsLeft - 1));
        }
        return best;
    }

    // ── APPROACH 2: Optimal — generalized state machine, O(n*k) ────────
    // Time : O(n*k)  |  Space: O(k)
    // TRICK: buy[j] / sell[j] generalize LC123's 4 variables to k pairs.
    //   buy[j]  = max(buy[j],  sell[j-1] - price)   // do the j-th buy today
    //   sell[j] = max(sell[j], buy[j]    + price)   // do the j-th sell today
    // LC121 is this with k=1; LC123 is this with k=2 unrolled by hand.
    //
    // SHORT-CIRCUIT: if k >= n/2 you can never use more than n/2
    // transactions anyway (each needs at least 2 distinct days), so this
    // degrades to the UNLIMITED case — skip straight to the O(n) greedy
    // instead of paying O(n*k).
    public int maxProfitKTxn(int[] prices, int k) {
        int n = prices.length;
        if (n == 0 || k == 0) return 0;
        if (k >= n / 2) return maxProfitUnlimited(prices);

        int[] buy  = new int[k + 1];
        int[] sell = new int[k + 1];
        Arrays.fill(buy, Integer.MIN_VALUE);

        for (int price : prices) {
            for (int j = 1; j <= k; j++) {
                buy[j]  = Math.max(buy[j], sell[j - 1] - price);
                sell[j] = Math.max(sell[j], buy[j] + price);
            }
        }
        return sell[k];
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        BestTimeToBuyAndSellStockSeries sol = new BestTimeToBuyAndSellStockSeries();

        int[] p1 = {7, 1, 5, 3, 6, 4};
        System.out.println(sol.maxProfitOneTxnBrute(p1));   // expected: 5
        System.out.println(sol.maxProfitOneTxn(p1));         // expected: 5

        int[] p2 = {7, 1, 5, 3, 6, 4};
        System.out.println(sol.maxProfitUnlimitedBrute(p2)); // expected: 7  (1->5, 3->6)
        System.out.println(sol.maxProfitUnlimited(p2));       // expected: 7

        int[] p3 = {3, 3, 5, 0, 0, 3, 1, 4};
        System.out.println(sol.maxProfitTwoTxn(p3));          // expected: 6

        int[] p4 = {3, 2, 6, 5, 0, 3};
        System.out.println(sol.maxProfitKTxnBrute(p4, 2));    // expected: 7
        System.out.println(sol.maxProfitKTxn(p4, 2));          // expected: 7

        int[] p5 = {1, 2, 3, 4, 5};
        System.out.println(sol.maxProfitKTxn(p5, 100));       // expected: 4 (k>=n/2 -> greedy)
    }
}
