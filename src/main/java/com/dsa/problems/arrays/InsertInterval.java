package com.dsa.problems.arrays;

import java.util.*;

/**
 * ============================================================
 *  LC #57 — Insert Interval                         [MEDIUM]
 * ============================================================
 * Insert newInterval into a sorted non-overlapping list and merge.
 *
 * Example: [[1,3],[6,9]], [2,5] → [[1,5],[6,9]]
 * ============================================================
 */
public class InsertInterval {

    // ── Approach 1: Brute Force — Add + Sort + Merge ─────────────────
    // Append the new interval, sort, then merge.
    // Time: O(n log n)  |  Space: O(n)
    public int[][] insertBrute(int[][] intervals, int[] newInterval) {
        List<int[]> list = new ArrayList<>(Arrays.asList(intervals));
        list.add(newInterval);
        list.sort((a, b) -> a[0] - b[0]);
        List<int[]> merged = new ArrayList<>();
        merged.add(list.get(0));
        for (int i = 1; i < list.size(); i++) {
            int[] last = merged.get(merged.size() - 1);
            if (list.get(i)[0] <= last[1]) last[1] = Math.max(last[1], list.get(i)[1]);
            else merged.add(list.get(i));
        }
        return merged.toArray(new int[0][]);
    }

    // ── Approach 2: Optimal — Single Pass Linear ─────────────────────
    // Three phases: before overlap | during overlap | after overlap.
    // Time: O(n)  |  Space: O(n)
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0, n = intervals.length;

        // Phase 1: intervals that end before newInterval starts
        while (i < n && intervals[i][1] < newInterval[0])
            result.add(intervals[i++]);

        // Phase 2: merge overlapping intervals
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        result.add(newInterval);

        // Phase 3: intervals that start after newInterval ends
        while (i < n) result.add(intervals[i++]);

        return result.toArray(new int[0][]);
    }
}
