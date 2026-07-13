package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #56 — Merge Intervals                                [MEDIUM]
 * ============================================================
 * Given an array of intervals where intervals[i] = [start, end],
 * merge all overlapping intervals and return an array of the
 * non-overlapping intervals that cover all the intervals in the input.
 *
 * Example:
 *  Input : [[1,3],[2,6],[8,10],[15,18]]
 *  Output: [[1,6],[8,10],[15,18]]
 *
 * Constraints:
 *  1 <= intervals.length <= 10^4, intervals[i].length == 2
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: two intervals can only overlap if they are "close" to
 * each other once everything is sorted by start time. Sorting first
 * collapses an all-pairs comparison problem into a single linear
 * sweep, because once sorted, any interval that could possibly merge
 * with the current running merged interval must be the very next one
 * in sorted order (if a later interval overlapped but a nearer one
 * didn't, the nearer one's start would have to be within the merged
 * range too — sorted order guarantees no such gap can hide an overlap).
 * ============================================================
 */
public class P56MergeIntervals {

    // ── APPROACH 1: Brute Force — repeatedly merge any overlapping pair ─
    // Time : O(n^3) worst case (n^2 pair scans * n passes until stable) | Space: O(n)
    // Keep scanning all pairs and merging on sight until a full pass makes no changes.
    public int[][] mergeBruteForce(int[][] intervals) {
        List<int[]> list = new ArrayList<>();
        for (int[] iv : intervals) list.add(iv.clone());

        boolean changed = true;
        while (changed) {
            changed = false;
            outer:
            for (int i = 0; i < list.size(); i++) {
                for (int j = i + 1; j < list.size(); j++) {
                    int[] a = list.get(i), b = list.get(j);
                    if (a[0] <= b[1] && b[0] <= a[1]) { // overlap
                        int[] merged = {Math.min(a[0], b[0]), Math.max(a[1], b[1])};
                        list.remove(j);
                        list.remove(i);
                        list.add(merged);
                        changed = true;
                        break outer;
                    }
                }
            }
        }
        list.sort((a, b) -> Integer.compare(a[0], b[0])); // stable presentation order (result set is unaffected)
        return list.toArray(new int[0][]);
    }

    // ── APPROACH 2: Sort by start + single linear sweep — optimal ─────
    // Time : O(n log n)  |  Space: O(n) for the output/sorted copy
    // TRICK: after sorting by start, the current merged interval only
    // ever needs to be compared against the NEXT interval in order.
    public int[][] mergeOptimal(int[][] intervals) {
        if (intervals.length == 0) return new int[0][];
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        int[] curr = sorted[0].clone();
        for (int i = 1; i < sorted.length; i++) {
            int[] next = sorted[i];
            if (next[0] <= curr[1]) {
                curr[1] = Math.max(curr[1], next[1]); // extend the merge
            } else {
                merged.add(curr);
                curr = next.clone();
            }
        }
        merged.add(curr);
        return merged.toArray(new int[0][]);
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P56MergeIntervals sol = new P56MergeIntervals();

        int[][] i1 = {{1,3},{2,6},{8,10},{15,18}};
        System.out.println(Arrays.deepToString(sol.mergeBruteForce(i1))); // [[1,6],[8,10],[15,18]]
        System.out.println(Arrays.deepToString(sol.mergeOptimal(i1)));    // [[1,6],[8,10],[15,18]]

        int[][] i2 = {{1,4},{4,5}};
        System.out.println(Arrays.deepToString(sol.mergeOptimal(i2))); // [[1,5]]

        int[][] i3 = {{1,4},{0,4}};
        System.out.println(Arrays.deepToString(sol.mergeOptimal(i3))); // [[0,4]]
    }
}
