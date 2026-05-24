package com.dsa.problems.arrays;

import java.util.HashSet;

/**
 * ============================================================
 *  LC #73 — Set Matrix Zeroes                       [MEDIUM]
 * ============================================================
 * If an element is 0, set its entire row and column to 0 in-place.
 *
 * Example: [[1,1,1],[1,0,1],[1,1,1]] → [[1,0,1],[0,0,0],[1,0,1]]
 * ============================================================
 */
public class SetMatrixZeroes {

    // ── Approach 1: Brute Force — Mark with sentinel ─────────────────
    // For each zero, mark all non-zero row/col cells with a sentinel, then zero them.
    // Doesn't work reliably — skip to approach 2.

    // ── Approach 2: Better — Extra sets ──────────────────────────────
    // Record which rows and columns have a zero.
    // Time: O(m*n)  |  Space: O(m+n)
    public void setZeroesBetter(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        HashSet<Integer> rows = new HashSet<>(), cols = new HashSet<>();
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                if (matrix[i][j] == 0) { rows.add(i); cols.add(j); }
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                if (rows.contains(i) || cols.contains(j)) matrix[i][j] = 0;
    }

    // ── Approach 3: Optimal — Use first row/col as markers ───────────
    // Encode row/col info inside the matrix itself.
    // Time: O(m*n)  |  Space: O(1)
    public void setZeroes(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        boolean firstRowZero = false, firstColZero = false;

        // Check if first row/col already has a zero
        for (int j = 0; j < n; j++) if (matrix[0][j] == 0) firstRowZero = true;
        for (int i = 0; i < m; i++) if (matrix[i][0] == 0) firstColZero = true;

        // Use first row/col as markers for the rest of the matrix
        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++)
                if (matrix[i][j] == 0) { matrix[i][0] = 0; matrix[0][j] = 0; }

        // Zero out cells based on markers
        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++)
                if (matrix[i][0] == 0 || matrix[0][j] == 0) matrix[i][j] = 0;

        if (firstRowZero) for (int j = 0; j < n; j++) matrix[0][j] = 0;
        if (firstColZero) for (int i = 0; i < m; i++) matrix[i][0] = 0;
    }
}
