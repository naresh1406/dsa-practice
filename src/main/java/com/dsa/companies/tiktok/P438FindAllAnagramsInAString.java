package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #438 — Find All Anagrams in a String                  [MEDIUM]
 * ============================================================
 * Given two strings `s` and `p`, return an array of all the start
 * indices of `p`'s anagrams in `s`.
 *
 * Example:
 *  Input : s = "cbaebabacd", p = "abc"
 *  Output: [0, 6]
 *
 * Constraints:
 *  1 <= s.length, p.length <= 3*10^4, lowercase English letters
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: an anagram window is just "a window whose 26-letter
 * frequency histogram exactly equals p's histogram". The window size
 * is FIXED at |p|, so this is the easiest kind of sliding window —
 * you never need to decide when to grow/shrink, just slide by one.
 *
 * OPTIMIZATION TRICK: naively comparing two int[26] arrays every slide
 * costs O(26) per step (O(26n) total — fine, but avoidable). Instead,
 * maintain a single integer `matches` = "how many of the 26 letters
 * currently have EXACTLY the count required by p". Incrementing/
 * decrementing a letter's count can only ever push that ONE letter's
 * match status from true->false or false->true, so `matches` can be
 * updated in O(1) per character enter/exit, and the window is a full
 * anagram iff matches == 26.
 * ============================================================
 */
public class P438FindAllAnagramsInAString {

    // ── APPROACH 1: Brute Force — fresh frequency map per window ───────
    // Time : O(n*26) ~ O(n)  |  Space: O(26)
    // For every window of length |p|, build a fresh count array and
    // compare it to p's count array.
    public List<Integer> findAnagramsBruteForce(String s, String p) {
        List<Integer> result = new ArrayList<>();
        int n = s.length(), m = p.length();
        if (m > n) return result;

        int[] pCount = new int[26];
        for (char c : p.toCharArray()) pCount[c - 'a']++;

        for (int i = 0; i + m <= n; i++) {
            int[] windowCount = new int[26];
            for (int j = i; j < i + m; j++) windowCount[s.charAt(j) - 'a']++;
            if (Arrays.equals(windowCount, pCount)) result.add(i);
        }
        return result;
    }

    // ── APPROACH 2 (optimal): Fixed-size sliding window + matches counter ─
    // Time : O(n)  |  Space: O(26)
    // TRICK: track `matches` = count of letters whose current window
    // frequency exactly equals p's required frequency; slide is O(1)
    // amortized instead of O(26) array comparison per step.
    public List<Integer> findAnagramsOptimal(String s, String p) {
        List<Integer> result = new ArrayList<>();
        int n = s.length(), m = p.length();
        if (m > n) return result;

        int[] need = new int[26];
        for (char c : p.toCharArray()) need[c - 'a']++;
        int[] window = new int[26];

        // Letters NOT in p trivially satisfy window[c]==need[c]==0 from the
        // start, so `matches` must be seeded with them, not start at 0.
        int matches = 0;
        for (int c = 0; c < 26; c++) if (need[c] == 0) matches++;

        for (int i = 0; i < n; i++) {
            int inChar = s.charAt(i) - 'a';
            window[inChar]++;
            if (window[inChar] == need[inChar]) matches++;
            else if (window[inChar] == need[inChar] + 1) matches--; // just overshot

            if (i >= m) {
                int outChar = s.charAt(i - m) - 'a';
                if (window[outChar] == need[outChar]) matches--;
                else if (window[outChar] == need[outChar] + 1) matches++; // just fixed by removal
                window[outChar]--;
            }

            if (i >= m - 1 && matches == 26) result.add(i - m + 1);
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P438FindAllAnagramsInAString sol = new P438FindAllAnagramsInAString();
        System.out.println(sol.findAnagramsBruteForce("cbaebabacd", "abc")); // [0, 6]
        System.out.println(sol.findAnagramsOptimal("cbaebabacd", "abc"));    // [0, 6]

        System.out.println(sol.findAnagramsBruteForce("abab", "ab"));        // [0, 1, 2]
        System.out.println(sol.findAnagramsOptimal("abab", "ab"));           // [0, 1, 2]

        System.out.println(sol.findAnagramsOptimal("a", "ab"));              // []
    }
}
