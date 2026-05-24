package com.dsa.problems.strings;

/**
 * ============================================================
 *  LC #647 — Palindromic Substrings                 [MEDIUM]
 * ============================================================
 * Count how many substrings of s are palindromes.
 *
 * Example: "abc" → 3  |  "aaa" → 6
 * ============================================================
 */
public class PalindromicSubstrings {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Check every substring.
    // Time: O(n³)  |  Space: O(1)
    public int countSubstringsBrute(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++)
            for (int j = i; j < s.length(); j++)
                if (isPalin(s, i, j)) count++;
        return count;
    }
    private boolean isPalin(String s, int l, int r) {
        while (l < r) if (s.charAt(l++) != s.charAt(r--)) return false;
        return true;
    }

    // ── Approach 2: Better — DP ──────────────────────────────────────
    // dp[i][j] = is s[i..j] a palindrome?
    // Time: O(n²)  |  Space: O(n²)
    public int countSubstringsDP(String s) {
        int n = s.length(), count = 0;
        boolean[][] dp = new boolean[n][n];
        for (int len = 1; len <= n; len++)
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j) && (len <= 2 || dp[i+1][j-1])) {
                    dp[i][j] = true; count++;
                }
            }
        return count;
    }

    // ── Approach 3: Optimal — Expand Around Centre ───────────────────
    // Time: O(n²)  |  Space: O(1)
    public int countSubstrings(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            count += expand(s, i, i);     // odd-length
            count += expand(s, i, i + 1); // even-length
        }
        return count;
    }
    private int expand(String s, int l, int r) {
        int count = 0;
        while (l >= 0 && r < s.length() && s.charAt(l--) == s.charAt(r++)) count++;
        return count;
    }
}
