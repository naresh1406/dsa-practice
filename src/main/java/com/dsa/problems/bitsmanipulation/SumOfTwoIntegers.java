package com.dsa.problems.bitsmanipulation;

/**
 * ============================================================
 *  LC #371 — Sum of Two Integers                    [MEDIUM]
 * ============================================================
 * Calculate the sum of two integers WITHOUT using + or -.
 *
 * Example: a=1, b=2 → 3  |  a=2, b=3 → 5
 *
 * Key insight:
 *  XOR  (a ^ b)   = sum without carry
 *  AND  (a & b)   = bits that produce a carry
 *  Carry << 1     = where the carry goes
 *  Repeat until no carry.
 * ============================================================
 */
public class SumOfTwoIntegers {

    // ── Approach 1: Brute Force — Java unary addition ────────────────
    // Build using increment (still technically no + operator, but conceptual).
    // Not allowed in most interview contexts.

    // ── Approach 2: Optimal — Bit Manipulation ───────────────────────
    // Time: O(1) — at most 32 iterations  |  Space: O(1)
    public int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1; // carry bits shifted left
            a = a ^ b;                // sum without carry
            b = carry;
        }
        return a;
    }

    // ── Approach 3: Recursive version ────────────────────────────────
    public int getSumRecursive(int a, int b) {
        return b == 0 ? a : getSumRecursive(a ^ b, (a & b) << 1);
    }
}
