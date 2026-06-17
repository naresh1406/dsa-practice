package com.dsa.companies.binance;

import java.util.Arrays;

/**
 * ============================================================
 *  LC #300 — Longest Increasing Subsequence                [MEDIUM]
 * ============================================================
 * Given an integer array nums, return the length of the longest STRICTLY
 * increasing subsequence (elements need not be contiguous, but must keep
 * relative order).
 *
 * Example:
 *  Input : nums = [10,9,2,5,3,7,101,18]
 *  Output: 4   ([2,3,7,101] or [2,3,7,18])
 *
 * Constraints:
 *  1 <= nums.length <= 2500,  -10^4 <= nums[i] <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: define dp[i] = length of the LIS that ENDS exactly at
 * index i. Then dp[i] = 1 + max(dp[j]) over every j < i with
 * nums[j] < nums[i] (or just 1 if no such j exists). The answer is
 * max(dp).
 *
 * WHY BRUTE FORCE FAILS: enumerating every subsequence is 2^n; even the
 * "smart" recursive include/exclude version recomputes the same
 * (index, last-taken-value) states repeatedly without memoization.
 *
 * O(n log n) TRICK (patience sorting): maintain an array `tails` where
 * tails[k] = the SMALLEST possible tail value of any increasing
 * subsequence of length k+1 found so far. Critically:
 *   1. `tails` is always sorted ascending (provable by induction), so we
 *      can binary search it.
 *   2. `tails` is NOT necessarily an actual subsequence of nums — it's a
 *      record of "best possible last values" for each length, mixed
 *      across different candidate subsequences. Only its LENGTH at the
 *      end is meaningful, not its contents.
 * For each new number x: binary-search for the leftmost tail >= x.
 *   - If found at position p, replace tails[p] = x (we found an
 *     equally-long subsequence ending in a smaller value, which is
 *     strictly more "extensible" going forward — never worse, possibly
 *     better).
 *   - If not found (x is bigger than every tail), append x — we just
 *     extended the longest subsequence found so far by one.
 * Why this is valid: replacing a tail with a smaller value can only help
 * future extensions (smaller tail = easier for a later number to beat
 * it), and it never invalidates a previously-counted length because we
 * only ever overwrite, never shrink, the array.
 * ============================================================
 */
public class P300LongestIncreasingSubsequence {

    // ── APPROACH 1: Brute Force — recursive include/exclude ────────────
    // At each index, either skip it, or take it (if it extends the
    // current subsequence) and recurse on the rest.
    // Time : O(2^n)  |  Space: O(n) recursion depth
    public int lengthOfLISBrute(int[] nums) {
        return bruteRec(nums, 0, Integer.MIN_VALUE);
    }

    private int bruteRec(int[] nums, int index, int prevValue) {
        if (index == nums.length) return 0;
        // option 1: skip nums[index]
        int skip = bruteRec(nums, index + 1, prevValue);
        // option 2: take nums[index] if it keeps the sequence increasing
        int take = 0;
        if (nums[index] > prevValue) {
            take = 1 + bruteRec(nums, index + 1, nums[index]);
        }
        return Math.max(skip, take);
    }

    // ── APPROACH 2: O(n²) DP ────────────────────────────────────────────
    // Time : O(n²)  |  Space: O(n)
    // TRICK: dp[i] = length of LIS ending exactly at i.
    public int lengthOfLISDp(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;
        int[] dp = new int[n];
        Arrays.fill(dp, 1); // every element is an LIS of length 1 by itself
        int maxLen = 1;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }
        return maxLen;
    }

    // ── APPROACH 3: Optimal — O(n log n) patience sorting ───────────────
    // Time : O(n log n)  |  Space: O(n)
    // TRICK: tails[k] = smallest tail value of any increasing subsequence
    // of length k+1 seen so far. Binary search keeps tails sorted, and
    // its FINAL LENGTH (not contents) is the LIS length.
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0; // number of valid entries in tails

        for (int x : nums) {
            int lo = 0, hi = size; // search within the valid prefix
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (tails[mid] < x) {
                    lo = mid + 1;
                } else {
                    hi = mid; // tails[mid] >= x, narrow down
                }
            }
            tails[lo] = x;
            if (lo == size) size++; // x extended the longest sequence so far
        }
        return size;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P300LongestIncreasingSubsequence sol = new P300LongestIncreasingSubsequence();

        int[] n1 = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println(sol.lengthOfLISBrute(n1)); // expected: 4
        System.out.println(sol.lengthOfLISDp(n1));     // expected: 4
        System.out.println(sol.lengthOfLIS(n1));       // expected: 4

        int[] n2 = {0, 1, 0, 3, 2, 3};
        System.out.println(sol.lengthOfLIS(n2));       // expected: 4

        int[] n3 = {7, 7, 7, 7, 7, 7, 7};
        System.out.println(sol.lengthOfLIS(n3));       // expected: 1 (strictly increasing)
    }
}
