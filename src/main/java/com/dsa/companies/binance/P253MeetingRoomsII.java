package com.dsa.companies.binance;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * ============================================================
 *  LC #253 — Meeting Rooms II                               [MEDIUM]
 * ============================================================
 * Given an array of meeting time intervals `intervals[i] = [start_i, end_i]`,
 * return the minimum number of conference rooms required so that no two
 * meetings overlap in the same room.
 *
 * Example:
 *  Input : intervals=[[0,30],[5,10],[15,20]]
 *  Output: 2
 *
 * Constraints:
 *  1 <= intervals.length <= 10^4
 *  0 <= start_i < end_i <= 10^6
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: the answer is exactly the MAXIMUM number of meetings that
 * are simultaneously in progress at any single instant — that's the
 * minimum number of rooms you can possibly get away with, and it's
 * always achievable too.
 *
 * TRICK #1 (sweep line): split every interval into a "+1 room needed"
 * event at its start and a "-1 room needed" event at its end. Sort all
 * start times and all end times independently, then sweep: walking
 * through starts in order, every time the next start is >= the earliest
 * still-open end, that room frees up and gets reused; otherwise you need
 * a brand-new room. The running room count's PEAK is the answer.
 *
 * TRICK #2 (heap of end times): sort meetings by start time. Keep a
 * min-heap of the END times of currently "in use" rooms. For each new
 * meeting, if the room that frees up SOONEST (heap root) already ended
 * by the time this meeting starts, reuse that room (pop, then push the
 * new end time); otherwise open a new room (just push). The heap's final
 * size is the room count.
 * ============================================================
 */
public class P253MeetingRoomsII {

    // ── APPROACH 1: Brute Force — pairwise overlap counting ────────────
    // Time : O(n²)  |  Space: O(1)
    // For every meeting's start time, count how many meetings (including
    // itself) are active at that instant. The max over all meetings is
    // the peak concurrency, i.e. rooms needed.
    public int minMeetingRoomsBruteForce(int[][] intervals) {
        int maxRooms = 0;
        for (int[] meeting : intervals) {
            int active = 0;
            for (int[] other : intervals) {
                if (other[0] <= meeting[0] && meeting[0] < other[1]) active++;
            }
            maxRooms = Math.max(maxRooms, active);
        }
        return maxRooms;
    }

    // ── APPROACH 2: Optimal — sort + two-pointer sweep ──────────────────
    // Time : O(n log n)  |  Space: O(n)
    public int minMeetingRoomsSweep(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);

        int roomsInUse = 0, maxRooms = 0, endPtr = 0;
        for (int startPtr = 0; startPtr < n; startPtr++) {
            // Free every room whose meeting has already ended by this start.
            while (endPtr < n && starts[startPtr] >= ends[endPtr]) {
                roomsInUse--;
                endPtr++;
            }
            roomsInUse++;
            maxRooms = Math.max(maxRooms, roomsInUse);
        }
        return maxRooms;
    }

    // ── APPROACH 3: Priority Queue of room end-times ────────────────────
    // Time : O(n log n)  |  Space: O(n)
    public int minMeetingRoomsHeap(int[][] intervals) {
        if (intervals.length == 0) return 0;

        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, (a, b) -> a[0] - b[0]);

        PriorityQueue<Integer> roomEndTimes = new PriorityQueue<>();
        roomEndTimes.offer(sorted[0][1]);

        for (int i = 1; i < sorted.length; i++) {
            if (roomEndTimes.peek() <= sorted[i][0]) {
                roomEndTimes.poll(); // reuse the room that frees up soonest
            }
            roomEndTimes.offer(sorted[i][1]);
        }
        return roomEndTimes.size();
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P253MeetingRoomsII sol = new P253MeetingRoomsII();

        int[][] meetings1 = {{0, 30}, {5, 10}, {15, 20}};
        System.out.println(sol.minMeetingRoomsBruteForce(meetings1)); // 2
        System.out.println(sol.minMeetingRoomsSweep(meetings1));      // 2
        System.out.println(sol.minMeetingRoomsHeap(meetings1));       // 2

        int[][] meetings2 = {{7, 10}, {2, 4}};
        System.out.println(sol.minMeetingRoomsBruteForce(meetings2)); // 1
        System.out.println(sol.minMeetingRoomsSweep(meetings2));      // 1
        System.out.println(sol.minMeetingRoomsHeap(meetings2));       // 1

        int[][] meetings3 = {{1, 5}, {2, 6}, {3, 7}, {4, 8}};
        System.out.println(sol.minMeetingRoomsBruteForce(meetings3)); // 4
        System.out.println(sol.minMeetingRoomsSweep(meetings3));      // 4
        System.out.println(sol.minMeetingRoomsHeap(meetings3));       // 4
    }
}
