package com.dsa.problems.graphs;

/**
 * ============================================================
 *  LC #200 — Number of Islands                      [MEDIUM]
 * ============================================================
 * Given a 2D grid of '1' (land) and '0' (water),
 * count the number of islands.
 * An island is surrounded by water and is formed by connecting
 * adjacent lands horizontally or vertically.
 *
 * Example:
 *  11110
 *  11010   → 1 island
 *  11000
 *  00000
 *
 *  11000
 *  11000   → 3 islands
 *  00100
 *  00011
 *
 * Approach: DFS flood-fill  →  O(m×n) time | O(m×n) space
 *  For each unvisited '1', do DFS to mark the entire island as visited.
 *  Count how many DFS calls we make = number of islands.
 * ============================================================
 */
public class NumberOfIslands {

    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;

        int count = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == '1') {
                    dfs(grid, r, c);  // sink the whole island
                    count++;
                }
            }
        }
        return count;
    }

    // DFS: mark all connected land cells as visited ('0')
    private void dfs(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length
                || grid[r][c] != '1') return;

        grid[r][c] = '0';  // mark visited by sinking the land

        dfs(grid, r + 1, c);  // down
        dfs(grid, r - 1, c);  // up
        dfs(grid, r, c + 1);  // right
        dfs(grid, r, c - 1);  // left
    }
}
