package com.dsa.companies.binance;

import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================
 *  LC #76 — Minimum Window Substring                        [HARD]
 * ============================================================
 * Given two strings s and t, return the minimum window substring of s
 * such that every character in t (including duplicates) is included in
 * the window. Return "" if no such substring exists.
 *
 * Example:
 *  Input : s="ADOBECODEBANC", t="ABC"
 *  Output: "BANC"
 *
 * Constraints:
 *  1 <= s.length, t.length <= 10^5
 *  s and t consist of uppercase and lowercase English letters.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: "Contains all of t" is also a monotonic window property:
 * once a window contains everything required, shrinking it from the
 * left can only keep it valid or break it — never make it "more valid".
 * So once valid, greedily shrink to find the smallest valid window
 * before expanding again. This is the classic two-pointer template.
 *
 * TRICK: precompute `need` = frequency map of t. As the window expands,
 * decrement a counter `need[c]` only when c is actually a character we
 * still need (need[c] was > 0 before this occurrence) — track how many
 * DISTINCT required characters have been fully satisfied (`formed`),
 * not how many characters have been consumed. The window is valid
 * exactly when `formed == required` (required = need.size()).
 *
 * WHY NOT re-check the whole `need` map every step? That risks O(n*26)
 * or worse. Tracking a single `formed` counter that increments/decrements
 * in O(1) keeps each window-validity check O(1), giving overall O(n+m).
 * ============================================================
 */
public class P76MinimumWindowSubstring {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Generate every substring, check if it contains all of t's chars.
    // Time : O(n^2 * m)  |  Space: O(m)
    public String minWindowBrute(String s, String t) {
        if (s.isEmpty() || t.isEmpty()) return "";
        int n = s.length();
        String best = "";

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                String candidate = s.substring(i, j + 1);
                if (containsAll(candidate, t)) {
                    if (best.isEmpty() || candidate.length() < best.length()) {
                        best = candidate;
                    }
                    break; // any longer window starting at i is strictly worse
                }
            }
        }
        return best;
    }

    private boolean containsAll(String window, String t) {
        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) need.merge(c, 1, Integer::sum);
        for (char c : window.toCharArray()) {
            if (need.containsKey(c)) {
                need.put(c, need.get(c) - 1);
                if (need.get(c) == 0) need.remove(c);
            }
        }
        return need.isEmpty();
    }

    // ── APPROACH 2: Optimal — Sliding Window + need/formed counters ───
    // Time : O(n + m)  |  Space: O(m)
    public String minWindow(String s, String t) {
        if (s.isEmpty() || t.isEmpty() || s.length() < t.length()) return "";

        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) need.merge(c, 1, Integer::sum);
        int required = need.size();

        Map<Character, Integer> windowCount = new HashMap<>();
        int formed = 0; // number of distinct chars in `need` fully satisfied by the window

        int left = 0;
        int bestLen = Integer.MAX_VALUE, bestLeft = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            windowCount.merge(c, 1, Integer::sum);

            if (need.containsKey(c) && windowCount.get(c).intValue() == need.get(c).intValue()) {
                formed++;
            }

            // window is valid: shrink from the left as much as possible
            while (left <= right && formed == required) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestLeft = left;
                }

                char leftChar = s.charAt(left);
                windowCount.put(leftChar, windowCount.get(leftChar) - 1);
                if (need.containsKey(leftChar) && windowCount.get(leftChar).intValue() < need.get(leftChar).intValue()) {
                    formed--;
                }
                left++;
            }
        }

        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestLeft, bestLeft + bestLen);
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P76MinimumWindowSubstring sol = new P76MinimumWindowSubstring();

        System.out.println(sol.minWindowBrute("ADOBECODEBANC", "ABC")); // expected: "BANC"
        System.out.println(sol.minWindow("ADOBECODEBANC", "ABC"));      // expected: "BANC"
        System.out.println(sol.minWindow("a", "a"));                    // expected: "a"
        System.out.println(sol.minWindow("a", "aa"));                   // expected: ""
        System.out.println(sol.minWindow("aa", "aa"));                  // expected: "aa"
    }
}
