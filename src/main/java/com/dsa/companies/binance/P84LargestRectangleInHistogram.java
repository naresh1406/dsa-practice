package com.dsa.companies.binance;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================
 *  LC #84 — Largest Rectangle in Histogram                  [HARD]
 * ============================================================
 * Given an array of integers heights representing the histogram's bar
 * height where the width of each bar is 1, return the area of the
 * largest rectangle that can fit entirely under the histogram outline.
 *
 * Example:
 *  Input : heights = [2,1,5,6,2,3]
 *  Output: 10  (the rectangle formed by bars of height 5 and 6, width 2)
 *
 * Constraints:
 *  1 <= heights.length <= 10^5
 *  0 <= heights[i] <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Any candidate rectangle is limited by its SHORTEST bar.
 * So for every bar i, ask: "if bar i is the shortest bar in the
 * rectangle, how far left and right can the rectangle stretch before
 * hitting a shorter bar?" The answer for bar i is
 *   heights[i] * (distance to nearest strictly-shorter bar on the right
 *                 - distance to nearest strictly-shorter bar on the left - 1)
 * Maximizing this over all i gives the answer.
 *
 * TRICK: A monotonic INCREASING stack of indices computes "nearest
 * shorter bar on both sides" in a single left-to-right pass. While
 * scanning left to right, whenever the current bar is shorter than the
 * bar on top of the stack, the bar on top has just found its right
 * boundary (the current index) — pop it and finalize its rectangle.
 * Its left boundary is whatever index is now exposed underneath it on
 * the stack (or the very start of the array if the stack is empty).
 * Append one sentinel bar of height 0 at the end to flush everything
 * still on the stack.
 *
 * WHY BRUTE FORCE IS SLOW: expanding left/right from every bar to find
 * its limiting neighbors is O(n) per bar → O(n^2) total. The stack
 * computes both boundaries for every bar in amortized O(1).
 * ============================================================
 */
public class P84LargestRectangleInHistogram {

    // ── APPROACH 1: Brute Force — expand from each bar ────────────────
    // Time : O(n^2)  |  Space: O(1) extra
    // For every bar, treat it as the limiting (shortest) height and
    // expand left/right while neighboring bars are >= its height.
    public int largestRectangleAreaBrute(int[] heights) {
        int n = heights.length;
        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int height = heights[i];
            int left = i;
            while (left - 1 >= 0 && heights[left - 1] >= height) left--;
            int right = i;
            while (right + 1 < n && heights[right + 1] >= height) right++;
            maxArea = Math.max(maxArea, height * (right - left + 1));
        }
        return maxArea;
    }

    // ── APPROACH 2: Optimal — Monotonic Increasing Stack of Indices ───
    // Time : O(n)  |  Space: O(n)
    // TRICK: pop a bar exactly when its right boundary is found (the
    // first strictly-shorter bar to its right); its left boundary is
    // whatever remains exposed on the stack underneath it.
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Deque<Integer> stack = new ArrayDeque<>(); // indices, heights increasing bottom->top
        int maxArea = 0;

        for (int i = 0; i <= n; i++) {
            int h = (i == n) ? 0 : heights[i]; // sentinel flushes the stack at the end
            while (!stack.isEmpty() && heights[stack.peek()] >= h) {
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        return maxArea;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P84LargestRectangleInHistogram sol = new P84LargestRectangleInHistogram();

        System.out.println(sol.largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3})); // expected: 10
        System.out.println(sol.largestRectangleArea(new int[]{2, 4}));              // expected: 4
        System.out.println(sol.largestRectangleArea(new int[]{1, 1, 1, 1}));        // expected: 4

        System.out.println(sol.largestRectangleAreaBrute(new int[]{2, 1, 5, 6, 2, 3})); // expected: 10
        System.out.println(sol.largestRectangleAreaBrute(new int[]{2, 4}));              // expected: 4
    }
}
