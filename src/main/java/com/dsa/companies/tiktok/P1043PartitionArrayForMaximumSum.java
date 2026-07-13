package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #1043 — Partition Array for Maximum Sum              [MEDIUM]
 * ============================================================
 * Given an integer array arr and an integer k, partition arr into
 * contiguous subarrays of length AT MOST k. After partitioning, each
 * subarray's values are changed to become the MAXIMUM value of that
 * subarray. Return the largest possible sum of the given array after
 * partitioning.
 *
 * Example:
 *  Input : arr = [1,15,7,9,2,5,10], k = 3
 *  Output: 84   ([15,15,15,9,10,10,10] -> 15*3 + 9 + 10*3 = 84)
 *
 * Constraints:
 *  1 <= arr.length <= 500, 0 <= arr[i] <= 10^9, 1 <= k <= arr.length
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: This is a 1-D DP where the only real decision at each
 * position is "how long is the partition that ENDS here" (bounded by
 * k). Define dp[i] = best achievable sum using arr[0..i-1] (first i
 * elements). To compute dp[i], try every possible length j (1..k) for
 * the LAST partition (arr[i-j..i-1]):
 *      dp[i] = max over j in [1,k] of  dp[i-j] + j * max(arr[i-j..i-1])
 * dp[0] = 0. Answer is dp[n].
 *
 * WHY THIS DOESN'T BLOW UP: for a fixed i, as j grows from 1 to k, we
 * can track the running maximum of the window arr[i-j..i-1]
 * incrementally (extend the window by one element to the left each
 * time j increases), so each dp[i] costs O(k) instead of O(k^2) — total
 * O(n*k), not O(n*k^2).
 *
 * WHY BRUTE FORCE FAILS: naively trying every possible way to place
 * partition boundaries is exponential (Catalan-like growth), because
 * without memoizing "best sum for the first i elements" the same
 * subproblems get recomputed for every different partition history
 * that reaches index i.
 * ============================================================
 */
public class P1043PartitionArrayForMaximumSum {

    // ── APPROACH 1: Brute Force Recursion (no memoization) ────────────
    // Time : O(k^n) exponential  |  Space: O(n) recursion depth
    // Try every partition length (1..k) at every recursive step.
    public int maxSumAfterPartitioningBruteForce(int[] arr, int k) {
        return solve(arr, 0, k);
    }

    private int solve(int[] arr, int start, int k) {
        if (start == arr.length) return 0;
        int best = 0;
        int max = 0;
        for (int len = 1; len <= k && start + len <= arr.length; len++) {
            max = Math.max(max, arr[start + len - 1]);
            best = Math.max(best, max * len + solve(arr, start + len, k));
        }
        return best;
    }

    // ── APPROACH 2: Optimal — bottom-up DP, O(n*k) ─────────────────────
    // Time : O(n*k)  |  Space: O(n)
    // TRICK: dp[i] = best sum for first i elements; for each i, scan the
    // last partition length j back from i, maintaining a running max of
    // that trailing window in O(1) per step instead of recomputing it.
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n = arr.length;
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int windowMax = 0;
            for (int j = 1; j <= k && j <= i; j++) {
                windowMax = Math.max(windowMax, arr[i - j]); // extend trailing window by one to the left
                dp[i] = Math.max(dp[i], dp[i - j] + windowMax * j);
            }
        }
        return dp[n];
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1043PartitionArrayForMaximumSum sol = new P1043PartitionArrayForMaximumSum();

        System.out.println(sol.maxSumAfterPartitioningBruteForce(new int[]{1, 15, 7, 9, 2, 5, 10}, 3)); // 84
        System.out.println(sol.maxSumAfterPartitioning(new int[]{1, 15, 7, 9, 2, 5, 10}, 3));            // 84

        System.out.println(sol.maxSumAfterPartitioningBruteForce(new int[]{1, 4, 1, 5, 7, 3, 6, 1, 9, 9, 3}, 4)); // 83
        System.out.println(sol.maxSumAfterPartitioning(new int[]{1, 4, 1, 5, 7, 3, 6, 1, 9, 9, 3}, 4));            // 83

        System.out.println(sol.maxSumAfterPartitioningBruteForce(new int[]{1}, 1)); // 1
        System.out.println(sol.maxSumAfterPartitioning(new int[]{1}, 1));            // 1
    }
}
