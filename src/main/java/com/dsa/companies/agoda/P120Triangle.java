package com.dsa.companies.agoda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * ============================================================
 *  LC #120 — Triangle                                     [MEDIUM]
 * ============================================================
 * Given a triangle array, return the minimum path sum from top to bottom.
 * At each step you may move to an adjacent number of the row below
 * (indices i or i+1 from current index i).
 *
 * Example:
 *  Input : [[2],[3,4],[6,5,7],[4,1,8,3]]
 *  Output: 11  (2 → 3 → 5 → 1)
 *
 * FOLLOW-UP: Use only O(n) extra space.
 *
 * Constraints:
 *  1 <= triangle.length <= 200
 *  triangle[i].length == i+1
 *  -10^4 <= triangle[i][j] <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: DP bottom-up from last row to top.
 *  dp[j] = min path from (row, j) to bottom.
 *  For each row r from bottom-1 to 0:
 *    dp[j] = triangle[r][j] + min(dp[j], dp[j+1])
 *
 * TRICK: Start with last row as base. Process bottom-up, reusing
 * the same array. This gives O(n) space for an O(n²) solution.
 *
 * TRICK 2: Can modify triangle in-place (space O(1) extra).
 * ============================================================
 */
public class P120Triangle {

    // ── APPROACH 1: Recursion + Memoization (Top-Down) ───────────────
    // Time : O(n²)  |  Space: O(n²)
    public int minimumTotalMemo(List<List<Integer>> triangle) {
        int n = triangle.size();
        Integer[][] memo = new Integer[n][n];
        return dfs(triangle, 0, 0, memo);
    }

    private int dfs(List<List<Integer>> tri, int row, int col, Integer[][] memo) {
        if (row == tri.size()) return 0;
        if (memo[row][col] != null) return memo[row][col];
        int down = dfs(tri, row + 1, col, memo);
        int downRight = dfs(tri, row + 1, col + 1, memo);
        memo[row][col] = tri.get(row).get(col) + Math.min(down, downRight);
        return memo[row][col];
    }

    // ── APPROACH 2: Bottom-Up DP with 2D array ────────────────────────
    // Time : O(n²)  |  Space: O(n²)
    public int minimumTotal2D(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[][] dp = new int[n][n];
        // Initialize last row
        for (int j = 0; j < n; j++) dp[n-1][j] = triangle.get(n-1).get(j);
        // Fill bottom-up
        for (int i = n - 2; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                dp[i][j] = triangle.get(i).get(j) + Math.min(dp[i+1][j], dp[i+1][j+1]);
            }
        }
        return dp[0][0];
    }

    // ── APPROACH 3: Optimal — Bottom-Up with 1D Array ─────────────────
    // Time : O(n²)  |  Space: O(n)
    // TRICK: Use a 1D dp array initialized with last row values.
    //        Process each row upward, updating in-place.
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n];
        // Copy last row
        for (int j = 0; j < n; j++) dp[j] = triangle.get(n-1).get(j);

        // Process rows from second-to-last upward
        for (int i = n - 2; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                dp[j] = triangle.get(i).get(j) + Math.min(dp[j], dp[j+1]);
            }
        }
        return dp[0];
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P120Triangle sol = new P120Triangle();

        List<List<Integer>> triangle1 = new ArrayList<>();
        triangle1.add(Arrays.asList(2));
        triangle1.add(Arrays.asList(3, 4));
        triangle1.add(Arrays.asList(6, 5, 7));
        triangle1.add(Arrays.asList(4, 1, 8, 3));
        System.out.println(sol.minimumTotal(triangle1)); // 11

        List<List<Integer>> triangle2 = new ArrayList<>();
        triangle2.add(Arrays.asList(-10));
        System.out.println(sol.minimumTotal(triangle2)); // -10
    }
}
