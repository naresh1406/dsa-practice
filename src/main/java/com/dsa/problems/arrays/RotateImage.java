package com.dsa.problems.arrays;

/**
 * ============================================================
 *  LC #48 — Rotate Image                            [MEDIUM]
 * ============================================================
 * Rotate an n×n matrix 90° clockwise in-place.
 *
 * Example:
 *  [[1,2,3],[4,5,6],[7,8,9]] → [[7,4,1],[8,5,2],[9,6,3]]
 * ============================================================
 */
public class RotateImage {

    // ── Approach 1: Brute Force — Extra matrix ───────────────────────
    // result[j][n-1-i] = matrix[i][j]
    // Time: O(n²)  |  Space: O(n²)
    public void rotateBrute(int[][] matrix) {
        int n = matrix.length;
        int[][] temp = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                temp[j][n - 1 - i] = matrix[i][j];
        for (int i = 0; i < n; i++) System.arraycopy(temp[i], 0, matrix[i], 0, n);
    }

    // ── Approach 2: Optimal — Transpose + Reverse each row ───────────
    // 1. Transpose: matrix[i][j] ↔ matrix[j][i]
    // 2. Reverse each row
    // Time: O(n²)  |  Space: O(1)
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        // Step 1: Transpose
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++) {
                int tmp = matrix[i][j]; matrix[i][j] = matrix[j][i]; matrix[j][i] = tmp;
            }
        // Step 2: Reverse each row
        for (int[] row : matrix) {
            int l = 0, r = n - 1;
            while (l < r) { int tmp = row[l]; row[l++] = row[r]; row[r--] = tmp; }
        }
    }
}
