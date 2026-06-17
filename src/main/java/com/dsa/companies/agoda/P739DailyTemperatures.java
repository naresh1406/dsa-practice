package com.dsa.companies.agoda;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * ============================================================
 *  LC #739 — Daily Temperatures                           [MEDIUM]
 * ============================================================
 * Given an array temperatures, return an array answer such that
 * answer[i] is the number of days until a warmer temperature.
 * If no future warmer day exists, answer[i] = 0.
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
 * KEY INSIGHT: Monotonic decreasing stack stores INDICES of days
 * we haven't found a warmer day for yet.
 *
 * TRICK: When we find a warmer day (temperatures[i] > temp at stack top),
 * pop and calculate the gap. Stack always holds days in decreasing
 * temperature order.
 *
 * PATTERN: "Next Greater Element" = Monotonic Stack.
 * ============================================================
 */
public class P739DailyTemperatures {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // For each day, scan forward to find next warmer day.
    // Time : O(n²)  |  Space: O(1) extra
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

    // ── APPROACH 2: Optimal — Monotonic Decreasing Stack ─────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: Store indices in the stack. Pop when current temp is warmer.
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // Indices of unresolved days

        for (int i = 0; i < n; i++) {
            // Pop all days that found their "next warmer day"
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prevDay = stack.pop();
                answer[prevDay] = i - prevDay;
            }
            stack.push(i);
        }
        // Remaining indices in stack have no warmer future day → answer[i] = 0 (default)
        return answer;
    }

    // ── APPROACH 3: Right-to-Left Optimized ──────────────────────────
    // Time : O(n)  |  Space: O(1) extra (uses answer array for jumping)
    // TRICK: Scan from right. Use already-computed answer to jump ahead.
    public int[] dailyTemperaturesOptimized(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        for (int i = n - 2; i >= 0; i--) {
            int j = i + 1;
            while (j < n && temperatures[j] <= temperatures[i]) {
                if (answer[j] == 0) { j = n; break; } // No warmer day ahead
                j += answer[j];                         // Jump to next warmer
            }
            answer[i] = (j < n) ? j - i : 0;
        }
        return answer;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P739DailyTemperatures sol = new P739DailyTemperatures();
        System.out.println(Arrays.toString(
            sol.dailyTemperatures(new int[]{73,74,75,71,69,72,76,73}))); // [1,1,4,2,1,1,0,0]
        System.out.println(Arrays.toString(
            sol.dailyTemperatures(new int[]{30,40,50,60})));              // [1,1,1,0]
        System.out.println(Arrays.toString(
            sol.dailyTemperatures(new int[]{30,60,90})));                 // [1,1,0]
    }
}
