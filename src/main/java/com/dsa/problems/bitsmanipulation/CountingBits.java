package com.dsa.problems.bitsmanipulation;

/**
 * ============================================================
 *  LC #338 — Counting Bits                          [EASY]
 * ============================================================
 * Return ans[i] = number of 1 bits in i, for i in [0..n].
 *
 * Example: n=2 → [0,1,1]  |  n=5 → [0,1,1,2,1,2]
 * ============================================================
 */
public class CountingBits {

    // ── Approach 1: Brute Force — Count bits for each number ─────────
    // Time: O(n log n)  |  Space: O(1) extra
    public int[] countBitsBrute(int n) {
        int[] ans = new int[n + 1];
        for (int i = 0; i <= n; i++) ans[i] = Integer.bitCount(i);
        return ans;
    }

    // ── Approach 2: Optimal — DP with LSB trick ──────────────────────
    // ans[i] = ans[i >> 1] + (i & 1)
    //   i >> 1 removes the LSB; ans[i>>1] is already computed.
    //   Add 1 if LSB of i is 1.
    // Time: O(n)  |  Space: O(1) extra
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        for (int i = 1; i <= n; i++) ans[i] = ans[i >> 1] + (i & 1);
        return ans;
    }
}
