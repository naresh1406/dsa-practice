package com.dsa.problems.arrays;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * ============================================================
 *  LC #253 — Meeting Rooms II                       [MEDIUM]
 * ============================================================
 * Find the minimum number of conference rooms required.
 *
 * Example: [[0,30],[5,10],[15,20]] → 2
 * ============================================================
 */
public class MeetingRoomsII {

    // ── Approach 1: Brute Force — Chronological ordering ─────────────
    // Separate and sort start/end times; count simultaneous meetings.
    // Time: O(n log n)  |  Space: O(n)
    public int minMeetingRoomsBrute(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n], ends = new int[n];
        for (int i = 0; i < n; i++) { starts[i] = intervals[i][0]; ends[i] = intervals[i][1]; }
        Arrays.sort(starts); Arrays.sort(ends);
        int rooms = 0, endPtr = 0;
        for (int start : starts) {
            if (start < ends[endPtr]) rooms++;  // need new room
            else endPtr++;                       // reuse freed room
        }
        return rooms;
    }

    // ── Approach 2: Optimal — Min-Heap ───────────────────────────────
    // Sort by start. Min-heap tracks earliest ending room.
    // If new meeting starts after earliest end → reuse that room.
    // Time: O(n log n)  |  Space: O(n)
    public int minMeetingRooms(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // stores end times
        for (int[] interval : intervals) {
            if (!minHeap.isEmpty() && minHeap.peek() <= interval[0])
                minHeap.poll(); // room freed
            minHeap.offer(interval[1]);
        }
        return minHeap.size(); // number of rooms in use
    }
}
