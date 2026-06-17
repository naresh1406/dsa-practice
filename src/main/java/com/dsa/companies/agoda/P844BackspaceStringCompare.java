package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #844 — Backspace String Compare                      [EASY]
 * ============================================================
 * Given two strings s and t, return true if they are equal when
 * both are typed into empty text editors. '#' means a backspace character.
 * Note that after backspacing an empty text, the text will continue empty.
 *
 * Example:
 *  Input : s="ab#c", t="ad#c"
 *  Output: true  (both become "ac")
 *
 * Constraints:
 *  1 <= s.length, t.length <= 200
 *  s and t only contain lowercase letters and '#'.
 *
 * FOLLOW-UP: O(n) time and O(1) space.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT (O(1) space): Process both strings RIGHT TO LEFT.
 * Use a "skip" counter: when '#' seen, increment skip.
 * When a letter seen and skip > 0, skip it (decrement skip).
 * Compare the first unprocessed character from each string.
 *
 * TRICK: Iterating backwards means we know exactly which characters
 * '#' erases without building a new string.
 *
 * PATTERN: Two-pointer reverse traversal for backspace simulation.
 * ============================================================
 */
public class P844BackspaceStringCompare {

    // ── APPROACH 1: Build Resulting String ────────────────────────────
    // Time : O(n+m)  |  Space: O(n+m)
    public boolean backspaceCompareBuild(String s, String t) {
        return process(s).equals(process(t));
    }

    private String process(String str) {
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (c == '#') {
                if (sb.length() > 0) sb.deleteCharAt(sb.length() - 1);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // ── APPROACH 2: Optimal — Two Pointers (Right to Left) ───────────
    // Time : O(n+m)  |  Space: O(1)
    // TRICK: Traverse from the end. Use "skip" counter for backspaces.
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1, j = t.length() - 1;
        int skipS = 0, skipT = 0;

        while (i >= 0 || j >= 0) {
            // Find next valid character in s
            while (i >= 0) {
                if (s.charAt(i) == '#') { skipS++; i--; }
                else if (skipS > 0)     { skipS--; i--; }
                else break;
            }
            // Find next valid character in t
            while (j >= 0) {
                if (t.charAt(j) == '#') { skipT++; j--; }
                else if (skipT > 0)     { skipT--; j--; }
                else break;
            }

            // Compare valid characters
            if (i >= 0 && j >= 0 && s.charAt(i) != t.charAt(j)) return false;
            if ((i >= 0) != (j >= 0)) return false; // One string exhausted, other not
            i--;
            j--;
        }
        return true;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P844BackspaceStringCompare sol = new P844BackspaceStringCompare();
        System.out.println(sol.backspaceCompare("ab#c", "ad#c"));  // true
        System.out.println(sol.backspaceCompare("ab##", "c#d#"));  // true
        System.out.println(sol.backspaceCompare("a#c", "b"));      // false
        System.out.println(sol.backspaceCompare("y#fo##f", "y#f#o##f")); // true
    }
}
