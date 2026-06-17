package com.dsa.companies.binance;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================
 *  BINANCE VARIATION — Maximum Sum Subarray of Size K       [EASY]
 * ============================================================
 * Given an integer array nums and a positive integer k, find the maximum
 * sum of any contiguous subarray of exactly size k.
 *
 * Example:
 *  Input : nums=[2,1,5,1,3,2], k=3
 *  Output: 9   (subarray [5,1,3])
 *
 * Constraints:
 *  1 <= k <= nums.length <= 10^5
 *  -10^4 <= nums[i] <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: A fixed-size window's sum only changes by two terms when
 * it slides one step right: it gains nums[right] and loses nums[left].
 * There's no need to re-sum all k elements every time — maintain a
 * running sum and update it in O(1) per step.
 *
 * BRUTE FORCE PITFALL: re-summing every window from scratch is O(n*k).
 * For large k (close to n) this degrades to O(n^2).
 *
 * FOLLOW-UP — "what if K is dynamic and elements can be negative?"
 * If the window size itself is variable (e.g. "subarray of length AT MOST
 * k"), the classic two-pointer/expand-shrink trick (used for positive-only
 * arrays, e.g. LC 713) breaks down: that trick relies on sum growing
 * monotonically as the window grows, so shrinking from the left when the
 * sum is "too something" makes sense. With negative numbers, adding more
 * elements can *decrease* the sum, so "shrink window" no longer has a
 * monotonic signal to react to.
 *
 * TRICK for "max sum subarray of length <= k" with negatives allowed:
 * Use prefix sums: sum(j+1..i) = prefixSum[i] - prefixSum[j].
 * For each i, we want the SMALLEST prefixSum[j] among the last k+1 valid
 * j's (j in [i-k, i-1]) — that maximizes prefixSum[i] - prefixSum[j].
 * Maintaining the minimum of a sliding window of prefix sums is exactly
 * the "sliding window minimum" problem → solved with a monotonic
 * increasing deque of (prefixSum, index) pairs, evicting indices that
 * fall outside the trailing k+1 window and popping from the back any
 * prefix sum >= the new one (it can never be the answer again).
 * This restores O(n) time even with negative numbers and a length cap.
 * ============================================================
 */
public class MaxSumSubarrayOfSizeK {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Recompute the sum of every window of size k from scratch.
    // Time : O(n*k)  |  Space: O(1)
    public int maxSumBrute(int[] nums, int k) {
        int n = nums.length;
        int best = Integer.MIN_VALUE;
        for (int start = 0; start + k <= n; start++) {
            int sum = 0;
            for (int j = start; j < start + k; j++) sum += nums[j];
            best = Math.max(best, sum);
        }
        return best;
    }

    // ── APPROACH 2: Optimal — Fixed Sliding Window ────────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: maintain a running window sum; add the incoming element,
    // subtract the outgoing element once the window reaches size k.
    public int maxSum(int[] nums, int k) {
        int windowSum = 0, best = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            windowSum += nums[i];
            if (i >= k - 1) {
                best = Math.max(best, windowSum);
                windowSum -= nums[i - k + 1];
            }
        }
        return best;
    }

    // ── FOLLOW-UP: Dynamic K (length <= k), negatives allowed ─────────
    // Time : O(n)  |  Space: O(k)
    // TRICK: prefix sums + monotonic increasing deque of (prefixSum, idx).
    // answer for ending index i = prefixSum[i] - min(prefixSum[j]) for
    // valid j in the trailing window [i-k, i-1].
    public int maxSumSubarrayAtMostK(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];

        // deque holds indices into `prefix`, prefix values strictly increasing front→back
        Deque<Integer> deque = new ArrayDeque<>();
        deque.offer(0); // prefix[0] = 0, representing "empty prefix"

        long best = Long.MIN_VALUE;
        for (int i = 1; i <= n; i++) {
            // evict indices that fall outside the trailing k+1 window [i-k, i-1]
            while (!deque.isEmpty() && deque.peekFirst() < i - k) deque.pollFirst();

            // the front of the deque holds the minimum prefix sum in range — best subtractor
            best = Math.max(best, prefix[i] - prefix[deque.peekFirst()]);

            // maintain increasing order: pop any tail entries with prefix >= current
            // (they can never beat prefix[i] as a future minimum)
            while (!deque.isEmpty() && prefix[deque.peekLast()] >= prefix[i]) deque.pollLast();
            deque.offerLast(i);
        }
        return (int) best;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        MaxSumSubarrayOfSizeK sol = new MaxSumSubarrayOfSizeK();

        System.out.println(sol.maxSumBrute(new int[]{2, 1, 5, 1, 3, 2}, 3)); // expected: 9
        System.out.println(sol.maxSum(new int[]{2, 1, 5, 1, 3, 2}, 3));      // expected: 9
        System.out.println(sol.maxSum(new int[]{2, 3, 4, 1, 5}, 2));         // expected: 7 ([3,4])

        // negatives, length <= k
        System.out.println(sol.maxSumSubarrayAtMostK(new int[]{-2, 5, -1, 3, -4, 2}, 3)); // expected: 7 ([5,-1,3])
        System.out.println(sol.maxSumSubarrayAtMostK(new int[]{-1, -2, -3}, 2));            // expected: -1 (best is [-1] alone)
    }
}
