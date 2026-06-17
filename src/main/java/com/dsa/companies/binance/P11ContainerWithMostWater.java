package com.dsa.companies.binance;

/**
 * ============================================================
 *  LC #11 — Container With Most Water                     [MEDIUM]
 * ============================================================
 * You are given an integer array `height` of length n. There are n
 * vertical lines drawn such that the two endpoints of the i-th line are
 * (i, 0) and (i, height[i]). Find two lines that, together with the
 * x-axis, form a container that holds the most water. Return the
 * maximum amount of water a container can store.
 *
 * Note: you may not slant the container — water held between i and j
 * is bounded by the SHORTER of the two lines.
 *
 * Example:
 *  Input : height = [1,8,6,2,5,4,8,3,7]
 *  Output: 49  (lines at index 1 (h=8) and index 8 (h=7); width=7, height=min(8,7)=7 → 49)
 *
 * Constraints:
 *  2 <= height.length <= 10^5
 *  0 <= height[i] <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: area(i, j) = min(height[i], height[j]) * (j - i).
 * Brute force checks all O(n^2) pairs. To do better, start with the
 * WIDEST possible container (i=0, j=n-1) and shrink inward.
 *
 * TRICK: At each step, move the pointer at the SHORTER line inward.
 * Why is it safe to discard the shorter line's current pairing with
 * everything else?  Because the shorter line is the bottleneck — any
 * container using it has area <= height[shorter] * width, and width is
 * already at its current max for that index. Moving the TALLER pointer
 * inward only shrinks the width while the height bound stays capped by
 * the same shorter line (or gets worse) — a strictly dominated move.
 * Moving the SHORTER pointer inward is the only move that has a chance
 * of increasing the bounding height, which is the only way to possibly
 * beat the current area despite the smaller width.
 * ============================================================
 */
public class P11ContainerWithMostWater {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Check every pair (i, j), compute area, track the max.
    // Time : O(n^2)  |  Space: O(1)
    public int maxAreaBrute(int[] height) {
        int maxArea = 0;
        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int area = Math.min(height[i], height[j]) * (j - i);
                maxArea = Math.max(maxArea, area);
            }
        }
        return maxArea;
    }

    // ── APPROACH 2: Optimal — Two Pointers ────────────────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: Always move the pointer at the shorter line inward — it's
    // the bottleneck, so keeping it can never help; moving the taller
    // pointer instead is a strictly worse trade (width drops, height
    // bound can't improve).
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int width = right - left;
            int boundingHeight = Math.min(height[left], height[right]);
            maxArea = Math.max(maxArea, boundingHeight * width);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P11ContainerWithMostWater sol = new P11ContainerWithMostWater();

        int[] h1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(sol.maxAreaBrute(h1)); // expected: 49
        System.out.println(sol.maxArea(h1));      // expected: 49

        int[] h2 = {1, 1};
        System.out.println(sol.maxArea(h2));      // expected: 1

        int[] h3 = {4, 3, 2, 1, 4};
        System.out.println(sol.maxArea(h3));      // expected: 16
    }
}
