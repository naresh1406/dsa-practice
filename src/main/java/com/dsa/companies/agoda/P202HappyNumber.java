package com.dsa.companies.agoda;

import java.util.HashSet;
import java.util.Set;

/**
 * ============================================================
 *  LC #202 — Happy Number                                  [EASY]
 * ============================================================
 * A number is happy if repeatedly replacing it with the sum of squares
 * of its digits eventually reaches 1. If it loops endlessly never reaching 1,
 * it is not happy. Return true if n is a happy number.
 *
 * Example:
 *  Input : n=19 → 1²+9²=82 → 8²+2²=68 → 6²+8²=100 → 1  → true
 *  Input : n=2  → eventually cycles → false
 *
 * Constraints:
 *  1 <= n <= 2^31 - 1
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Either we reach 1 (happy) or we enter a cycle (unhappy).
 * All unhappy numbers eventually enter the cycle: 4→16→37→58→89→145→42→20→4
 *
 * TRICK 1 (HashSet): Detect cycle by storing seen values. If seen before, not happy.
 *
 * TRICK 2 (Floyd's Tortoise & Hare): Treat the sequence as a linked list.
 * Slow pointer moves 1 step, fast pointer moves 2 steps.
 * If happy: fast reaches 1. If not: slow == fast (cycle detected).
 * No extra memory!
 *
 * TRICK 3: Hardcode known unhappy set (the cycle contains specific numbers).
 * ============================================================
 */
public class P202HappyNumber {

    // ── APPROACH 1: HashSet (detect cycle) ───────────────────────────
    // Time : O(log n)  |  Space: O(log n)
    public boolean isHappySet(int n) {
        Set<Integer> seen = new HashSet<>();
        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            n = sumOfSquares(n);
        }
        return n == 1;
    }

    // ── APPROACH 2: Optimal — Floyd's Cycle Detection ─────────────────
    // Time : O(log n)  |  Space: O(1)
    // TRICK: Fast pointer (2 steps) meets slow (1 step) in a cycle.
    //        If fast reaches 1, the number is happy.
    public boolean isHappy(int n) {
        int slow = n;
        int fast = sumOfSquares(n);

        while (fast != 1 && slow != fast) {
            slow = sumOfSquares(slow);           // 1 step
            fast = sumOfSquares(sumOfSquares(fast)); // 2 steps
        }
        return fast == 1;
    }

    // ── APPROACH 3: Known Cycle Set ───────────────────────────────────
    // Time : O(log n)  |  Space: O(1)
    // TRICK: All unhappy numbers eventually hit 4 (start of the cycle).
    public boolean isHappyCycle(int n) {
        while (n != 1 && n != 4) {
            n = sumOfSquares(n);
        }
        return n == 1;
    }

    // Compute sum of squares of digits
    private int sumOfSquares(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        return sum;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P202HappyNumber sol = new P202HappyNumber();
        System.out.println(sol.isHappy(19));  // true
        System.out.println(sol.isHappy(2));   // false
        System.out.println(sol.isHappy(1));   // true
        System.out.println(sol.isHappy(7));   // true
    }
}
