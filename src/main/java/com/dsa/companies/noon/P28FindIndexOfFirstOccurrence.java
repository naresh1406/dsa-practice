package com.dsa.companies.noon;

/**
 * ============================================================
 *  LC #28 — Find the Index of the First Occurrence in a String [EASY]
 * ============================================================
 * Given two strings needle and haystack, return the index of the
 * first occurrence of needle in haystack, or -1 if it does not occur.
 *
 * Example:
 *  Input : haystack="sadbutsad", needle="sad"
 *  Output: 0
 *
 * Constraints:
 *  1 <= haystack.length, needle.length <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Naive substring search re-compares characters it has
 * already matched whenever a mismatch forces it to restart — that
 * wasted re-comparison is exactly what KMP and Rabin-Karp each
 * eliminate, just via different tricks.
 *
 * TRICK 1 (KMP — Knuth-Morris-Pratt): Precompute a "longest proper
 * prefix which is also a suffix" (LPS) table for the needle. On a
 * mismatch at position j in the needle, instead of resetting j to 0
 * (and re-sliding the whole window by one), jump j to lps[j-1] — this
 * is the longest prefix of needle that we already know matches the
 * text just before the mismatch, so we never re-examine haystack
 * characters. O(n+m) time, O(m) space, and the haystack pointer NEVER
 * moves backward.
 *
 * TRICK 2 (Rabin-Karp — rolling hash): Hash the needle once, then
 * compute a ROLLING hash for every window of haystack in O(1) per
 * shift (subtract the leaving character's contribution, multiply,
 * add the entering character — like a sliding-window checksum).
 * Compare hashes first (O(1)); only do a full character comparison
 * on a hash collision. Average O(n+m), worst case O(n*m) on
 * adversarial collisions.
 *
 * WHEN TO USE WHICH: KMP has no false positives and deterministic
 * O(n+m) — preferred for a single fixed-pattern search. Rabin-Karp
 * shines when you need to search MANY patterns at once or do 2D /
 * multi-pattern matching, since the rolling-hash idea generalizes
 * (e.g., LC 1044 Longest Duplicate Substring).
 * ============================================================
 */
public class P28FindIndexOfFirstOccurrence {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Time : O(n*m)  |  Space: O(1)
    public int strStrBrute(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        for (int i = 0; i + m <= n; i++) {
            int j = 0;
            while (j < m && haystack.charAt(i + j) == needle.charAt(j)) j++;
            if (j == m) return i;
        }
        return -1;
    }

    // ── APPROACH 2: KMP (Optimal, deterministic) ──────────────────────
    // Time : O(n+m)  |  Space: O(m)
    // TRICK: lps[i] = length of the longest proper prefix of needle[0..i]
    // that is also a suffix of needle[0..i]. On mismatch, fall back the
    // needle pointer using lps instead of resetting to 0.
    public int strStrKMP(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        if (m == 0) return 0;
        int[] lps = buildLPS(needle);

        int i = 0, j = 0; // i -> haystack, j -> needle
        while (i < n) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++; j++;
                if (j == m) return i - j; // full match found
            } else if (j > 0) {
                j = lps[j - 1]; // fall back, DO NOT move i
            } else {
                i++;
            }
        }
        return -1;
    }

    private int[] buildLPS(String needle) {
        int m = needle.length();
        int[] lps = new int[m];
        int len = 0; // length of the previous longest prefix-suffix
        int i = 1;
        while (i < m) {
            if (needle.charAt(i) == needle.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        return lps;
    }

    // ── APPROACH 3: Rabin-Karp (Rolling Hash) ─────────────────────────
    // Time : O(n+m) average, O(n*m) worst case  |  Space: O(1)
    // TRICK: Maintain a polynomial rolling hash of the current haystack
    // window; sliding the window by one updates the hash in O(1)
    // instead of recomputing it from scratch.
    public int strStrRabinKarp(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        if (m == 0) return 0;
        if (m > n) return -1;

        final long BASE = 256, MOD = 1_000_000_007L;
        long needleHash = 0, windowHash = 0, highOrder = 1;
        for (int i = 0; i < m - 1; i++) highOrder = (highOrder * BASE) % MOD;

        for (int i = 0; i < m; i++) {
            needleHash = (needleHash * BASE + needle.charAt(i)) % MOD;
            windowHash = (windowHash * BASE + haystack.charAt(i)) % MOD;
        }

        for (int i = 0; i + m <= n; i++) {
            if (windowHash == needleHash && haystack.regionMatches(i, needle, 0, m)) {
                return i; // hash matched; verify chars to rule out a collision
            }
            if (i + m < n) {
                // slide window: drop haystack[i], bring in haystack[i+m]
                windowHash = (windowHash - haystack.charAt(i) * highOrder % MOD + MOD) % MOD;
                windowHash = (windowHash * BASE + haystack.charAt(i + m)) % MOD;
            }
        }
        return -1;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P28FindIndexOfFirstOccurrence sol = new P28FindIndexOfFirstOccurrence();

        System.out.println(sol.strStrBrute("sadbutsad", "sad"));      // 0
        System.out.println(sol.strStrKMP("sadbutsad", "sad"));        // 0
        System.out.println(sol.strStrRabinKarp("sadbutsad", "sad"));  // 0

        System.out.println(sol.strStrKMP("leetcode", "leeto"));       // -1
        System.out.println(sol.strStrKMP("mississippi", "issip"));    // 4
        System.out.println(sol.strStrRabinKarp("mississippi", "issip")); // 4
        System.out.println(sol.strStrKMP("aaaaa", "bba"));             // -1
    }
}
