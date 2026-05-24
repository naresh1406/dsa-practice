package com.dsa.problems.arrays;

/**
 * ============================================================
 *  LC #11 — Container With Most Water              [MEDIUM]
 * ============================================================
 * Find two lines that hold the most water.
 *
 * Example: [1,8,6,2,5,4,8,3,7] → 49
 * ============================================================
 */
public class ContainerWithMostWater {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Try every pair of lines.
    // Time: O(n²)  |  Space: O(1)
    public int maxAreaBrute(int[] height) {
        int max = 0;
        for (int i = 0; i < height.length; i++)
            for (int j = i + 1; j < height.length; j++)
                max = Math.max(max, Math.min(height[i], height[j]) * (j - i));
        return max;
    }

    // ── Approach 2: Optimal — Two Pointers ───────────────────────────
    // Move the shorter wall inward — it's the only way to possibly find more water.
    // Time: O(n)  |  Space: O(1)
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1, max = 0;
        while (left < right) {
            max = Math.max(max, Math.min(height[left], height[right]) * (right - left));
            if (height[left] < height[right]) left++;
            else right--;
        }
        return max;
    }
}
