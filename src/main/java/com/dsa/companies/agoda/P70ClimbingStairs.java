package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #70 — Climbing Stairs                                [EASY]
 * ============================================================
 * You are climbing a staircase. It takes n steps to reach the top.
 * Each time you can climb 1 or 2 steps. In how many distinct ways
 * can you climb to the top?
 *
 * Example:
 *  Input : n=3
 *  Output: 3  (1+1+1, 1+2, 2+1)
 *
 * Constraints:
 *  1 <= n <= 45
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: dp[n] = dp[n-1] + dp[n-2]  (Fibonacci!).
 * To reach step n, you either came from n-1 (one step) or n-2 (two steps).
 *
 * TRICK: No need for an array — only the last two values matter.
 * Reduce space from O(n) to O(1) using two variables.
 *
 * FURTHER TRICK: Matrix exponentiation or Fibonacci formula gives O(log n).
 * For n <= 45, O(n) is perfectly fine.
 * ============================================================
 */
public class P70ClimbingStairs {

    // ── APPROACH 1: Recursion (Exponential — NOT recommended) ────────
    // Time : O(2^n)  |  Space: O(n) call stack
    public int climbStairsRecursive(int n) {
        if (n <= 2) return n;
        return climbStairsRecursive(n - 1) + climbStairsRecursive(n - 2);
    }

    // ── APPROACH 2: Memoization (Top-Down DP) ────────────────────────
    // Time : O(n)  |  Space: O(n)
    public int climbStairsMemo(int n) {
        int[] memo = new int[n + 1];
        return helper(n, memo);
    }

    private int helper(int n, int[] memo) {
        if (n <= 2) return n;
        if (memo[n] != 0) return memo[n];
        memo[n] = helper(n - 1, memo) + helper(n - 2, memo);
        return memo[n];
    }

    // ── APPROACH 3: Bottom-Up DP ──────────────────────────────────────
    // Time : O(n)  |  Space: O(n)
    public int climbStairsDP(int n) {
        if (n <= 2) return n;
        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    // ── APPROACH 4: Optimal — Two Variables (O(1) Space) ─────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: Only keep prev2 (dp[i-2]) and prev1 (dp[i-1]).
    public int climbStairs(int n) {
        if (n <= 2) return n;
        int prev2 = 1, prev1 = 2;
        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    // ── APPROACH 5: Matrix Exponentiation ─────────────────────────────
    // Time : O(log n)  |  Space: O(1)
    // [F(n+1)]   [1 1]^n   [1]
    // [F(n)  ] = [1 0]   * [0]
    public int climbStairsMatrix(int n) {
        int[][] matrix = {{1, 1}, {1, 0}};
        int[][] result = matPow(matrix, n);
        return result[0][0];
    }

    private int[][] matMul(int[][] A, int[][] B) {
        return new int[][]{
            {A[0][0]*B[0][0] + A[0][1]*B[1][0], A[0][0]*B[0][1] + A[0][1]*B[1][1]},
            {A[1][0]*B[0][0] + A[1][1]*B[1][0], A[1][0]*B[0][1] + A[1][1]*B[1][1]}
        };
    }

    private int[][] matPow(int[][] M, int p) {
        if (p == 1) return M;
        if (p % 2 == 0) {
            int[][] half = matPow(M, p / 2);
            return matMul(half, half);
        }
        return matMul(M, matPow(M, p - 1));
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P70ClimbingStairs sol = new P70ClimbingStairs();
        System.out.println(sol.climbStairs(1));  // 1
        System.out.println(sol.climbStairs(2));  // 2
        System.out.println(sol.climbStairs(3));  // 3
        System.out.println(sol.climbStairs(5));  // 8
        System.out.println(sol.climbStairs(10)); // 89
    }
}
