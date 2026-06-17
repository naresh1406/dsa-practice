package com.dsa.companies.agoda;

import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================
 *  LC #560 — Subarray Sum Equals K                        [MEDIUM]
 * ============================================================
 * Given an integer array nums and an integer k, return the total number
 * of subarrays whose sum equals to k.
 *
 * Example:
 *  Input : nums=[1,1,1], k=2
 *  Output: 2  ([1,1] at [0,1] and [1,2])
 *
 * Constraints:
 *  1 <= nums.length <= 2*10^4
 *  -1000 <= nums[i] <= 1000
 *  -10^7 <= k <= 10^7
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Prefix sum + HashMap.
 * prefixSum[i] = sum of nums[0..i-1].
 * Subarray [j..i] sum = prefixSum[i] - prefixSum[j].
 * We want prefixSum[i] - prefixSum[j] = k
 *    → prefixSum[j] = prefixSum[i] - k
 *
 * TRICK: As we compute prefix sum, check how many previous prefix sums
 * equal (currentSum - k). HashMap stores prefix_sum → count.
 * Initialize map with {0:1} for subarrays starting from index 0.
 *
 * NOTE: Sliding window WON'T work here because of negative numbers.
 * Only prefix sum + HashMap is O(n).
 * ============================================================
 */
public class P560SubarraySumEqualsK {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Try every subarray.
    // Time : O(n²)  |  Space: O(1)
    public int subarraySumBrute(int[] nums, int k) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum == k) count++;
            }
        }
        return count;
    }

    // ── APPROACH 2: Optimal — Prefix Sum + HashMap ────────────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: For each position, find how many previous prefix sums
    //        equal (currentSum - k). That's the count of subarrays ending here.
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); // Empty prefix (sum=0) seen once

        int count = 0, prefixSum = 0;
        for (int num : nums) {
            prefixSum += num;
            // subarrays ending here with sum = k
            count += prefixCount.getOrDefault(prefixSum - k, 0);
            prefixCount.merge(prefixSum, 1, Integer::sum);
        }
        return count;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P560SubarraySumEqualsK sol = new P560SubarraySumEqualsK();
        System.out.println(sol.subarraySum(new int[]{1, 1, 1}, 2));        // 2
        System.out.println(sol.subarraySum(new int[]{1, 2, 3}, 3));        // 2 ([1,2] and [3])
        System.out.println(sol.subarraySum(new int[]{1, -1, 1}, 1));       // 3
        System.out.println(sol.subarraySum(new int[]{-1, -1, 1}, 0));      // 1
    }
}
