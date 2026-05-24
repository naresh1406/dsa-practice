package com.dsa.problems.dp;

/**
 * ============================================================
 *  LC #62 — Unique Paths                            [MEDIUM]
 * ============================================================
 * A robot moves from top-left to bottom-right of m×n grid.
 * It can only move right or down. Count unique paths.
 *
 * Example: m=3, n=7 → 28  |  m=3, n=2 → 3
 * ============================================================
 */
public class UniquePaths {

    // ── Approach 1: Brute Force — Recursion ──────────────────────────
    // Explore all paths recursively.
    // Time: O(2^(m+n))  |  Space: O(m+n) stack
    public int uniquePathsBrute(int m, int n) {
        if (m == 1 || n == 1) return 1;
        return uniquePathsBrute(m - 1, n) + uniquePathsBrute(m, n - 1);
    }

    // ── Approach 2: Better — Top-Down DP (Memoization) ───────────────
    // Time: O(m*n)  |  Space: O(m*n)
    public int uniquePathsMemo(int m, int n) {
        return dp(m, n, new int[m + 1][n + 1]);
    }
    private int dp(int m, int n, int[][] memo) {
        if (m == 1 || n == 1) return 1;
        if (memo[m][n] != 0) return memo[m][n];
        return memo[m][n] = dp(m - 1, n, memo) + dp(m, n - 1, memo);
    }

    // ── Approach 3: Better — Bottom-Up 2D DP ─────────────────────────
    // dp[i][j] = unique paths to reach (i,j).
    // Time: O(m*n)  |  Space: O(m*n)
    public int uniquePathsDP(int m, int n) {
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) dp[i][0] = 1;
        for (int j = 0; j < n; j++) dp[0][j] = 1;
        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++)
                dp[i][j] = dp[i-1][j] + dp[i][j-1];
        return dp[m-1][n-1];
    }

    // ── Approach 4: Optimal — O(n) Space ─────────────────────────────
    // Only keep the previous row.
    // Time: O(m*n)  |  Space: O(n)
    public int uniquePaths(int m, int n) {
        int[] row = new int[n];
        java.util.Arrays.fill(row, 1);
        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++)
                row[j] += row[j - 1];
        return row[n - 1];
    }
}
