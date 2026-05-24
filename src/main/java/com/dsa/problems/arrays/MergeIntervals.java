package com.dsa.problems.arrays;

import java.util.*;

/**
 * ============================================================
 *  LC #56 — Merge Intervals                         [MEDIUM]
 * ============================================================
 * Merge all overlapping intervals and return the result.
 *
 * Example: [[1,3],[2,6],[8,10],[15,18]] → [[1,6],[8,10],[15,18]]
 * ============================================================
 */
public class MergeIntervals {

    // ── Approach 1: Brute Force — O(n² log n) ────────────────────────
    // Repeatedly scan for any overlap and merge until none remain.
    // Time: O(n²)  |  Space: O(n)
    public int[][] mergeBrute(int[][] intervals) {
        List<int[]> list = new ArrayList<>(Arrays.asList(intervals));
        boolean merged = true;
        while (merged) {
            merged = false;
            for (int i = 0; i < list.size() - 1; i++) {
                for (int j = i + 1; j < list.size(); j++) {
                    int[] a = list.get(i), b = list.get(j);
                    if (a[1] >= b[0] && b[1] >= a[0]) {  // overlapping
                        list.set(i, new int[]{Math.min(a[0], b[0]), Math.max(a[1], b[1])});
                        list.remove(j); merged = true; break;
                    }
                }
            }
        }
        return list.toArray(new int[0][]);
    }

    // ── Approach 2: Optimal — Sort + Linear Merge ────────────────────
    // Sort by start. Merge if current.start <= prev.end.
    // Time: O(n log n)  |  Space: O(n)
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> result = new ArrayList<>();
        result.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            int[] last = result.get(result.size() - 1);
            if (intervals[i][0] <= last[1])
                last[1] = Math.max(last[1], intervals[i][1]);  // extend
            else
                result.add(intervals[i]);                       // no overlap
        }
        return result.toArray(new int[0][]);
    }
}
