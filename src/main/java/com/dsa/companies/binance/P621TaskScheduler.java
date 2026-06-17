package com.dsa.companies.binance;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * ============================================================
 *  LC #621 — Task Scheduler                                 [MEDIUM]
 * ============================================================
 * Given a characters array `tasks`, representing the tasks a CPU needs to
 * do, where each letter represents a different task, and a non-negative
 * integer `n` that represents the cooldown period between two SAME tasks,
 * return the minimum number of CPU intervals required to finish all
 * tasks ("minimize idle CPU time given the task cooldown constraint").
 *
 * Example:
 *  Input : tasks=[A,A,A,B,B,B], n=2
 *  Output: 8   (A B idle A B idle A B)
 *
 * Constraints:
 *  1 <= tasks.length <= 10^4
 *  tasks[i] is an uppercase English letter.
 *  0 <= n <= 100
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: idle time is entirely driven by the MOST FREQUENT task.
 * If task A occurs `maxFreq` times, it forces a skeleton of
 * `(maxFreq - 1)` gaps, each of length `n` (the cooldown), with one
 * final A at the very end needing no trailing cooldown:
 *      A _ _ ... A _ _ ... A   (maxFreq A's, maxFreq-1 gaps of size n)
 * Every OTHER task's occurrences should be slotted into those gaps —
 * that's free, no extra time. Idle time only appears if there aren't
 * enough other tasks to fill every gap slot.
 *
 * TRICK: tasks tied at the SAME max frequency each need their own
 * trailing slot after the skeleton too (you can't fit two different
 * "last" tasks into one final slot), so they count toward the total
 * length, not just toward filling gaps. That's the `maxFreqCount` term.
 *
 * Closed form: idleSlots = max(0, (maxFreq-1)*(n+1) + maxFreqCount - total)
 *              answer     = total + idleSlots
 * (equivalently `answer = max(total, (maxFreq-1)*(n+1) + maxFreqCount)`)
 * ============================================================
 */
public class P621TaskScheduler {

    // ── APPROACH 1: Brute-force simulation — max-heap + cooldown queue ─
    // Time : O(total simulated intervals)  |  Space: O(26)
    // Simulate the CPU tick by tick: each tick, run whichever remaining
    // task has the highest count (max-heap); if it still has occurrences
    // left, it goes into a "cooling" queue and can't be scheduled again
    // until `n` ticks later. This is slower to reason about than the
    // formula but shows exactly WHY the formula works.
    public int leastIntervalSimulation(char[] tasks, int n) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char t : tasks) freq.merge(t, 1, Integer::sum);

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(java.util.Collections.reverseOrder());
        maxHeap.addAll(freq.values());

        Queue<int[]> cooldown = new LinkedList<>(); // [remainingCount, timeItBecomesAvailableAgain]
        int time = 0;

        while (!maxHeap.isEmpty() || !cooldown.isEmpty()) {
            time++;
            if (!maxHeap.isEmpty()) {
                int remaining = maxHeap.poll() - 1; // run one instance of the busiest task
                if (remaining > 0) cooldown.offer(new int[]{remaining, time + n});
            }
            if (!cooldown.isEmpty() && cooldown.peek()[1] == time) {
                maxHeap.offer(cooldown.poll()[0]);
            }
        }
        return time;
    }

    // ── APPROACH 2: Optimal — closed-form formula ──────────────────────
    // Time : O(tasks.length)  |  Space: O(26)
    public int leastIntervalOptimal(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char t : tasks) freq[t - 'A']++;

        int maxFreq = 0;
        for (int f : freq) maxFreq = Math.max(maxFreq, f);

        int maxFreqCount = 0;
        for (int f : freq) if (f == maxFreq) maxFreqCount++;

        int idleSlots = Math.max(0, (maxFreq - 1) * (n + 1) + maxFreqCount - tasks.length);
        return tasks.length + idleSlots;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P621TaskScheduler sol = new P621TaskScheduler();

        System.out.println(sol.leastIntervalSimulation(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 2)); // 8
        System.out.println(sol.leastIntervalOptimal(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 2));     // 8

        System.out.println(sol.leastIntervalSimulation(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 0)); // 6 (no cooldown needed)
        System.out.println(sol.leastIntervalOptimal(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 0));     // 6

        char[] tasks3 = {'A', 'A', 'A', 'A', 'A', 'A', 'B', 'C', 'D', 'E', 'F', 'G'};
        System.out.println(sol.leastIntervalSimulation(tasks3, 2)); // 16 (5 gaps x 2 slots = 10, only 6 other tasks to fill them -> 4 idle)
        System.out.println(sol.leastIntervalOptimal(tasks3, 2));    // 16
    }
}
