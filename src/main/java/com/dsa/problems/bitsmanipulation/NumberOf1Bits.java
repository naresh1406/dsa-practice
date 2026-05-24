package com.dsa.problems.bitsmanipulation;

/**
 * ============================================================
 *  LC #191 — Number of 1 Bits (Hamming Weight)     [EASY]
 * ============================================================
 * Return the number of '1' bits in a 32-bit integer.
 *
 * Example: 11 (00000000000000000000000000001011) → 3
 * ============================================================
 */
public class NumberOf1Bits {

    // ── Approach 1: Check every bit ──────────────────────────────────
    // Shift right 32 times, check the LSB each time.
    // Time: O(32) = O(1)  |  Space: O(1)
    public int hammingWeightBrute(int n) {
        int count = 0;
        for (int i = 0; i < 32; i++) {
            count += (n >>> i) & 1;
        }
        return count;
    }

    // ── Approach 2: Optimal — Brian Kernighan's Algorithm ────────────
    // n & (n-1) clears the lowest set bit. Repeat until n = 0.
    // Time: O(k) where k = number of 1 bits  |  Space: O(1)
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1); // clear lowest set bit
            count++;
        }
        return count;
    }

    // ── Approach 3: Built-in ─────────────────────────────────────────
    public int hammingWeightBuiltin(int n) {
        return Integer.bitCount(n);
    }
}
