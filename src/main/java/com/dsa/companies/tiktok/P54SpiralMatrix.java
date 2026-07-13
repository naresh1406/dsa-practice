package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #54 — Spiral Matrix                                 [MEDIUM]
 * ============================================================
 * Given an m x n matrix, return all elements of the matrix in spiral
 * order (clockwise, starting from the top-left corner).
 *
 * Example:
 *  Input : matrix = [[1,2,3],
 *                     [4,5,6],
 *                     [7,8,9]]
 *  Output: [1,2,3,6,9,8,7,4,5]
 *
 * Constraints:
 *  1 <= m, n <= 10, -100 <= matrix[i][j] <= 100
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: A spiral traversal is really just "walk right across
 * the top row, down the right column, left across the bottom row, up
 * the left column, then shrink the frame and repeat." Instead of
 * simulating direction changes with an explicit visited[][] grid, we
 * can track four boundary pointers — top, bottom, left, right — that
 * exactly represent the still-unvisited rectangular region. After
 * fully traversing one edge of the rectangle, we shrink the boundary
 * on that side (e.g. after walking the top row, top++). This directly
 * encodes "what's left to visit" with O(1) extra space, no visited
 * array needed.
 *
 * WHY BOUNDS CHECKS BETWEEN SIDES MATTER: once the shrinking region
 * degenerates to a single row or single column, walking all four
 * sides unconditionally would revisit cells (e.g. walking "down the
 * right column" then "left across the bottom row" when top == bottom
 * would re-emit the same row backwards). So before the bottom-row and
 * left-column passes, we re-check that top <= bottom and left <= right
 * still hold — this is what keeps the boundary approach correct on
 * non-square / degenerate remainders.
 * ============================================================
 */
public class P54SpiralMatrix {

    // ── APPROACH 1: Simulate with Direction Vector + Visited Grid ──────
    // Time : O(rows*cols)  |  Space: O(rows*cols) for the visited matrix
    // Walk in the current direction until the next cell is out of
    // bounds or already visited, then turn clockwise (right->down->
    // left->up->right...).
    public List<Integer> spiralOrderBruteForce(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix.length == 0 || matrix[0].length == 0) return result;

        int rows = matrix.length, cols = matrix[0].length;
        boolean[][] visited = new boolean[rows][cols];
        // Direction order: right, down, left, up.
        int[] dRow = {0, 1, 0, -1};
        int[] dCol = {1, 0, -1, 0};

        int row = 0, col = 0, dir = 0;
        for (int i = 0; i < rows * cols; i++) {
            result.add(matrix[row][col]);
            visited[row][col] = true;

            int nextRow = row + dRow[dir];
            int nextCol = col + dCol[dir];
            if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols
                    || visited[nextRow][nextCol]) {
                dir = (dir + 1) % 4; // turn clockwise
                nextRow = row + dRow[dir];
                nextCol = col + dCol[dir];
            }
            row = nextRow;
            col = nextCol;
        }
        return result;
    }

    // ── APPROACH 2: Boundary Shrinking — optimal ────────────────────────
    // Time : O(rows*cols)  |  Space: O(1) extra (excluding output list)
    // TRICK: four shrinking boundary pointers exactly encode the
    // unvisited rectangle, replacing the need for a visited array.
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix.length == 0 || matrix[0].length == 0) return result;

        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            // Walk right across the top row.
            for (int col = left; col <= right; col++) {
                result.add(matrix[top][col]);
            }
            top++;

            // Walk down the right column.
            for (int row = top; row <= bottom; row++) {
                result.add(matrix[row][right]);
            }
            right--;

            // Walk left across the bottom row — only if a bottom row remains.
            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    result.add(matrix[bottom][col]);
                }
                bottom--;
            }

            // Walk up the left column — only if a left column remains.
            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    result.add(matrix[row][left]);
                }
                left++;
            }
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P54SpiralMatrix sol = new P54SpiralMatrix();

        int[][] m1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println(sol.spiralOrderBruteForce(m1)); // [1,2,3,6,9,8,7,4,5]
        System.out.println(sol.spiralOrder(m1));            // [1,2,3,6,9,8,7,4,5]

        int[][] m2 = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        System.out.println(sol.spiralOrder(m2)); // [1,2,3,4,8,12,11,10,9,5,6,7]

        int[][] m3 = {{1}, {2}, {3}};
        System.out.println(sol.spiralOrder(m3)); // [1,2,3]

        int[][] m4 = {{1, 2, 3}};
        System.out.println(sol.spiralOrder(m4)); // [1,2,3]

        int[][] m5 = {{7}};
        System.out.println(sol.spiralOrder(m5)); // [7]
    }
}
