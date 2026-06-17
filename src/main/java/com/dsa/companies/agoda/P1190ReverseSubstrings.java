package com.dsa.companies.agoda;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================
 *  LC #1190 — Reverse Substrings Between Each Pair of Parentheses [MEDIUM]
 * ============================================================
 * Given a string s containing lowercase letters and balanced parentheses,
 * reverse the substrings in each pair of parentheses from innermost to outermost.
 * Return the result without parentheses.
 *
 * Example:
 *  Input : s = "(abcd)"     → Output: "dcba"
 *  Input : s = "(u(love)i)" → Output: "iloveu"
 *  Input : s = "(ed(et(oc))el)" → Output: "leetcode"
 *
 * Constraints:
 *  1 <= s.length <= 2000
 *  s consists of lowercase English letters and balanced parentheses.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * APPROACH 1 (Stack): Stack stores characters. On '(' push a marker.
 * On ')' pop until marker, reverse those chars, push them back.
 *
 * APPROACH 2 (Wormhole/Teleport) O(n): Match each '(' with its ')'.
 * Traverse: when at '(', jump to matching ')' and switch direction.
 * When at ')', jump to matching '(' and switch direction.
 * Collect characters (not brackets) along the way.
 *
 * TRICK: The "wormhole" approach simulates traversal through nested
 * parentheses without actually reversing strings.
 * ============================================================
 */
public class P1190ReverseSubstrings {

    // ── APPROACH 1: Stack-Based Reversal ─────────────────────────────
    // Time : O(n²) worst case  |  Space: O(n)
    public String reverseParenthesesStack(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == ')') {
                // Collect until matching '('
                StringBuilder sb = new StringBuilder();
                while (stack.peek() != '(') {
                    sb.append(stack.pop());
                }
                stack.pop(); // Remove '('
                // Push reversed string back
                for (char rc : sb.toString().toCharArray()) {
                    stack.push(rc);
                }
            } else {
                stack.push(c);
            }
        }
        // Build result from stack (stack is bottom-to-top, so reverse)
        StringBuilder result = new StringBuilder();
        for (char c : stack) result.append(c);
        return result.reverse().toString();
    }

    // ── APPROACH 2: Optimal — Wormhole Teleportation O(n) ────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: Pre-compute matching brackets. When encountering a bracket,
    // "teleport" to its pair and reverse direction.
    public String reverseParentheses(String s) {
        int n = s.length();
        int[] pair = new int[n]; // pair[i] = matching bracket index
        Deque<Integer> stack = new ArrayDeque<>();

        // Pre-compute all matching pairs
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else if (s.charAt(i) == ')') {
                int j = stack.pop();
                pair[i] = j;
                pair[j] = i;
            }
        }

        // Traverse with direction flipping
        StringBuilder result = new StringBuilder();
        int i = 0, dir = 1; // dir: +1 = forward, -1 = backward
        while (i >= 0 && i < n) {
            char c = s.charAt(i);
            if (c == '(' || c == ')') {
                i = pair[i];  // Teleport to matching bracket
                dir = -dir;   // Flip direction
            } else {
                result.append(c);
            }
            i += dir;
        }
        return result.toString();
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1190ReverseSubstrings sol = new P1190ReverseSubstrings();
        System.out.println(sol.reverseParentheses("(abcd)"));       // "dcba"
        System.out.println(sol.reverseParentheses("(u(love)i)"));   // "iloveu"
        System.out.println(sol.reverseParentheses("(ed(et(oc))el)")); // "leetcode"
        System.out.println(sol.reverseParentheses("a(bcde)f"));     // "aedcbf"
    }
}
