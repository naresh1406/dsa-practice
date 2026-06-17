package com.dsa.companies.binance;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * ============================================================
 *  LC #739 — Daily Temperatures                            [MEDIUM]
 * ============================================================
 * Given an array of integers temperatures representing daily
 * temperatures, return an array answer such that answer[i] is the
 * number of days you have to wait after day i to get a warmer
 * temperature. If there is no future day for which this is possible,
 * keep answer[i] == 0.
 *
 * Example:
 *  Input : temperatures = [73,74,75,71,69,72,76,73]
 *  Output: [1,1,4,2,1,1,0,0]
 *
 * Constraints:
 *  1 <= temperatures.length <= 10^5
 *  30 <= temperatures[i] <= 100
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: This is "next greater element" but we need the DISTANCE
 * to it, not the value — so we need to remember WHERE the unresolved
 * days are, not just their temperatures.
 *
 * TRICK: Keep a stack of INDICES of days that are still waiting for a
 * warmer day, maintained so temperatures strictly decrease from the
 * bottom of the stack to the top (most recent unresolved day on top).
 * When the current day's temperature beats the temperature at the top
 * index, that day is now resolved: answer[top] = currentIndex - top.
 * Pop and keep checking against the new top — one current day can
 * resolve many waiting days at once. Push the current index last.
 *
 * WHY IT'S O(n) AMORTIZED: every index is pushed once and popped at
 * most once, so total stack operations are bounded by 2n regardless of
 * how many "warmer” resolutions cascade on any single day.
 * ============================================================
 */
public class P739DailyTemperatures {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Time : O(n^2)  |  Space: O(1) extra
    // For each day, scan forward until a strictly warmer day shows up.
    public int[] dailyTemperaturesBrute(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (temperatures[j] > temperatures[i]) {
                    answer[i] = j - i;
                    break;
                }
            }
        }
        return answer;
    }

    // ── APPROACH 2: Optimal — Monotonic Decreasing Stack of Indices ───
    // Time : O(n)  |  Space: O(n)
    // TRICK: pop while the current temp beats the temp at the stack's
    // top index; that resolves the popped day's wait time immediately.
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // indices, decreasing temp top->bottom... (bottom->top decreasing)

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prevDay = stack.pop();
                answer[prevDay] = i - prevDay;
            }
            stack.push(i);
        }
        // anything left in the stack never finds a warmer day -> stays 0
        return answer;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P739DailyTemperatures sol = new P739DailyTemperatures();

        int[] temps = {73, 74, 75, 71, 69, 72, 76, 73};
        System.out.println(Arrays.toString(sol.dailyTemperatures(temps)));
        // expected: [1, 1, 4, 2, 1, 1, 0, 0]
        System.out.println(Arrays.toString(sol.dailyTemperaturesBrute(temps)));
        // expected: [1, 1, 4, 2, 1, 1, 0, 0]

        int[] temps2 = {30, 40, 50, 60};
        System.out.println(Arrays.toString(sol.dailyTemperatures(temps2)));
        // expected: [1, 1, 1, 0]

        int[] temps3 = {30, 60, 90};
        System.out.println(Arrays.toString(sol.dailyTemperatures(temps3)));
        // expected: [1, 1, 0]
    }
}
