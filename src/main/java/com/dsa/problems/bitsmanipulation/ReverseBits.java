package com.dsa.problems.bitsmanipulation;

/**
 * ============================================================
 *  LC #190 — Reverse Bits                           [EASY]
 * ============================================================
 * Reverse the bits of a 32-bit unsigned integer.
 *
 * Example: 00000010100101000001111010011100 → 964176192
 * ============================================================
 */
public class ReverseBits {

    // ── Approach 1: Brute Force — Bit-by-Bit ────────────────────────
    // Extract each bit from n and place it in the reversed position.
    // Time: O(32) = O(1)  |  Space: O(1)
    public int reverseBitsBrute(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result = (result << 1) | (n & 1); // shift result left, append LSB of n
            n >>>= 1; // unsigned right shift
        }
        return result;
    }

    // ── Approach 2: Optimal — Bit Manipulation with Masking ──────────
    // Same logic, more idiomatic.
    // Time: O(1)  |  Space: O(1)
    public int reverseBits(int n) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            result <<= 1;
            result |= (n & 1);
            n >>>= 1;
        }
        return result;
    }
}
