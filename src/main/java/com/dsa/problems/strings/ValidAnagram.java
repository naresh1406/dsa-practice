package com.dsa.problems.strings;

import java.util.Arrays;
import java.util.HashMap;

/**
 * ============================================================
 *  LC #242 — Valid Anagram                          [EASY]
 * ============================================================
 * Given two strings s and t, return true if t is an anagram of s.
 *
 * Example: "anagram","nagaram" → true  |  "rat","car" → false
 * ============================================================
 */
public class ValidAnagram {

    // ── Approach 1: Brute Force — Sort Both Strings ──────────────────
    // Anagrams are equal when sorted.
    // Time: O(n log n)  |  Space: O(n)
    public boolean isAnagramSort(String s, String t) {
        if (s.length() != t.length()) return false;
        char[] sc = s.toCharArray(), tc = t.toCharArray();
        Arrays.sort(sc); Arrays.sort(tc);
        return Arrays.equals(sc, tc);
    }

    // ── Approach 2: Better — HashMap frequency count ─────────────────
    // Works for unicode strings too.
    // Time: O(n)  |  Space: O(k) where k = unique chars
    public boolean isAnagramMap(String s, String t) {
        if (s.length() != t.length()) return false;
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) map.merge(c, 1, Integer::sum);
        for (char c : t.toCharArray()) {
            map.merge(c, -1, Integer::sum);
            if (map.get(c) < 0) return false;
        }
        return true;
    }

    // ── Approach 3: Optimal — int[26] count array ────────────────────
    // Works for lowercase a-z only. Fastest in practice.
    // Time: O(n)  |  Space: O(1) — fixed 26 array
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int c : count) if (c != 0) return false;
        return true;
    }
}
