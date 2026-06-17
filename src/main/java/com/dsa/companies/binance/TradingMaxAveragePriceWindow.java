package com.dsa.companies.binance;

/**
 * ============================================================
 *  BINANCE VARIATION — Highest Average Price Window         [EASY]
 *  (trading framing of LC #643 Maximum Average Subarray I)
 * ============================================================
 * Given a stream/array of prices recorded at fixed time ticks and a
 * window size k, find the starting index of the k-tick window with the
 * highest average price (equivalently, highest sum, since k is fixed).
 *
 * Example:
 *  Input : prices=[1,12,-5,-6,50,3], k=4
 *  Output: startIndex=1   (window [12,-5,-6,50], avg = 12.75)
 *
 * Constraints:
 *  1 <= k <= prices.length <= 10^5
 *  -10^4 <= prices[i] <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: This is literally a fixed-size Simple Moving Average
 * (SMA) computation — the same primitive that backs rolling indicators
 * (SMA/EMA bands, rolling VWAP, volatility windows) in a real trading
 * system. Since k is FIXED, comparing sums is equivalent to comparing
 * averages (no need to divide every window — just divide once at the
 * end), so we can reuse the exact "fixed window, running sum" trick
 * from MaxSumSubarrayOfSizeK.
 *
 * TRICK: maintain a running sum over the last k prices. Slide the
 * window by adding the new price and removing the price that just fell
 * out of range — O(1) amortized update instead of O(k) re-summation.
 *
 * In a live system this generalizes to a circular buffer / deque of the
 * last k ticks so the same O(1)-per-tick update works on an unbounded
 * price stream, not just a fixed array.
 * ============================================================
 */
public class TradingMaxAveragePriceWindow {

    public static class WindowResult {
        public final int startIndex;
        public final double average;

        public WindowResult(int startIndex, double average) {
            this.startIndex = startIndex;
            this.average = average;
        }

        @Override
        public String toString() {
            return "start=" + startIndex + ", avg=" + average;
        }
    }

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Recompute the sum of every k-window from scratch.
    // Time : O(n*k)  |  Space: O(1)
    public WindowResult highestAverageWindowBrute(int[] prices, int k) {
        int n = prices.length;
        double bestAvg = Double.NEGATIVE_INFINITY;
        int bestStart = -1;

        for (int start = 0; start + k <= n; start++) {
            long sum = 0;
            for (int i = start; i < start + k; i++) sum += prices[i];
            double avg = (double) sum / k;
            if (avg > bestAvg) {
                bestAvg = avg;
                bestStart = start;
            }
        }
        return new WindowResult(bestStart, bestAvg);
    }

    // ── APPROACH 2: Optimal — Fixed Sliding Window, Running Sum ───────
    // Time : O(n)  |  Space: O(1)
    public WindowResult highestAverageWindow(int[] prices, int k) {
        long windowSum = 0;
        double bestAvg = Double.NEGATIVE_INFINITY;
        int bestStart = -1;

        for (int i = 0; i < prices.length; i++) {
            windowSum += prices[i];
            if (i >= k - 1) {
                double avg = (double) windowSum / k;
                if (avg > bestAvg) {
                    bestAvg = avg;
                    bestStart = i - k + 1;
                }
                windowSum -= prices[i - k + 1];
            }
        }
        return new WindowResult(bestStart, bestAvg);
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        TradingMaxAveragePriceWindow sol = new TradingMaxAveragePriceWindow();

        System.out.println(sol.highestAverageWindowBrute(new int[]{1, 12, -5, -6, 50, 3}, 4)); // expected: start=1, avg=12.75
        System.out.println(sol.highestAverageWindow(new int[]{1, 12, -5, -6, 50, 3}, 4));       // expected: start=1, avg=12.75
        System.out.println(sol.highestAverageWindow(new int[]{100, 101, 102, 1, 1, 1}, 3));     // expected: start=0, avg=101.0
    }
}
