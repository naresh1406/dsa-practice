package com.dsa.problems.arrays;

import java.util.Arrays;

/**
 * ============================================================
 *  LC #435 — Non-overlapping Intervals              [MEDIUM]
 * ============================================================
 * Find the minimum number of intervals to REMOVE to make the
 * rest non-overlapping.
 *
 * Example: [[1,2],[2,3],[3,4],[1,3]] → 1 (remove [1,3])
 * ============================================================
 */
public class NonOverlappingIntervals {

    // ── Approach 1: Brute Force — Try all subsets ────────────────────
    // Check every subset; find the largest non-overlapping set.
    // Time: O(2^n * n)  |  Space: O(n) — only feasible for tiny inputs

    // ── Approach 2: Optimal — Greedy (sort by end time) ──────────────
    // Always keep the interval that ends earliest (leaves most room).
    // Count how many we remove = total - kept.
    // Time: O(n log n)  |  Space: O(1)
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]); // sort by end time
        int kept = 1, lastEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] >= lastEnd) { kept++; lastEnd = intervals[i][1]; }
        }
        return intervals.length - kept;
    }
}
