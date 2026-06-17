package com.dsa.companies.noon;

/**
 * ============================================================
 *  LC #1143 — Longest Common Subsequence                 [MEDIUM]
 * ============================================================
 * Given two strings text1 and text2, return the length of their
 * longest common SUBSEQUENCE (not necessarily contiguous, but order
 * preserved), or 0 if none exists.
 *
 * Example:
 *  Input : text1="abcde", text2="ace"
 *  Output: 3  ("ace")
 *
 * Constraints:
 *  1 <= text1.length, text2.length <= 1000
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Compare the strings from the END. Let i, j be the
 * remaining lengths of text1, text2 to consider.
 *   - If the LAST characters match: text1[i-1] == text2[j-1], that
 *     character MUST be part of an optimal LCS (you can always shift
 *     a matching pair to align without losing length) -> answer =
 *     1 + LCS(i-1, j-1).
 *   - If they don't match: the LCS can't use BOTH last characters, so
 *     it's the best of dropping one or the other -> answer =
 *     max(LCS(i-1, j), LCS(i, j-1)).
 * This recurrence has overlapping subproblems keyed by just (i, j) —
 * exactly like Knapsack, the brute-force recursion tree is exponential
 * but the DISTINCT subproblems are only O(n*m).
 *
 * TRICK 1 (Memoization): cache by (i, j) — turns exponential brute
 * force into O(n*m).
 *
 * TRICK 2 (Bottom-up 2D table): dp[i][j] = LCS length using the first
 * i chars of text1 and first j chars of text2; build up from dp[0][*]
 * = dp[*][0] = 0 (empty prefix has no common subsequence).
 *
 * TRICK 3 (Space-optimized 1D): dp[i][j] only ever needs row i-1, so
 * keep just TWO rows (previous + current) instead of the full table —
 * same O(n*m) time, O(min(n,m)) space (iterate over the shorter string
 * as columns).
 * ============================================================
 */
public class P1143LongestCommonSubsequence {

    // ── APPROACH 1: Brute Force Recursion ─────────────────────────────
    // Time : O(2^(n+m))  |  Space: O(n+m) recursion depth
    public int longestCommonSubsequenceBrute(String text1, String text2) {
        return brute(text1, text2, text1.length(), text2.length());
    }

    private int brute(String t1, String t2, int i, int j) {
        if (i == 0 || j == 0) return 0;
        if (t1.charAt(i - 1) == t2.charAt(j - 1)) {
            return 1 + brute(t1, t2, i - 1, j - 1);
        }
        return Math.max(brute(t1, t2, i - 1, j), brute(t1, t2, i, j - 1));
    }

    // ── APPROACH 2: Top-Down Memoization ──────────────────────────────
    // Time : O(n*m)  |  Space: O(n*m)
    public int longestCommonSubsequenceMemo(String text1, String text2) {
        Integer[][] memo = new Integer[text1.length() + 1][text2.length() + 1];
        return memoHelper(text1, text2, text1.length(), text2.length(), memo);
    }

    private int memoHelper(String t1, String t2, int i, int j, Integer[][] memo) {
        if (i == 0 || j == 0) return 0;
        if (memo[i][j] != null) return memo[i][j];

        int result;
        if (t1.charAt(i - 1) == t2.charAt(j - 1)) {
            result = 1 + memoHelper(t1, t2, i - 1, j - 1, memo);
        } else {
            result = Math.max(memoHelper(t1, t2, i - 1, j, memo), memoHelper(t1, t2, i, j - 1, memo));
        }
        return memo[i][j] = result;
    }

    // ── APPROACH 3: Bottom-Up 2D DP ────────────────────────────────────
    // Time : O(n*m)  |  Space: O(n*m)
    public int longestCommonSubsequenceDP2D(String text1, String text2) {
        int n = text1.length(), m = text2.length();
        int[][] dp = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[n][m];
    }

    // ── APPROACH 4: Space-Optimized 1D DP (Optimal) ────────────────────
    // Time : O(n*m)  |  Space: O(min(n,m))
    public int longestCommonSubsequence(String text1, String text2) {
        // ensure text2 is the shorter string so the row is as small as possible
        if (text2.length() > text1.length()) { String tmp = text1; text1 = text2; text2 = tmp; }
        int n = text1.length(), m = text2.length();

        int[] prev = new int[m + 1];
        int[] curr = new int[m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    curr[j] = 1 + prev[j - 1];
                } else {
                    curr[j] = Math.max(prev[j], curr[j - 1]);
                }
            }
            int[] tmp = prev; prev = curr; curr = tmp;
            java.util.Arrays.fill(curr, 0);
        }
        return prev[m];
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1143LongestCommonSubsequence sol = new P1143LongestCommonSubsequence();

        System.out.println(sol.longestCommonSubsequence("abcde", "ace"));         // 3
        System.out.println(sol.longestCommonSubsequenceBrute("abcde", "ace"));    // 3
        System.out.println(sol.longestCommonSubsequenceMemo("abcde", "ace"));     // 3
        System.out.println(sol.longestCommonSubsequenceDP2D("abcde", "ace"));     // 3

        System.out.println(sol.longestCommonSubsequence("abc", "abc"));           // 3
        System.out.println(sol.longestCommonSubsequence("abc", "def"));           // 0
    }
}
