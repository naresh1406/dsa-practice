package com.dsa.companies.noon;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * ============================================================
 *  LC #739 — Daily Temperatures (Monotonic Stack)         [MEDIUM]
 * ============================================================
 * Given an array of daily temperatures, return an array answer where
 * answer[i] is the number of days you'd have to wait after day i to
 * see a WARMER temperature. If there is no future warmer day, put 0.
 *
 * Example:
 *  Input : temperatures=[73,74,75,71,69,72,76,73]
 *  Output: [1,1,4,2,1,1,0,0]
 *
 * Constraints:
 *  1 <= temperatures.length <= 10^5
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Brute force checks, for every day, every future day
 * until it finds something warmer — O(n^2), and most of that work is
 * REDUNDANT: once day j resolves day i (j is the answer for i), day j
 * is also a candidate answer for many earlier still-unresolved days.
 *
 * TRICK (Monotonic Decreasing Stack of INDICES): Keep a stack of day
 * indices whose temperatures are still waiting for a warmer day,
 * with temperatures DECREASING from bottom to top. For each new day i:
 *   while stack not empty AND temp[i] > temp[stack.peek()]:
 *       pop index j -> day i is j's answer: answer[j] = i - j
 *   push i
 * Every index is pushed once and popped at most once -> amortized
 * O(n) total, even though it LOOKS like nested loops. The "monotonic"
 * property is what guarantees correctness: anything still on the
 * stack when we look at day i is, by construction, STILL waiting
 * (nothing warmer has appeared yet for it), and the stack's
 * decreasing order means we resolve the MOST RECENT unresolved day
 * first — exactly matching "wait until you hit your first future
 * warmer day."
 *
 * GENERAL PATTERN: monotonic stacks solve any "find next/previous
 * greater/smaller element" question in O(n) — same trick powers Next
 * Greater Element (496/503), Largest Rectangle in Histogram (84), and
 * Trapping Rain Water's stack-based variant.
 *
 * FOLLOW-UP (LC503 — Next Greater Element II, CIRCULAR array): the
 * array wraps around, so a later day could also be "before" an
 * earlier index circularly. TRICK: iterate 2*n times using i % n,
 * reusing the exact same monotonic-stack logic — simulates wrapping
 * without physically duplicating the array.
 * ============================================================
 */
public class P739DailyTemperatures {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Time : O(n^2)  |  Space: O(1) extra (besides output)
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

    // ── APPROACH 2: Monotonic Stack (Optimal) ─────────────────────────
    // Time : O(n)  |  Space: O(n)
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // indices, temps decreasing bottom->top

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int j = stack.pop();
                answer[j] = i - j;
            }
            stack.push(i);
        }
        return answer;
    }

    // ── FOLLOW-UP (LC503): Next Greater Element II — circular array ──
    // Time : O(n)  |  Space: O(n)
    // TRICK: iterate 2n times with i % n to simulate wraparound.
    public int[] nextGreaterElementsCircular(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        Arrays.fill(result, -1);
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < 2 * n; i++) {
            int idx = i % n;
            while (!stack.isEmpty() && nums[idx] > nums[stack.peek()]) {
                result[stack.pop()] = nums[idx];
            }
            if (i < n) stack.push(idx); // only push during the first pass
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P739DailyTemperatures sol = new P739DailyTemperatures();

        int[] temps = {73, 74, 75, 71, 69, 72, 76, 73};
        System.out.println(Arrays.toString(sol.dailyTemperatures(temps)));      // [1,1,4,2,1,1,0,0]
        System.out.println(Arrays.toString(sol.dailyTemperaturesBrute(temps))); // [1,1,4,2,1,1,0,0]

        System.out.println(Arrays.toString(sol.nextGreaterElementsCircular(new int[]{1, 2, 1}))); // [2, -1, 2]
    }
}
