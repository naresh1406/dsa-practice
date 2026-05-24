package com.dsa.problems.arrays;

import java.util.HashSet;

/**
 * ============================================================
 *  LC #268 — Missing Number                         [EASY]
 * ============================================================
 * Given [0..n] with one number missing, find it.
 *
 * Example: [3,0,1] → 2  |  [9,6,4,2,3,5,7,0,1] → 8
 * ============================================================
 */
public class MissingNumber {

    // ── Approach 1: Brute Force — Sort ───────────────────────────────
    // Sort, then scan for the gap.
    // Time: O(n log n)  |  Space: O(1)
    public int missingNumberSort(int[] nums) {
        java.util.Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++)
            if (nums[i] != i) return i;
        return nums.length;
    }

    // ── Approach 2: Better — HashSet ─────────────────────────────────
    // Time: O(n)  |  Space: O(n)
    public int missingNumberSet(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int n : nums) set.add(n);
        for (int i = 0; i <= nums.length; i++)
            if (!set.contains(i)) return i;
        return -1;
    }

    // ── Approach 3: Better — Gauss Formula ───────────────────────────
    // expected sum = n*(n+1)/2; missing = expected - actual sum
    // Time: O(n)  |  Space: O(1)
    public int missingNumberGauss(int[] nums) {
        int n = nums.length, sum = n * (n + 1) / 2;
        for (int num : nums) sum -= num;
        return sum;
    }

    // ── Approach 4: Optimal — XOR ────────────────────────────────────
    // XOR all indices and all values; paired numbers cancel out.
    // Time: O(n)  |  Space: O(1)
    public int missingNumber(int[] nums) {
        int xor = nums.length;
        for (int i = 0; i < nums.length; i++) xor ^= i ^ nums[i];
        return xor;
    }
}
