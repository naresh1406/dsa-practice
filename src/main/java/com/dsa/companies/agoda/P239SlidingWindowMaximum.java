package com.dsa.companies.agoda;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * ============================================================
 *  LC #239 — Sliding Window Maximum                        [HARD]
 * ============================================================
 * Given array nums and integer k, return an array of the maximum
 * value in each sliding window of size k.
 *
 * Example:
 *  Input : nums=[3,1,-1,-3,5,3,6,7], k=3
 *  Output: [3,3,5,5,6,7]
 *
 * Constraints:
 *  1 <= nums.length <= 10^5
 *  -10^4 <= nums[i] <= 10^4
 *  1 <= k <= nums.length
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Monotonic Decreasing Deque — store INDICES.
 * The deque front always holds the index of the current window max.
 *
 * TRICK:
 *  1. Remove indices that are out of window from FRONT.
 *  2. Remove from BACK all indices whose values are <= current
 *     (they can never be the max while current element is in window).
 *  3. Deque front = current window max index.
 *
 * PATTERN: Monotonic deque for sliding window extremes.
 *          Deque stores indices (not values) for range checking.
 * ============================================================
 */
public class P239SlidingWindowMaximum {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Time : O(n*k)  |  Space: O(1) extra
    public int[] maxSlidingWindowBrute(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        for (int i = 0; i <= n - k; i++) {
            int max = nums[i];
            for (int j = i + 1; j < i + k; j++) {
                max = Math.max(max, nums[j]);
            }
            result[i] = max;
        }
        return result;
    }

    // ── APPROACH 2: Optimal — Monotonic Deque ────────────────────────
    // Time : O(n)  |  Space: O(k)
    // TRICK: Deque stores indices in decreasing order of nums values.
    //        Front of deque = index of max in current window.
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>(); // Stores indices

        for (int i = 0; i < n; i++) {
            // 1. Remove indices that are out of current window
            while (!dq.isEmpty() && dq.peekFirst() < i - k + 1) {
                dq.pollFirst();
            }
            // 2. Remove from back all smaller elements (they can't be window max)
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                dq.pollLast();
            }
            dq.offerLast(i);

            // 3. Start recording result once first full window is formed
            if (i >= k - 1) {
                result[i - k + 1] = nums[dq.peekFirst()];
            }
        }
        return result;
    }

    // ── APPROACH 3: Block Decomposition ──────────────────────────────
    // Time : O(n)  |  Space: O(n)
    // Precompute left-max and right-max for each block of size k.
    public int[] maxSlidingWindowBlock(int[] nums, int k) {
        int n = nums.length;
        int[] left = new int[n], right = new int[n];
        // left[i] = max from start of block to i
        // right[i] = max from i to end of block
        for (int i = 0; i < n; i++) {
            left[i] = (i % k == 0) ? nums[i] : Math.max(left[i - 1], nums[i]);
        }
        for (int i = n - 1; i >= 0; i--) {
            right[i] = (i % k == k - 1 || i == n - 1) ? nums[i] : Math.max(right[i + 1], nums[i]);
        }
        int[] result = new int[n - k + 1];
        for (int i = 0; i <= n - k; i++) {
            result[i] = Math.max(right[i], left[i + k - 1]);
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P239SlidingWindowMaximum sol = new P239SlidingWindowMaximum();
        System.out.println(Arrays.toString(
            sol.maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7}, 3))); // [3,3,5,5,6,7]
        System.out.println(Arrays.toString(
            sol.maxSlidingWindow(new int[]{3,1,-1,-3,5,3,6,7}, 3))); // [3,1,5,5,6,7]
        System.out.println(Arrays.toString(
            sol.maxSlidingWindow(new int[]{1}, 1)));                   // [1]
    }
}
