package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #32 — Longest Valid Parentheses                     [HARD]
 * ============================================================
 * Given a string containing only '(' and ')', find the length of
 * the longest substring that is a well-formed (valid) parentheses
 * sequence.
 *
 * Example:
 *  Input : s = ")()())"
 *  Output: 4   ("()()" starting at index 1)
 *
 *  Input : s = "(()"
 *  Output: 2   ("()")
 *
 * Constraints:
 *  0 <= s.length <= 3*10^4
 *  s[i] is '(' or ')'
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT (stack-of-indices trick): instead of pushing the
 * characters themselves, push the INDICES of unmatched '(' onto a
 * stack, seeded with a sentinel -1 that represents "the position
 * just before the start of the current valid run". Whenever a ')'
 * is matched (stack non-empty after popping), the length of the
 * currently-valid run ending at i is simply `i - stack.peek()` —
 * no need to separately track run boundaries.
 *
 * WHY THE SENTINEL MATTERS: if the stack becomes empty after a pop
 * (meaning this ')' has no matching '(' at all), that ')' becomes
 * the new "base" for future valid runs, so we push its index as
 * the new sentinel. This elegantly handles strings like ")()())"
 * where an unmatched ')' resets where valid runs can start.
 *
 * DP ALTERNATIVE: dp[i] = length of the longest valid substring
 * ENDING exactly at index i (only defined for ')'). If s[i]==')'
 * and s[i-1]=='(' -> simple pair, dp[i] = dp[i-2] + 2. If
 * s[i]==')' and s[i-1]==')' -> check if the character just before
 * the run ending at i-1 is '(': s[i - dp[i-1] - 1]; if so, this
 * run "closes" a further-out '(' and chains with whatever came
 * before THAT: dp[i] = dp[i-1] + 2 + dp[i - dp[i-1] - 2].
 *
 * O(1)-SPACE ALTERNATIVE: two-pass counting left/right open and
 * close counts; a valid run is found whenever counts are equal,
 * and a run is invalidated whenever close > open (left-to-right
 * pass) or open > close (right-to-left pass, needed because a
 * left-to-right-only pass can't detect excess unmatched '(' e.g.
 * "((()" which would incorrectly report length 4 using close==open
 * alone without ever seeing an invalidation from the left pass).
 * ============================================================
 */
public class P32LongestValidParentheses {

    // ── APPROACH 1: Brute Force — check every substring for validity ──
    // Time : O(n^3)  |  Space: O(1)
    // For every (i, j) pair, check if s[i..j] is a valid parens string.
    public int longestValidParenthesesBruteForce(String s) {
        int maxLen = 0;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 2; j <= s.length(); j += 2) { // valid length must be even
                if (isValid(s.substring(i, j))) {
                    maxLen = Math.max(maxLen, j - i);
                }
            }
        }
        return maxLen;
    }

    private boolean isValid(String s) {
        int balance = 0;
        for (char c : s.toCharArray()) {
            balance += (c == '(') ? 1 : -1;
            if (balance < 0) return false;
        }
        return balance == 0;
    }

    // ── APPROACH 2: DP — dp[i] = longest valid substring ending at i ──
    // Time : O(n)  |  Space: O(n)
    public int longestValidParenthesesDP(String s) {
        int n = s.length();
        int[] dp = new int[n];
        int maxLen = 0;

        for (int i = 1; i < n; i++) {
            if (s.charAt(i) != ')') continue;

            if (s.charAt(i - 1) == '(') {
                // "...()" simple pair
                dp[i] = (i >= 2 ? dp[i - 2] : 0) + 2;
            } else {
                // "...))" — check char just before the run ending at i-1
                int matchIdx = i - dp[i - 1] - 1;
                if (matchIdx >= 0 && s.charAt(matchIdx) == '(') {
                    dp[i] = dp[i - 1] + 2 + (matchIdx >= 1 ? dp[matchIdx - 1] : 0);
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }
        return maxLen;
    }

    // ── APPROACH 3: Optimal — stack of indices with -1 sentinel ────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: stack holds indices, not chars. On ')', pop; if stack is now
    // empty, this ')' becomes the new base (push its index). Otherwise
    // the current valid-run length is i - stack.peek().
    public int longestValidParenthesesStack(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1); // sentinel: base before the start of any valid run
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i); // this ')' is unmatched -> new base
                } else {
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }
        return maxLen;
    }

    // ── APPROACH 4: Optimal, O(1) space — two-pass counters ────────────
    // Time : O(n)  |  Space: O(1)
    // Left-to-right pass catches runs invalidated by excess ')'.
    // Right-to-left pass catches runs invalidated by excess '(' —
    // needed because a left-to-right-only scan can't detect "too many
    // opens" (e.g. "((()" would wrongly look valid via open==close
    // counting alone without ever going negative).
    public int longestValidParenthesesTwoPass(String s) {
        int maxLen = 0;

        int open = 0, close = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') open++; else close++;
            if (open == close) maxLen = Math.max(maxLen, 2 * close);
            else if (close > open) { open = 0; close = 0; }
        }

        open = 0; close = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') open++; else close++;
            if (open == close) maxLen = Math.max(maxLen, 2 * open);
            else if (open > close) { open = 0; close = 0; }
        }

        return maxLen;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P32LongestValidParentheses sol = new P32LongestValidParentheses();

        String[] tests = {")()())", "(()", "", "()(()", "()(())", "(((((("};
        int[] expected = {4, 2, 0, 2, 6, 0};

        for (int i = 0; i < tests.length; i++) {
            String s = tests[i];
            int bf = sol.longestValidParenthesesBruteForce(s);
            int dp = sol.longestValidParenthesesDP(s);
            int st = sol.longestValidParenthesesStack(s);
            int tp = sol.longestValidParenthesesTwoPass(s);
            System.out.printf("s=%-10s expected=%d bruteForce=%d dp=%d stack=%d twoPass=%d%n",
                    "\"" + s + "\"", expected[i], bf, dp, st, tp);
        }
    }
}
