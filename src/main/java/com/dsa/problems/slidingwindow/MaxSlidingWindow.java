package com.dsa.problems.slidingwindow;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================
 *  LC #239 — Sliding Window Maximum                 [HARD]
 * ============================================================
 * Given an integer array nums and a sliding window of size k,
 * return the max value in each window as it moves left to right.
 *
 * Example:
 *  Input : nums=[1,3,-1,-3,5,3,6,7], k=3
 *  Output: [3, 3, 5, 5, 6, 7]
 *
 * Approach: Monotonic Deque  →  O(n) time | O(k) space
 *  Deque stores INDICES of elements, kept in decreasing order of values.
 *  - Remove indices outside the window from the FRONT.
 *  - Remove smaller elements from the BACK (they can never be max).
 *  - Front of deque = index of max in current window.
 * ============================================================
 */
public class MaxSlidingWindow {

    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();  // stores indices

        for (int i = 0; i < n; i++) {
            // 1. Remove indices outside the window
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }
            // 2. Remove smaller elements from the back (useless candidates)
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);

            // 3. Record result once window is full
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }
}
