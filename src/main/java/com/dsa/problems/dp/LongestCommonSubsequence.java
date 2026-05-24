package com.dsa.problems.dp;

import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================
 *  LC #1143 — Longest Common Subsequence            [MEDIUM]
 * ============================================================
 * Find the length of the longest common subsequence of two strings.
 *
 * Example: "abcde","ace" → 3  |  "abc","abc" → 3  |  "abc","def" → 0
 * ============================================================
 */
public class LongestCommonSubsequence {

    // ── Approach 1: Brute Force — Recursion ──────────────────────────
    // Recursively explore both match and skip cases.
    // Time: O(2^(m+n))  |  Space: O(m+n) stack
    public int lcsBrute(String s1, String s2, int i, int j) {
        if (i == s1.length() || j == s2.length()) return 0;
        if (s1.charAt(i) == s2.charAt(j))
            return 1 + lcsBrute(s1, s2, i + 1, j + 1);
        return Math.max(lcsBrute(s1, s2, i + 1, j), lcsBrute(s1, s2, i, j + 1));
    }

    // ── Approach 2: Better — Top-Down Memoization ────────────────────
    // Time: O(m*n)  |  Space: O(m*n)
    public int lcsMemo(String s1, String s2) {
        return memoHelper(s1, s2, 0, 0, new HashMap<>());
    }
    private int memoHelper(String s1, String s2, int i, int j, Map<String, Integer> memo) {
        if (i == s1.length() || j == s2.length()) return 0;
        String key = i + "," + j;
        if (memo.containsKey(key)) return memo.get(key);
        int res;
        if (s1.charAt(i) == s2.charAt(j)) res = 1 + memoHelper(s1, s2, i + 1, j + 1, memo);
        else res = Math.max(memoHelper(s1, s2, i + 1, j, memo), memoHelper(s1, s2, i, j + 1, memo));
        memo.put(key, res);
        return res;
    }

    // ── Approach 3: Optimal — Bottom-Up 2D DP ────────────────────────
    // dp[i][j] = LCS of s1[0..i-1] and s2[0..j-1]
    // Time: O(m*n)  |  Space: O(m*n)
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++)
            for (int j = 1; j <= n; j++)
                dp[i][j] = (text1.charAt(i-1) == text2.charAt(j-1))
                        ? dp[i-1][j-1] + 1
                        : Math.max(dp[i-1][j], dp[i][j-1]);
        return dp[m][n];
    }

    // ── Approach 4: Space-Optimized DP ───────────────────────────────
    // Only two rows needed.
    // Time: O(m*n)  |  Space: O(min(m,n))
    public int longestCommonSubsequenceOpt(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        int[] prev = new int[n + 1], curr = new int[n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++)
                curr[j] = (text1.charAt(i-1) == text2.charAt(j-1))
                        ? prev[j-1] + 1 : Math.max(prev[j], curr[j-1]);
            int[] tmp = prev; prev = curr; curr = tmp;
            java.util.Arrays.fill(curr, 0);
        }
        return prev[n];
    }
}
