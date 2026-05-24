package com.dsa.problems.arrays;

import java.util.*;

/**
 * ============================================================
 *  LC #54 — Spiral Matrix                           [MEDIUM]
 * ============================================================
 * Return all elements of an m×n matrix in spiral order.
 *
 * Example: [[1,2,3],[4,5,6],[7,8,9]] → [1,2,3,6,9,8,7,4,5]
 * ============================================================
 */
public class SpiralMatrix {

    // ── Approach 1: Simulation with visited array ─────────────────────
    // Track visited cells and change direction when hitting a wall.
    // Time: O(m*n)  |  Space: O(m*n)
    public List<Integer> spiralOrderVisited(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        boolean[][] seen = new boolean[m][n];
        int[] dr = {0, 1, 0, -1}, dc = {1, 0, -1, 0}; // R,D,L,U
        int r = 0, c = 0, dir = 0;
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < m * n; i++) {
            res.add(matrix[r][c]);
            seen[r][c] = true;
            int nr = r + dr[dir], nc = c + dc[dir];
            if (nr < 0 || nr >= m || nc < 0 || nc >= n || seen[nr][nc]) {
                dir = (dir + 1) % 4; nr = r + dr[dir]; nc = c + dc[dir];
            }
            r = nr; c = nc;
        }
        return res;
    }

    // ── Approach 2: Optimal — Layer-by-layer (shrinking boundaries) ───
    // Use top/bottom/left/right boundaries, peel one layer at a time.
    // Time: O(m*n)  |  Space: O(1) extra
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int c = left;  c <= right;  c++) res.add(matrix[top][c]);   top++;
            for (int r = top;   r <= bottom; r++) res.add(matrix[r][right]); right--;
            if (top <= bottom)
                for (int c = right; c >= left;  c--) res.add(matrix[bottom][c]); bottom--;
            if (left <= right)
                for (int r = bottom; r >= top;  r--) res.add(matrix[r][left]); left++;
        }
        return res;
    }
}
