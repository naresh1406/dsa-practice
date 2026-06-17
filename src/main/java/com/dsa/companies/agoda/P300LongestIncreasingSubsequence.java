package com.dsa.companies.agoda;

import java.util.Arrays;

/**
 * ============================================================
 *  LC #300 — Longest Increasing Subsequence (LIS)        [MEDIUM]
 * ============================================================
 * Given an integer array nums, return the length of the longest
 * strictly increasing subsequence.
 *
 * Example:
 *  Input : nums = [10,9,2,5,3,7,101,18]
 *  Output: 4  ([2,3,7,101] or [2,5,7,101])
 *
 * Constraints:
 *  1 <= nums.length <= 2500
 *  -10^4 <= nums[i] <= 10^4
 *
 * FOLLOW-UP: O(n log n) algorithm.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: dp[i] = LIS ending at index i.
 *  dp[i] = max(dp[j] + 1) for all j < i where nums[j] < nums[i]
 *
 * TRICK (O(n log n)): Maintain a "tails" array where tails[i] is the
 * smallest tail element of all increasing subsequences of length i+1.
 * Binary search to find position to replace in tails.
 * Length of tails at the end = LIS length.
 *
 * PATIENCE SORT intuition: Like sorting cards into piles where each
 * pile's top is always increasing.
 * ============================================================
 */
public class P300LongestIncreasingSubsequence {

    // ── APPROACH 1: DP O(n²) ─────────────────────────────────────────
    // Time : O(n²)  |  Space: O(n)
    public int lengthOfLISnSquared(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1); // LIS ending at each index is at least 1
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

    // ── APPROACH 2: Optimal — Patience Sort / Binary Search O(n log n) ─
    // Time : O(n log n)  |  Space: O(n)
    // TRICK: tails[i] = smallest ending element of IS of length i+1.
    //        Binary search for the correct position to place nums[i].
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0; // Current LIS length

        for (int num : nums) {
            // Binary search: find leftmost position where tails[pos] >= num
            int lo = 0, hi = size;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (tails[mid] < num) lo = mid + 1;
                else hi = mid;
            }
            tails[lo] = num; // Replace or extend
            if (lo == size) size++; // Extended the sequence
        }
        return size;
    }

    // ── APPROACH 3: Using Arrays.binarySearch ────────────────────────
    // Time : O(n log n)  |  Space: O(n)
    public int lengthOfLISBinarySearch(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0;
        for (int num : nums) {
            int pos = Arrays.binarySearch(tails, 0, size, num);
            if (pos < 0) pos = -(pos + 1); // Insertion point
            tails[pos] = num;
            if (pos == size) size++;
        }
        return size;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P300LongestIncreasingSubsequence sol = new P300LongestIncreasingSubsequence();
        System.out.println(sol.lengthOfLIS(new int[]{10,9,2,5,3,7,101,18})); // 4
        System.out.println(sol.lengthOfLIS(new int[]{0,1,0,3,2,3}));         // 4
        System.out.println(sol.lengthOfLIS(new int[]{7,7,7,7,7,7,7}));       // 1
    }
}
