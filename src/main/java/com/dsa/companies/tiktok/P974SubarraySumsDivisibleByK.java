package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #974 — Subarray Sums Divisible by K                   [MEDIUM]
 * ============================================================
 * Given an integer array `nums` and an integer `k`, return the number
 * of non-empty subarrays that have a sum divisible by `k`.
 *
 * Example:
 *  Input : nums = [4,5,0,-2,-3,1], k = 5
 *  Output: 7
 *
 * Constraints:
 *  1 <= nums.length <= 3*10^4
 *  -10^4 <= nums[i] <= 10^4, 2 <= k <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: this is LC 560's exact prefix-sum trick, but instead of
 * matching prefix sums that differ by a fixed k, we match prefix sums
 * that share the same REMAINDER mod k.
 *
 *      sum(nums[i..j]) % k == 0
 *  <=> (prefix[j+1] - prefix[i]) % k == 0
 *  <=> prefix[j+1] % k == prefix[i] % k
 *
 * So instead of a HashMap<prefixSum, count>, use a
 * HashMap<prefixSumModK, count> (or a fixed-size array of size k,
 * since remainders only range over [0, k-1]).
 *
 * GOTCHA: Java's `%` can return a NEGATIVE remainder for negative
 * operands (e.g. -3 % 5 == -3, not 2). Normalize with
 * `((sum % k) + k) % k` so equal-remainder subarrays are always
 * correctly matched.
 * ============================================================
 */
public class P974SubarraySumsDivisibleByK {

    // ── APPROACH 1: Brute Force — every subarray ───────────────────────
    // Time : O(n^2)  |  Space: O(1)
    public int subarraysDivByKBruteForce(int[] nums, int k) {
        int n = nums.length, count = 0;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += nums[j];
                if (sum % k == 0) count++;
            }
        }
        return count;
    }

    // ── APPROACH 2 (optimal): Prefix sum mod k + array/HashMap ─────────
    // Time : O(n)  |  Space: O(k)
    // TRICK: two prefix sums with the SAME remainder mod k mean the
    // subarray between them sums to a multiple of k. Use an array of
    // size k (remainders are bounded) instead of an unbounded HashMap.
    public int subarraysDivByKOptimal(int[] nums, int k) {
        int[] remainderFreq = new int[k];
        remainderFreq[0] = 1; // empty prefix
        int sum = 0, count = 0;
        for (int num : nums) {
            sum += num;
            int remainder = ((sum % k) + k) % k; // normalize negative remainders
            count += remainderFreq[remainder];
            remainderFreq[remainder]++;
        }
        return count;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P974SubarraySumsDivisibleByK sol = new P974SubarraySumsDivisibleByK();
        int[] nums1 = {4, 5, 0, -2, -3, 1};
        System.out.println(sol.subarraysDivByKBruteForce(nums1, 5)); // 7
        System.out.println(sol.subarraysDivByKOptimal(nums1, 5));    // 7

        int[] nums2 = {5};
        System.out.println(sol.subarraysDivByKOptimal(nums2, 9));    // 0

        int[] nums3 = {-1, 2, 9};
        System.out.println(sol.subarraysDivByKBruteForce(nums3, 2)); // matches optimal
        System.out.println(sol.subarraysDivByKOptimal(nums3, 2));
    }
}
