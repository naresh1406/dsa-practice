package com.dsa.companies.agoda;

/**
 * ============================================================
 * LC #63 — Unique Paths II                               [MEDIUM]
 * ============================================================
 * A robot is in the top-left corner of an m x n grid. It can only
 * move right or down. Some cells have obstacles (1 = obstacle, 0 = free).
 * Find the number of unique paths from top-left to bottom-right.
 * <p>
 * Example:
 * Input : obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]]
 * Output: 2
 * <p>
 * Constraints:
 * m == obstacleGrid.length, n == obstacleGrid[i].length
 * 1 <= m, n <= 100
 * obstacleGrid[i][j] is 0 or 1.
 * <p>
 * ============================================================
 * SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: dp[i][j] = number of ways to reach (i,j).
 * - If obstacle: dp[i][j] = 0
 * - Else:        dp[i][j] = dp[i-1][j] + dp[i][j-1]
 * <p>
 * TRICK: Solve in-place by modifying the grid, or use a 1D dp array
 * to reduce space from O(m*n) to O(n).
 * <p>
 * EDGE CASE: If start or end has an obstacle, answer is 0.
 * ============================================================
 */
public class P63UniquePathsII {

    // ── APPROACH 1: Recursion + Memoization (Top-Down) ───────────────
    // Time : O(m*n)  |  Space: O(m*n)
    public int uniquePathsWithObstaclesRecursive(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        Integer[][] memo = new Integer[m][n];
        return dfs(grid, 0, 0, memo);
    }

    private int dfs(int[][] grid, int i, int j, Integer[][] memo) {
        int m = grid.length, n = grid[0].length;
        if (i >= m || j >= n || grid[i][j] == 1) return 0;
        if (i == m - 1 && j == n - 1) return 1;
        if (memo[i][j] != null) return memo[i][j];
        memo[i][j] = dfs(grid, i + 1, j, memo) + dfs(grid, i, j + 1, memo);
        return memo[i][j];
    }

    // ── APPROACH 2: DP — 2D Table (Bottom-Up) ────────────────────────
    // Time : O(m*n)  |  Space: O(m*n)
    public int uniquePathsWithObstacles2D(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        if (grid[0][0] == 1 || grid[m - 1][n - 1] == 1) return 0;

        int[][] dp = new int[m][n];
        dp[0][0] = 1;

        // Fill first column
        for (int i = 1; i < m; i++) {
            dp[i][0] = (grid[i][0] == 0) ? dp[i - 1][0] : 0;
        }
        // Fill first row
        for (int j = 1; j < n; j++) {
            dp[0][j] = (grid[0][j] == 0) ? dp[0][j - 1] : 0;
        }
        // Fill the rest
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = (grid[i][j] == 1) ? 0 : dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[m - 1][n - 1];
    }

    // ── APPROACH 3: Optimal — DP with 1D Array ───────────────────────
    // Time : O(m*n)  |  Space: O(n)
    // TRICK: Rolling array — dp[j] represents current row; updated in-place.
    public int uniquePathsWithObstacles(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        if (grid[0][0] == 1 || grid[m - 1][n - 1] == 1) return 0;

        int[] dp = new int[n];
        dp[0] = 1; // Start cell

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    dp[j] = 0;           // Obstacle: zero paths
                } else if (j > 0) {
                    dp[j] += dp[j - 1]; // Add paths from the left
                }
            }
        }
        return dp[n - 1];
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P63UniquePathsII sol = new P63UniquePathsII();
        System.out.println(sol.uniquePathsWithObstacles(
                new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}})); // 2
        System.out.println(sol.uniquePathsWithObstacles(
                new int[][]{{0, 1}, {0, 0}}));              // 1
    }
}
