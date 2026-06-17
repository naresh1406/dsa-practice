package com.dsa.companies.agoda;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================
 *  LC #20 — Valid Parentheses                              [EASY]
 * ============================================================
 * Given a string s containing '(', ')', '{', '}', '[', ']', determine
 * if the input string is valid. Open brackets must be closed by the
 * same type in the correct order. An empty string is valid.
 *
 * Example:
 *  Input : s = "()[]{}"  →  true
 *  Input : s = "([)]"    →  false
 *  Input : s = "{[]}"    →  true
 *
 * Constraints:
 *  1 <= s.length <= 10^4
 *  s consists of parentheses characters only.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Use a stack.
 *  - Push opening brackets.
 *  - For closing brackets: if stack is empty or top doesn't match → false.
 *
 * TRICK 1: Push the EXPECTED CLOSING bracket when you see an opening.
 * Then for each closing bracket, just check if top == current char.
 * Cleaner than storing opening brackets and doing the mapping check.
 *
 * TRICK 2: Early return if string length is odd → always invalid.
 *
 * TRICK 3 (Counter): For single bracket type, a counter suffices (no stack).
 * ============================================================
 */
public class P20ValidParentheses {

    // ── APPROACH 1: Stack (Standard) ─────────────────────────────────
    // Time : O(n)  |  Space: O(n)
    public boolean isValidStandard(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == '}' && top != '{') return false;
                if (c == ']' && top != '[') return false;
            }
        }
        return stack.isEmpty();
    }

    // ── APPROACH 2: Optimal — Push Expected Closing Bracket ──────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: When seeing '(', push ')' onto stack. Comparison is direct.
    public boolean isValid(String s) {
        if (s.length() % 2 != 0) return false; // Odd length → always invalid
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') stack.push(')');
            else if (c == '{') stack.push('}');
            else if (c == '[') stack.push(']');
            else if (stack.isEmpty() || stack.pop() != c) return false;
        }
        return stack.isEmpty();
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P20ValidParentheses sol = new P20ValidParentheses();
        System.out.println(sol.isValid("()"));      // true
        System.out.println(sol.isValid("()[]{}")); // true
        System.out.println(sol.isValid("(]"));     // false
        System.out.println(sol.isValid("([)]"));   // false
        System.out.println(sol.isValid("{[]}"));   // true
    }
}
