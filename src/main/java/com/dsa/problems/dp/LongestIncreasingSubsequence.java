package com.dsa.problems.dp;

import java.util.Arrays;

/**
 * ============================================================
 *  LC #300 — Longest Increasing Subsequence         [MEDIUM]
 * ============================================================
 * Return the length of the longest strictly increasing subsequence.
 *
 * Example: [10,9,2,5,3,7,101,18] → 4 ([2,3,7,101])
 * ============================================================
 */
public class LongestIncreasingSubsequence {

    // ── Approach 1: Brute Force — Recursion ──────────────────────────
    // For each element decide to include or skip it.
    // Time: O(2^n)  |  Space: O(n)
    public int lisBrute(int[] nums, int prev, int curr) {
        if (curr == nums.length) return 0;
        int taken = 0;
        if (prev == -1 || nums[curr] > nums[prev])
            taken = 1 + lisBrute(nums, curr, curr + 1);
        int skipped = lisBrute(nums, prev, curr + 1);
        return Math.max(taken, skipped);
    }

    // ── Approach 2: Better — Bottom-Up DP ────────────────────────────
    // dp[i] = length of LIS ending at index i.
    // Time: O(n²)  |  Space: O(n)
    public int lisDP(int[] nums) {
        int n = nums.length, max = 1;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++)
                if (nums[j] < nums[i]) dp[i] = Math.max(dp[i], dp[j] + 1);
            max = Math.max(max, dp[i]);
        }
        return max;
    }

    // ── Approach 3: Optimal — Patience Sorting (Binary Search) ───────
    // Maintain a sorted "tails" array where tails[i] = smallest tail
    // of all increasing subsequences of length i+1.
    // Time: O(n log n)  |  Space: O(n)
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int size = 0;
        for (int num : nums) {
            int lo = 0, hi = size;
            while (lo < hi) {
                int mid = (lo + hi) / 2;
                if (tails[mid] < num) lo = mid + 1;
                else hi = mid;
            }
            tails[lo] = num;
            if (lo == size) size++;
        }
        return size;
    }
}
