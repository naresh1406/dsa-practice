package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #394 — Decode String                                [MEDIUM]
 * ============================================================
 * Given an encoded string of the form k[encoded_string] (possibly
 * nested), return the fully decoded string. k is a positive integer.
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
 *  s consists of lowercase letters, digits, '[' and ']'
 *  Encoding is guaranteed valid; digits only appear as counts (no
 *  digits appear as literal decoded characters, and k is a positive
 *  integer with no leading zeros beyond "0" itself).
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: nested brackets are naturally a STACK structure.
 * Every ']' resolves the INNERMOST incomplete repetition first
 * (LIFO order), so once you track "pending repeat count" and
 * "partial string built so far" explicitly, you never need
 * recursion or lookahead — a single left-to-right pass with two
 * parallel stacks suffices:
 *   - countStack: pending multipliers waiting to be applied
 *   - stringStack: the partial decoded string accumulated BEFORE
 *     entering the current bracket level (so it can be resumed
 *     after the bracket closes)
 *
 * On '[': push the current (count, partial-string-so-far) context,
 * then reset both to start building the bracket's inner content
 * fresh.
 * On ']': pop the saved context, repeat the just-finished inner
 * string `count` times, and APPEND it to the resumed outer string.
 * ============================================================
 */
public class P394DecodeString {

    // ── APPROACH 1: Recursive Descent ───────────────────────────────────
    // Time : O(maxK^depth * n) worst case (repetition blow-up dominates)
    // Space: O(depth) recursion stack + O(output length)
    // Parses recursively: a run of digits gives a count, '[' recurses
    // into the bracket body, ']' ends the current recursive call.
    private int idx;

    public String decodeStringRecursive(String s) {
        idx = 0;
        return decodeHelper(s);
    }

    private String decodeHelper(String s) {
        StringBuilder result = new StringBuilder();
        while (idx < s.length() && s.charAt(idx) != ']') {
            char c = s.charAt(idx);
            if (Character.isDigit(c)) {
                int count = 0;
                while (Character.isDigit(s.charAt(idx))) {
                    count = count * 10 + (s.charAt(idx) - '0');
                    idx++;
                }
                idx++; // consume '['
                String inner = decodeHelper(s);
                idx++; // consume ']'
                result.append(inner.repeat(count));
            } else {
                result.append(c);
                idx++;
            }
        }
        return result.toString();
    }

    // ── APPROACH 2: Optimal — iterative, two stacks ─────────────────────
    // Time : O(maxK^depth * n) worst case (output size itself can be
    //        exponential in nesting depth — inherent to the problem,
    //        not the algorithm) | practically O(output length)
    // Space: O(depth) for the stacks + O(output length)
    // TRICK: push (count, partial-string) context on '[', pop and fold
    // on ']' — no recursion needed since brackets resolve LIFO.
    public String decodeStringIterative(String s) {
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> stringStack = new ArrayDeque<>();
        StringBuilder current = new StringBuilder();
        int count = 0;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                count = count * 10 + (c - '0');
            } else if (c == '[') {
                countStack.push(count);
                stringStack.push(current);
                count = 0;
                current = new StringBuilder();
            } else if (c == ']') {
                int repeat = countStack.pop();
                StringBuilder outer = stringStack.pop();
                for (int i = 0; i < repeat; i++) outer.append(current);
                current = outer;
            } else {
                current.append(c);
            }
        }
        return current.toString();
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P394DecodeString sol = new P394DecodeString();

        String[] tests = {"3[a]2[bc]", "3[a2[c]]", "2[abc]3[cd]ef", "abc", "10[a]"};
        String[] expected = {"aaabcbc", "accaccacc", "abcabccdcdcdef", "abc", "aaaaaaaaaa"};

        for (int i = 0; i < tests.length; i++) {
            String s = tests[i];
            String rec = sol.decodeStringRecursive(s);
            String it = sol.decodeStringIterative(s);
            System.out.printf("s=%-15s expected=%-20s recursive=%-20s iterative=%s%n",
                    "\"" + s + "\"", expected[i], rec, it);
        }
    }
}
