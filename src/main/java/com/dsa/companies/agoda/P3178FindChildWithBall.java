package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #3178 — Find the Child Who Has the Ball After K Seconds [EASY]
 * ============================================================
 * n children stand in a line (0 to n-1). Child 0 starts with the ball.
 * At each second, the child with the ball passes it to the next child
 * in the current direction. When the ball reaches child 0 or n-1, the
 * direction reverses. Find which child has the ball after k seconds.
 *
 * Example:
 *  Input : n=3, k=5
 *  Output: 1
 *
 * Constraints:
 *  2 <= n <= 50
 *  1 <= k <= 50
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: The ball moves in a "bounce" pattern with period 2*(n-1).
 * [0,1,2,1,0,1,2,1,...] — Period is 2*(n-1).
 *
 * TRICK: Reduce k by its period: k %= 2*(n-1).
 * Then:
 *  - If k <= n-1: answer = k  (forward pass)
 *  - Else:        answer = 2*(n-1) - k  (backward pass)
 *
 * PATTERN: Simulation with period reduction (modulo trick).
 * ============================================================
 */
public class P3178FindChildWithBall {

    // ── APPROACH 1: Brute Force — Simulation ─────────────────────────
    // Time : O(k)  |  Space: O(1)
    public int numberOfChild_Brute(int n, int k) {
        int pos = 0, dir = 1;
        for (int i = 0; i < k; i++) {
            pos += dir;
            if (pos == n - 1) dir = -1;
            if (pos == 0)     dir = 1;
        }
        return pos;
    }

    // ── APPROACH 2: Optimal — Math with Period Reduction ─────────────
    // Time : O(1)  |  Space: O(1)
    // TRICK: Period = 2*(n-1). Use modulo to reduce k, then map to position.
    public int numberOfChild(int n, int k) {
        int period = 2 * (n - 1);
        k %= period;               // Reduce to within one period
        if (k <= n - 1) return k;  // In the forward segment
        return period - k;         // In the backward segment
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P3178FindChildWithBall sol = new P3178FindChildWithBall();
        System.out.println(sol.numberOfChild(3, 5));  // 1
        System.out.println(sol.numberOfChild(5, 6));  // 2
        System.out.println(sol.numberOfChild(4, 1));  // 1
        System.out.println(sol.numberOfChild(4, 10)); // 2
    }
}
