package com.dsa.problems.arrays;

import java.util.Arrays;

/**
 * ============================================================
 *  LC #252 — Meeting Rooms                          [EASY]
 * ============================================================
 * Given a list of meeting intervals, can a person attend ALL meetings?
 * (No two meetings can overlap.)
 *
 * Example: [[0,30],[5,10],[15,20]] → false  |  [[7,10],[2,4]] → true
 * ============================================================
 */
public class MeetingRooms {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Check every pair of meetings for overlap.
    // Time: O(n²)  |  Space: O(1)
    public boolean canAttendMeetingsBrute(int[][] intervals) {
        for (int i = 0; i < intervals.length; i++)
            for (int j = i + 1; j < intervals.length; j++)
                if (intervals[i][0] < intervals[j][1] && intervals[j][0] < intervals[i][1])
                    return false;
        return true;
    }

    // ── Approach 2: Optimal — Sort by start time ─────────────────────
    // If sorted, only adjacent intervals can overlap.
    // Time: O(n log n)  |  Space: O(1)
    public boolean canAttendMeetings(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        for (int i = 1; i < intervals.length; i++)
            if (intervals[i][0] < intervals[i - 1][1]) return false;
        return true;
    }
}
