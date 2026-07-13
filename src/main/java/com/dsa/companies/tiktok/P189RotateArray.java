package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #189 — Rotate Array                                  [MEDIUM]
 * ============================================================
 * Given an array nums, rotate it to the right by k steps, in place.
 *
 * Example:
 *  Input : nums = [1,2,3,4,5,6,7], k = 3
 *  Output: [5,6,7,1,2,3,4]
 *
 * Constraints:
 *  1 <= nums.length <= 10^5, 0 <= k <= 10^5
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: three in-place reversals implement a rotation without
 * any extra array. Reversing the WHOLE array flips global order (the
 * last k elements land up front, but internally reversed); reversing
 * each of the two resulting segments locally un-reverses their
 * internal order while preserving the new global placement. This is
 * a classic "reverse trick" identity: rotate_right(A, k) ==
 * reverse(reverse(A[0..n-k-1]) + reverse(A[n-k..n-1])).
 * ============================================================
 */
public class P189RotateArray {

    // ── APPROACH 1: Brute Force — rotate one step at a time, k times ──
    // Time : O(n * k)  |  Space: O(1)
    public void rotateBruteForce(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        for (int iter = 0; iter < k; iter++) {
            int last = nums[n - 1];
            for (int i = n - 1; i > 0; i--) nums[i] = nums[i - 1];
            nums[0] = last;
        }
    }

    // ── APPROACH 2: Extra array — place each element at its rotated slot ─
    // Time : O(n)  |  Space: O(n)
    public void rotateExtraArray(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        int[] rotated = new int[n];
        for (int i = 0; i < n; i++) rotated[(i + k) % n] = nums[i];
        System.arraycopy(rotated, 0, nums, 0, n);
    }

    // ── APPROACH 3: Three reversals — optimal, O(1) extra space ────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: reverse whole array, then reverse the first k, then the rest.
    public void rotateOptimal(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int lo, int hi) {
        while (lo < hi) {
            int tmp = nums[lo]; nums[lo] = nums[hi]; nums[hi] = tmp;
            lo++; hi--;
        }
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P189RotateArray sol = new P189RotateArray();

        int[] n1 = {1,2,3,4,5,6,7};
        sol.rotateBruteForce(n1, 3);
        System.out.println(Arrays.toString(n1)); // [5,6,7,1,2,3,4]

        int[] n2 = {1,2,3,4,5,6,7};
        sol.rotateExtraArray(n2, 3);
        System.out.println(Arrays.toString(n2)); // [5,6,7,1,2,3,4]

        int[] n3 = {1,2,3,4,5,6,7};
        sol.rotateOptimal(n3, 3);
        System.out.println(Arrays.toString(n3)); // [5,6,7,1,2,3,4]

        int[] n4 = {-1,-100,3,99};
        sol.rotateOptimal(n4, 2);
        System.out.println(Arrays.toString(n4)); // [3,99,-1,-100]
    }
}
