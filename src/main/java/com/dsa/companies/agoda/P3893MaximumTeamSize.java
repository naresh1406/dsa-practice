package com.dsa.companies.agoda;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * ============================================================
 *  LC #3893 — Maximum Team Size with Overlapping Intervals [MEDIUM]
 * ============================================================
 * You are given a 2D integer array intervals where intervals[i] = [start_i, end_i]
 * represents the availability period of the i-th person. A team is a group
 * of people who are ALL available at the same time (their intervals must
 * all overlap at some common point). Return the maximum team size.
 *
 * Example:
 *  Input : intervals = [[1,4],[2,6],[3,5]]
 *  Output: 3  (all three overlap at time 3, 4, or 5)
 *
 *  Input : intervals = [[1,2],[3,4]]
 *  Output: 1  (no overlapping intervals)
 *
 * Constraints:
 *  1 <= intervals.length <= 10^5
 *  1 <= start_i <= end_i <= 10^9
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Maximum team size = maximum number of intervals that
 * overlap at ANY single point in time.
 * This is the classic "Meeting Rooms II" / "Maximum Overlap" problem.
 *
 * TRICK 1 (Coordinate Compression / Event Sweep):
 * Create events: +1 at start, -1 at end+1. Sort events. Sweep and track max.
 *
 * TRICK 2 (Sort starts + MinHeap of ends):
 * Sort by start time. Use a min-heap to track active end times.
 * Pop from heap when interval ends before new one starts.
 * Max heap size = max overlap.
 *
 * PATTERN: Interval overlap counting = sweep line / event-based approach.
 * ============================================================
 */
public class P3893MaximumTeamSize {

    // ── APPROACH 1: Brute Force — Check Every Point ───────────────────
    // Time : O(n * maxVal)  |  Space: O(1)
    public int maximumTeamSizeBrute(int[][] intervals) {
        int maxEnd = 0;
        for (int[] iv : intervals) maxEnd = Math.max(maxEnd, iv[1]);

        int maxTeam = 0;
        for (int t = 1; t <= maxEnd; t++) {
            int count = 0;
            for (int[] iv : intervals) {
                if (iv[0] <= t && t <= iv[1]) count++;
            }
            maxTeam = Math.max(maxTeam, count);
        }
        return maxTeam;
    }

    // ── APPROACH 2: Sweep Line with Events ────────────────────────────
    // Time : O(n log n)  |  Space: O(n)
    // TRICK: +1 at start, -1 at (end+1). Sort events. Sweep and track max.
    public int maximumTeamSizeSweep(int[][] intervals) {
        int[][] events = new int[2 * intervals.length][2];
        int idx = 0;
        for (int[] iv : intervals) {
            events[idx++] = new int[]{iv[0], 1};   // Start: +1 person
            events[idx++] = new int[]{iv[1] + 1, -1}; // End+1: -1 person
        }
        // Sort by time; if same time, process removals before additions (or vice versa)
        Arrays.sort(events, (a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);

        int maxTeam = 0, current = 0;
        for (int[] e : events) {
            current += e[1];
            maxTeam = Math.max(maxTeam, current);
        }
        return maxTeam;
    }

    // ── APPROACH 3: Optimal — Sort by Start + MinHeap of Ends ─────────
    // Time : O(n log n)  |  Space: O(n)
    // TRICK: MinHeap tracks active intervals' end times.
    //        Pop expired ends, current heap size = current overlap.
    public int maximumTeamSize(int[][] intervals) {
        // Sort by start time
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // Min-heap of end times (active intervals)
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        int maxTeam = 0;

        for (int[] iv : intervals) {
            // Remove intervals that ended before current starts
            while (!heap.isEmpty() && heap.peek() < iv[0]) {
                heap.poll();
            }
            heap.offer(iv[1]);
            maxTeam = Math.max(maxTeam, heap.size());
        }
        return maxTeam;
    }

    // ── APPROACH 4: Sort Starts & Ends Separately (Cleanest) ──────────
    // Time : O(n log n)  |  Space: O(n)
    // TRICK: Classic two-pointer on sorted starts and ends arrays.
    public int maximumTeamSizeTwoPointer(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n], ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);

        int maxTeam = 0, active = 0, endPtr = 0;
        for (int s : starts) {
            // Process all intervals that ended before s
            while (ends[endPtr] < s) { endPtr++; active--; }
            active++;
            maxTeam = Math.max(maxTeam, active);
        }
        return maxTeam;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P3893MaximumTeamSize sol = new P3893MaximumTeamSize();
        System.out.println(sol.maximumTeamSize(new int[][]{{1,4},{2,6},{3,5}})); // 3
        System.out.println(sol.maximumTeamSize(new int[][]{{1,2},{3,4}}));       // 1
        System.out.println(sol.maximumTeamSize(new int[][]{{1,10},{2,5},{3,7},{6,9}})); // 4
    }
}
