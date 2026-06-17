package com.dsa.companies.agoda;

import java.util.Arrays;

/**
 * ============================================================
 *  LC #1921 — Eliminate Maximum Number of Monsters        [MEDIUM]
 * ============================================================
 * You are playing a video game where you are defending your city.
 * You are given a 0-indexed integer array dist of size n, where dist[i]
 * is the initial distance of the i-th monster from the city, and an
 * integer array speed of size n, where speed[i] is the speed of the
 * i-th monster.  The monsters move toward the city at the start of each
 * minute.  You can fire your weapon once per minute (at minute 0, 1, 2…).
 * Return the maximum number of monsters you can eliminate before any
 * reaches the city (distance 0).
 *
 * Example:
 *  Input : dist=[1,3,4], speed=[1,1,1]
 *  Output: 3
 *
 * Constraints:
 *  n == dist.length == speed.length
 *  1 <= n <= 10^5
 *  1 <= dist[i], speed[i] <= 10^5
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Compute arrival time for each monster = ceil(dist/speed).
 * Sort arrival times. At minute i (0-indexed), you can kill monster i
 * only if arrivals[i] > i  (monster hasn't reached city yet).
 *
 * TRICK: Use integer ceiling via (dist[i] + speed[i] - 1) / speed[i]
 * or simply check if arrival time <= current minute to break early.
 * ============================================================
 */
public class P1921EliminateMaximumMonsters {

    // ── APPROACH 1: Brute Force Simulation ───────────────────────────
    // Simulate minute by minute, greedily kill closest monster.
    // Time : O(n² log n)  |  Space: O(n)
    public int eliminateMaximumBrute(int[] dist, int[] speed) {
        int n = dist.length;
        double[] remaining = new double[n];
        for (int i = 0; i < n; i++) remaining[i] = dist[i];
        boolean[] eliminated = new boolean[n];
        int killed = 0;

        for (int minute = 0; minute < n; minute++) {
            // Move monsters
            if (minute > 0) {
                for (int i = 0; i < n; i++) {
                    if (!eliminated[i]) remaining[i] -= speed[i];
                }
            }
            // Check if any monster reached city
            for (int i = 0; i < n; i++) {
                if (!eliminated[i] && remaining[i] <= 0) return killed;
            }
            // Kill the closest monster
            int closest = -1;
            for (int i = 0; i < n; i++) {
                if (!eliminated[i]) {
                    if (closest == -1 || remaining[i] < remaining[closest]) {
                        closest = i;
                    }
                }
            }
            if (closest != -1) {
                eliminated[closest] = true;
                killed++;
            }
        }
        return killed;
    }

    // ── APPROACH 2: Optimal — Arrival Time Sort ──────────────────────
    // Time : O(n log n)  |  Space: O(n)
    // TRICK: Sort by arrival time. At minute i we must kill arrivals[i].
    //        If arrivals[i] <= i, the monster already reached the city.
    public int eliminateMaximum(int[] dist, int[] speed) {
        int n = dist.length;
        // Calculate arrival time for each monster (ceiling division)
        int[] arrivals = new int[n];
        for (int i = 0; i < n; i++) {
            arrivals[i] = (int) Math.ceil((double) dist[i] / speed[i]);
        }
        Arrays.sort(arrivals);

        // Greedily eliminate: at minute i, kill the monster with smallest arrival
        for (int i = 0; i < n; i++) {
            if (arrivals[i] <= i) return i; // Monster i arrives at or before minute i
        }
        return n; // All monsters eliminated
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1921EliminateMaximumMonsters sol = new P1921EliminateMaximumMonsters();
        System.out.println(sol.eliminateMaximum(new int[]{1, 3, 4}, new int[]{1, 1, 1})); // 3
        System.out.println(sol.eliminateMaximum(new int[]{1, 1, 2, 3}, new int[]{1, 1, 1, 1})); // 1
        System.out.println(sol.eliminateMaximum(new int[]{3, 2, 4}, new int[]{5, 3, 2})); // 1
    }
}
