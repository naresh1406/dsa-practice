package com.dsa.companies.noon;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================
 *  LC #242 — Valid Anagram                                [EASY]
 * ============================================================
 * Given two strings s and t, return true if t is an anagram of s
 * (same letters, same multiplicity, any order).
 *
 * Example:
 *  Input : s="anagram", t="nagaram"
 *  Output: true
 *
 * Constraints:
 *  1 <= s.length, t.length <= 5*10^4
 *  s and t consist of lowercase English letters (follow-up: Unicode)
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Two strings are anagrams iff they have IDENTICAL
 * character frequency distributions. You never need to know WHERE a
 * character is, only HOW MANY of each you have — so any approach that
 * collapses both strings into a "frequency fingerprint" and compares
 * fingerprints will work.
 *
 * TRICK (optimal): Use a fixed-size int[26] counter. Walk s incrementing
 * counts, walk t decrementing the SAME array. If the strings are
 * anagrams, every slot returns to exactly 0. This avoids sorting
 * (O(n log n)) and avoids a HashMap's overhead (boxing, hashing) when
 * the alphabet is small and known — O(n) time, O(1) space (26 is a
 * constant).
 *
 * FOLLOW-UP: "What if input could be Unicode?" — int[26] no longer
 * works because the alphabet is unbounded. Switch to a HashMap<Character,
 * Integer> frequency counter; same algorithm, just O(n) space instead
 * of O(1).
 * ============================================================
 */
public class P242ValidAnagram {

    // ── APPROACH 1: Brute Force — Sort & Compare ──────────────────────
    // Time : O(n log n)  |  Space: O(n) for the char arrays
    // TRICK: Anagrams become IDENTICAL strings once both are sorted.
    public boolean isAnagramSort(String s, String t) {
        if (s.length() != t.length()) return false;
        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();
        Arrays.sort(sArr);
        Arrays.sort(tArr);
        return Arrays.equals(sArr, tArr);
    }

    // ── APPROACH 2: Optimal — Fixed-Size Frequency Array ──────────────
    // Time : O(n)  |  Space: O(1) (26 lowercase letters)
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }
        for (int f : freq) if (f != 0) return false;
        return true;
    }

    // ── FOLLOW-UP: Unicode input — HashMap frequency counter ──────────
    // Time : O(n)  |  Space: O(k) where k = number of distinct characters
    public boolean isAnagramUnicode(String s, String t) {
        if (s.length() != t.length()) return false;
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) freq.merge(c, 1, Integer::sum);
        for (char c : t.toCharArray()) {
            Integer count = freq.get(c);
            if (count == null || count == 0) return false;
            freq.put(c, count - 1);
        }
        return true;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P242ValidAnagram sol = new P242ValidAnagram();

        System.out.println(sol.isAnagram("anagram", "nagaram"));        // true
        System.out.println(sol.isAnagram("rat", "car"));                // false
        System.out.println(sol.isAnagramSort("anagram", "nagaram"));    // true
        System.out.println(sol.isAnagramUnicode("héllo", "olléh"));     // true
    }
}
