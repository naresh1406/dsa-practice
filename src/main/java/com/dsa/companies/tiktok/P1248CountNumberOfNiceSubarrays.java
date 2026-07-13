package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #1248 — Count Number of Nice Subarrays                [MEDIUM]
 * ============================================================
 * Given an array of integers `nums` and an integer `k`. A subarray is
 * called "nice" if there are exactly `k` odd numbers in it. Return the
 * number of nice sub-arrays.
 *
 * Example:
 *  Input : nums = [1,1,2,1,1], k = 3
 *  Output: 2   ([1,1,2,1] and [1,2,1,1])
 *
 * Constraints:
 *  1 <= nums.length <= 50,000
 *  1 <= nums[i] <= 10^5
 *  1 <= k <= nums.length
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT #1: Only parity matters. Replace every number with 1 if
 * odd, 0 if even. Now "exactly k odds in a subarray" is the same shape
 * as LC 560 "subarray sum equals k" — just count using a prefix count
 * of odd numbers instead of a prefix SUM.
 *
 * KEY INSIGHT #2 (the truly optimal trick): counting subarrays with an
 * EXACT count of something is hard to do with a plain sliding window
 * (windows aren't monotonic — growing the window can both gain and lose
 * "niceness"). But counting subarrays with AT MOST k odds IS monotonic
 * and sliding-window friendly. So:
 *
 *      exactly(k) = atMost(k) - atMost(k - 1)
 *
 * This is a very general trick: whenever "exactly K" is hard for a
 * sliding window but "at most K" (or "at least K") is easy, express the
 * exact-count answer as a difference of two easy monotonic counts.
 * ============================================================
 */
public class P1248CountNumberOfNiceSubarrays {

    // ── APPROACH 1: Brute Force — check every subarray ────────────────
    // Time : O(n^2)  |  Space: O(1)
    // For every start index, extend the end index, count odds directly.
    public int numberOfSubarraysBruteForce(int[] nums, int k) {
        int n = nums.length, count = 0;
        for (int i = 0; i < n; i++) {
            int odds = 0;
            for (int j = i; j < n; j++) {
                if (nums[j] % 2 == 1) odds++;
                if (odds == k) count++;
                if (odds > k) break; // odd count only grows as j grows, so we can stop early
            }
        }
        return count;
    }

    // ── APPROACH 2: Prefix count of odds + HashMap ─────────────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: same family as "subarray sum equals k" (LC 560), but the
    // "sum" being prefixed is the running COUNT OF ODD NUMBERS so far.
    // A subarray (i+1..j) has exactly k odds iff prefixOdds[j] - prefixOdds[i] == k.
    public int numberOfSubarraysPrefixCount(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); // empty prefix has 0 odds
        int odds = 0, result = 0;
        for (int num : nums) {
            if (num % 2 == 1) odds++;
            result += prefixCount.getOrDefault(odds - k, 0);
            prefixCount.merge(odds, 1, Integer::sum);
        }
        return result;
    }

    // ── APPROACH 3: Optimal — atMost(k) - atMost(k-1) sliding window ──
    // Time : O(n)  |  Space: O(1)
    // TRICK: exactly(k) = atMost(k) - atMost(k-1). atMost(k) counts
    // subarrays with AT MOST k odd numbers using a classic shrinking
    // window (monotonic, so two pointers work cleanly).
    public int numberOfSubarraysOptimal(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    private int atMost(int[] nums, int k) {
        if (k < 0) return 0;
        int left = 0, odds = 0, count = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] % 2 == 1) odds++;
            while (odds > k) {
                if (nums[left] % 2 == 1) odds--;
                left++;
            }
            // every subarray ending at `right` and starting at any index
            // in [left, right] has at most k odds
            count += right - left + 1;
        }
        return count;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1248CountNumberOfNiceSubarrays sol = new P1248CountNumberOfNiceSubarrays();
        int[] nums1 = {1, 1, 2, 1, 1};
        System.out.println(sol.numberOfSubarraysBruteForce(nums1, 3));   // 2
        System.out.println(sol.numberOfSubarraysPrefixCount(nums1, 3));  // 2
        System.out.println(sol.numberOfSubarraysOptimal(nums1, 3));      // 2

        int[] nums2 = {2, 4, 6};
        System.out.println(sol.numberOfSubarraysOptimal(nums2, 1));      // 0

        int[] nums3 = {2, 2, 2, 1, 2, 2, 1, 2, 2, 2};
        System.out.println(sol.numberOfSubarraysBruteForce(nums3, 2));   // 16
        System.out.println(sol.numberOfSubarraysPrefixCount(nums3, 2));  // 16
        System.out.println(sol.numberOfSubarraysOptimal(nums3, 2));      // 16
    }
}
