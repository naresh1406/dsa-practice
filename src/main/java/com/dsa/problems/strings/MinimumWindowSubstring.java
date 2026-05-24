package com.dsa.problems.strings;

import java.util.HashMap;

/**
 * ============================================================
 *  LC #76 — Minimum Window Substring               [HARD]
 * ============================================================
 * Find the minimum window in s that contains all chars of t.
 * Return "" if none exists.
 *
 * Example: s="ADOBECODEBANC", t="ABC" → "BANC"
 * ============================================================
 */
public class MinimumWindowSubstring {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Try every substring; check if it contains all chars of t.
    // Time: O(n² * |t|)  |  Space: O(|t|)
    public String minWindowBrute(String s, String t) {
        String res = "";
        for (int i = 0; i < s.length(); i++)
            for (int j = i; j < s.length(); j++) {
                String sub = s.substring(i, j + 1);
                if (contains(sub, t) && (res.isEmpty() || sub.length() < res.length()))
                    res = sub;
            }
        return res;
    }
    private boolean contains(String window, String t) {
        HashMap<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) need.merge(c, 1, Integer::sum);
        for (char c : window.toCharArray()) {
            need.merge(c, -1, Integer::sum);
            if (need.get(c) == 0) need.remove(c);
        }
        return need.isEmpty();
    }

    // ── Approach 2: Optimal — Sliding Window + Two HashMaps ──────────
    // Expand right; when window is valid, shrink left to minimise.
    // Time: O(|s| + |t|)  |  Space: O(|s| + |t|)
    public String minWindow(String s, String t) {
        if (s.isEmpty() || t.isEmpty()) return "";

        HashMap<Character, Integer> need = new HashMap<>(), window = new HashMap<>();
        for (char c : t.toCharArray()) need.merge(c, 1, Integer::sum);

        int have = 0, required = need.size();
        int left = 0, minLen = Integer.MAX_VALUE, minLeft = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            window.merge(c, 1, Integer::sum);
            if (need.containsKey(c) && window.get(c).equals(need.get(c))) have++;

            while (have == required) {
                // Update result
                if (right - left + 1 < minLen) { minLen = right - left + 1; minLeft = left; }
                // Shrink from left
                char lc = s.charAt(left++);
                window.merge(lc, -1, Integer::sum);
                if (need.containsKey(lc) && window.get(lc) < need.get(lc)) have--;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minLeft, minLeft + minLen);
    }
}
