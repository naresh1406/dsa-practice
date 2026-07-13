package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #253 — Meeting Rooms II                              [MEDIUM]
 * ============================================================
 * Given an array of meeting time intervals [start, end], return the
 * minimum number of conference rooms required so that no two meetings
 * assigned to the same room overlap.
 *
 * Example:
 *  Input : [[0,30],[5,10],[15,20]]
 *  Output: 2
 *
 * Constraints:
 *  1 <= intervals.length <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: the answer is simply the PEAK number of meetings
 * happening simultaneously at any instant — you never need to know
 * WHICH meeting occupies which room, only how many are concurrently
 * "open" at the worst moment. That reframes the problem as an event
 * timeline: +1 at each start, -1 at each end, and the answer is the
 * maximum running total. Sorting starts and ends independently (not
 * as paired intervals) and sweeping with two pointers reads that
 * timeline in O(n log n) without ever building an explicit event list.
 * ============================================================
 */
public class P253MeetingRoomsII {

    // ── APPROACH 1: Brute Force — day-by-day / point overlap counting ──
    // Time : O(n * maxTime) or O(n^2) with pairwise overlap checks | Space: O(n)
    // For every meeting's start, count how many OTHER meetings are
    // active at that instant; the max such count is the answer.
    public int minMeetingRoomsBruteForce(int[][] intervals) {
        int maxRooms = 0;
        for (int[] a : intervals) {
            int active = 0;
            for (int[] b : intervals) {
                if (b[0] < a[1] && a[0] < b[1]) active++; // b overlaps the instant a starts
            }
            maxRooms = Math.max(maxRooms, active);
        }
        return maxRooms;
    }

    // ── APPROACH 2: Sort starts/ends + two-pointer sweep — optimal ─────
    // Time : O(n log n)  |  Space: O(n)
    // TRICK: track rooms in use via two independently sorted arrays;
    // advance the "end" pointer (freeing a room) whenever the next
    // start is >= the earliest still-open end.
    public int minMeetingRoomsTwoPointer(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n], ends = new int[n];
        for (int i = 0; i < n; i++) { starts[i] = intervals[i][0]; ends[i] = intervals[i][1]; }
        Arrays.sort(starts);
        Arrays.sort(ends);

        int rooms = 0, maxRooms = 0, endPtr = 0;
        for (int s = 0; s < n; s++) {
            if (starts[s] < ends[endPtr]) {
                rooms++;
            } else {
                endPtr++; // free a room, don't need a new one
            }
            maxRooms = Math.max(maxRooms, rooms);
        }
        return maxRooms;
    }

    // ── APPROACH 3: Min-heap of end times ───────────────────────────────
    // Time : O(n log n)  |  Space: O(n)
    // Sort by start; keep a min-heap of end times for rooms in use. If
    // the earliest-ending room's meeting has already ended, reuse it;
    // otherwise allocate a new room (push onto the heap either way).
    public int minMeetingRoomsHeap(int[][] intervals) {
        if (intervals.length == 0) return 0;
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> endTimes = new PriorityQueue<>();
        for (int[] meeting : sorted) {
            if (!endTimes.isEmpty() && endTimes.peek() <= meeting[0]) {
                endTimes.poll(); // reuse the room that just freed up
            }
            endTimes.offer(meeting[1]);
        }
        return endTimes.size();
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P253MeetingRoomsII sol = new P253MeetingRoomsII();

        int[][] i1 = {{0,30},{5,10},{15,20}};
        System.out.println(sol.minMeetingRoomsBruteForce(i1));  // 2
        System.out.println(sol.minMeetingRoomsTwoPointer(i1));  // 2
        System.out.println(sol.minMeetingRoomsHeap(i1));        // 2

        int[][] i2 = {{7,10},{2,4}};
        System.out.println(sol.minMeetingRoomsTwoPointer(i2)); // 1
        System.out.println(sol.minMeetingRoomsHeap(i2));       // 1
    }
}
