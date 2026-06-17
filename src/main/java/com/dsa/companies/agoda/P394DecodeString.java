package com.dsa.companies.agoda;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================
 *  LC #394 — Decode String                                [MEDIUM]
 * ============================================================
 * Given an encoded string, return its decoded string.
 * Encoding rule: k[encoded_string] means repeat encoded_string k times.
 * k is always a positive integer. Input is always valid.
 *
 * Example:
 *  Input : "3[a]2[bc]"
 *  Output: "aaabcbc"
 *
 *  Input : "3[a2[c]]"
 *  Output: "accaccacc"
 *
 * Constraints:
 *  1 <= s.length <= 30
 *  s consists of lowercase letters, digits, and brackets.
 *  k is in range [1, 300].
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Use a stack to handle nested encoding.
 * When we see '[', push current string and count onto stack.
 * When we see ']', pop and concatenate k times.
 *
 * TRICK: Two stacks — one for counts, one for partial strings.
 * The current string being built is always the "innermost" layer.
 *
 * PATTERN: Stack-based nested structure parsing (similar to valid parens).
 * ============================================================
 */
public class P394DecodeString {

    // ── APPROACH 1: Brute Force — Recursive ──────────────────────────
    // Recursively decode inner brackets first.
    // Time : O(maxK^depth * n)  |  Space: O(n) call stack
    public String decodeStringRecursive(String s) {
        int[] idx = {0};
        return decode(s, idx);
    }

    private String decode(String s, int[] idx) {
        StringBuilder sb = new StringBuilder();
        while (idx[0] < s.length() && s.charAt(idx[0]) != ']') {
            if (Character.isDigit(s.charAt(idx[0]))) {
                int k = 0;
                while (Character.isDigit(s.charAt(idx[0]))) {
                    k = k * 10 + (s.charAt(idx[0]++) - '0');
                }
                idx[0]++; // skip '['
                String inner = decode(s, idx);
                idx[0]++; // skip ']'
                sb.append(inner.repeat(k));
            } else {
                sb.append(s.charAt(idx[0]++));
            }
        }
        return sb.toString();
    }

    // ── APPROACH 2: Optimal — Iterative with Stack ───────────────────
    // Time : O(maxK^depth * n)  |  Space: O(n) for stack
    // TRICK: Two stacks — one for repeat counts, one for prefix strings.
    public String decodeString(String s) {
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> strStack = new ArrayDeque<>();
        StringBuilder current = new StringBuilder();
        int k = 0;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                k = k * 10 + (c - '0');          // Build multi-digit number
            } else if (c == '[') {
                countStack.push(k);               // Save count for this level
                strStack.push(current);           // Save string before this bracket
                current = new StringBuilder();    // Start fresh for inner content
                k = 0;
            } else if (c == ']') {
                int repeat = countStack.pop();
                StringBuilder prev = strStack.pop();
                prev.append(current.toString().repeat(repeat)); // Expand
                current = prev;                   // Restore outer context
            } else {
                current.append(c);
            }
        }
        return current.toString();
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P394DecodeString sol = new P394DecodeString();
        System.out.println(sol.decodeString("3[a]2[bc]"));    // aaabcbc
        System.out.println(sol.decodeString("3[a2[c]]"));     // accaccacc
        System.out.println(sol.decodeString("2[abc]3[cd]ef")); // abcabccdcdcdef
        System.out.println(sol.decodeString("100[ab]"));       // ab * 100
    }
}
