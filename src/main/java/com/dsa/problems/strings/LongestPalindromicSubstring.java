package com.dsa.problems.strings;

/**
 * ============================================================
 *  LC #5 — Longest Palindromic Substring            [MEDIUM]
 * ============================================================
 * Return the longest palindromic substring in s.
 *
 * Example: "babad" → "bab" (or "aba")  |  "cbbd" → "bb"
 * ============================================================
 */
public class LongestPalindromicSubstring {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Check every substring if it's a palindrome.
    // Time: O(n³)  |  Space: O(1)
    public String longestPalindromeBrute(String s) {
        String longest = "";
        for (int i = 0; i < s.length(); i++)
            for (int j = i; j < s.length(); j++) {
                String sub = s.substring(i, j + 1);
                if (isPalin(sub) && sub.length() > longest.length()) longest = sub;
            }
        return longest;
    }
    private boolean isPalin(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) if (s.charAt(l++) != s.charAt(r--)) return false;
        return true;
    }

    // ── Approach 2: Better — Dynamic Programming ─────────────────────
    // dp[i][j] = true if s[i..j] is a palindrome.
    // Time: O(n²)  |  Space: O(n²)
    public String longestPalindromeDP(String s) {
        int n = s.length(), start = 0, maxLen = 1;
        boolean[][] dp = new boolean[n][n];
        for (int i = 0; i < n; i++) dp[i][i] = true;
        for (int i = 0; i < n - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) { dp[i][i+1] = true; start = i; maxLen = 2; }
        }
        for (int len = 3; len <= n; len++)
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j) && dp[i+1][j-1]) {
                    dp[i][j] = true;
                    if (len > maxLen) { start = i; maxLen = len; }
                }
            }
        return s.substring(start, start + maxLen);
    }

    // ── Approach 3: Optimal — Expand Around Centre ───────────────────
    // For every centre (single char or between two chars), expand outward.
    // Time: O(n²)  |  Space: O(1)
    private int resStart, resLen;

    public String longestPalindrome(String s) {
        resStart = 0; resLen = 1;
        for (int i = 0; i < s.length(); i++) {
            expandAroundCenter(s, i, i);       // odd-length palindromes
            expandAroundCenter(s, i, i + 1);   // even-length palindromes
        }
        return s.substring(resStart, resStart + resLen);
    }

    private void expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--; right++;
        }
        int len = right - left - 1;
        if (len > resLen) { resLen = len; resStart = left + 1; }
    }
}
