package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #560 — Subarray Sum Equals K                          [MEDIUM]
 * ============================================================
 * Given an array of integers `nums` and an integer `k`, return the
 * total number of subarrays whose sum equals `k`.
 *
 * Example:
 *  Input : nums = [1,2,3], k = 3
 *  Output: 2   ([1,2] and [3])
 *
 * Constraints:
 *  1 <= nums.length <= 2*10^4
 *  -1000 <= nums[i] <= 1000, -10^7 <= k <= 10^7
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: negative numbers are allowed, so a sliding window is
 * NOT valid here (growing the window doesn't monotonically grow the
 * sum). Instead, use prefix sums.
 *
 * Let prefix[i] = sum(nums[0..i-1]). Then:
 *      sum(nums[i..j]) == k   <=>   prefix[j+1] - prefix[i] == k
 *
 * So for every index, if we know how many EARLIER prefix sums equal
 * (currentPrefix - k), we know how many subarrays ending here sum to
 * k. A running HashMap<prefixSum, count> makes this O(1) per index.
 * Seed the map with {0: 1} to correctly count subarrays that start
 * at index 0 (prefix - k == 0 case).
 * ============================================================
 */
public class P560SubarraySumEqualsK {

    // ── APPROACH 1: Brute Force — every subarray ───────────────────────
    // Time : O(n^2)  |  Space: O(1)
    public int subarraySumBruteForceN2(int[] nums, int k) {
        int n = nums.length, count = 0;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += nums[j];
                if (sum == k) count++;
            }
        }
        return count;
    }

    // ── APPROACH 2 (optimal): Prefix sum + HashMap ─────────────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: prefix[j] - prefix[i] == k  <=>  prefix[i] == prefix[j] - k.
    // A running frequency map of prefix sums seen so far lets each index
    // answer "how many earlier subarrays close out to exactly k here?"
    // in O(1).
    public int subarraySumOptimal(int[] nums, int k) {
        Map<Integer, Integer> prefixFreq = new HashMap<>();
        prefixFreq.put(0, 1); // empty prefix
        int sum = 0, count = 0;
        for (int num : nums) {
            sum += num;
            count += prefixFreq.getOrDefault(sum - k, 0);
            prefixFreq.merge(sum, 1, Integer::sum);
        }
        return count;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P560SubarraySumEqualsK sol = new P560SubarraySumEqualsK();
        int[] nums1 = {1, 2, 3};
        System.out.println(sol.subarraySumBruteForceN2(nums1, 3)); // 2
        System.out.println(sol.subarraySumOptimal(nums1, 3));      // 2

        int[] nums2 = {1, 1, 1};
        System.out.println(sol.subarraySumBruteForceN2(nums2, 2)); // 2
        System.out.println(sol.subarraySumOptimal(nums2, 2));      // 2

        int[] nums3 = {1, -1, 0};
        System.out.println(sol.subarraySumOptimal(nums3, 0));      // 3
    }
}
