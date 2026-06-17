package com.dsa.companies.binance;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================
 *  LC #20 — Valid Parentheses                               [EASY]
 * ============================================================
 * Given a string s containing just the characters '(', ')', '{', '}',
 * '[' and ']', determine if the input string is valid.
 *
 * A string is valid if:
 *  1. Open brackets are closed by the same type of bracket.
 *  2. Open brackets are closed in the correct order.
 *  3. Every close bracket has a corresponding open bracket of the same type.
 *
 * Example:
 *  Input : s = "()[]{}"
 *  Output: true
 *
 *  Input : s = "(]"
 *  Output: false
 *
 * Constraints:
 *  1 <= s.length <= 10^4
 *  s consists of parentheses only '()[]{}'.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Brackets nest — the most recently opened bracket must be
 * the next one closed. "Most recent first" access is exactly a LIFO stack.
 *
 * TRICK: Push every opening bracket. On a closing bracket, it MUST match
 * whatever is on top of the stack (the most recently opened, still-open
 * bracket) — if it doesn't match, or the stack is empty, the string is
 * invalid. At the very end the stack must be empty (no dangling opens).
 *
 * WHY BRUTE FORCE IS SLOW: a valid string can always be fully reduced to
 * "" by repeatedly deleting any adjacent "()", "[]" or "{}" pair. That
 * works, but each deletion rebuilds the string (O(n)) and there can be
 * O(n) deletions → O(n^2). The stack resolves everything in one pass.
 * ============================================================
 */
public class P20ValidParentheses {

    // ── APPROACH 1: Brute Force — repeatedly remove matched adjacent pairs ──
    // Time : O(n^2)  |  Space: O(n)
    // Keep stripping any "()", "[]", "{}" substring until nothing changes.
    // The string was valid all along iff it fully collapses to empty.
    public boolean isValidBrute(String s) {
        String prev = s;
        while (true) {
            String next = prev.replace("()", "").replace("[]", "").replace("{}", "");
            if (next.equals(prev)) break; // no more reducible pairs found
            prev = next;
        }
        return prev.isEmpty();
    }

    // ── APPROACH 2: Optimal — Stack ───────────────────────────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: push openers, pop-and-match on closers; empty stack = valid.
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '(': stack.push(')'); break;
                case '[': stack.push(']'); break;
                case '{': stack.push('}'); break;
                default:
                    if (stack.isEmpty() || stack.pop() != c) return false;
            }
        }
        return stack.isEmpty();
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P20ValidParentheses sol = new P20ValidParentheses();
        System.out.println(sol.isValid("()[]{}"));      // expected: true
        System.out.println(sol.isValid("(]"));           // expected: false
        System.out.println(sol.isValid("([)]"));         // expected: false
        System.out.println(sol.isValid("{[]}"));         // expected: true

        System.out.println(sol.isValidBrute("()[]{}"));  // expected: true
        System.out.println(sol.isValidBrute("(]"));       // expected: false
        System.out.println(sol.isValidBrute("{[]}"));     // expected: true
    }
}
