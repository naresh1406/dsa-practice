package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #694 — Number of Distinct Islands                   [MEDIUM]
 * ============================================================
 * Given a 2D binary grid, an island is a group of '1's (land)
 * connected 4-directionally. Two islands are considered the SAME if
 * one can be translated (shifted, not rotated/reflected) to exactly
 * match the other. Return the number of DISTINCT islands by shape.
 *
 * Example:
 *  Input : grid = [
 *    [1,1,0,0,0],
 *    [1,1,0,0,0],
 *    [0,0,0,1,1],
 *    [0,0,0,1,1]]
 *  Output: 1   (both islands are 2x2 squares -> same shape)
 *
 * Constraints:
 *  1 <= rows, cols <= 50, grid[i][j] is 0 or 1
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: "Same shape up to translation" means we need a
 * TRANSLATION-INVARIANT fingerprint for each island — something that
 * looks identical no matter where the island sits in the grid.
 *
 * APPROACH 1 (brute force, normalize absolute coordinates): DFS/BFS
 * each island collecting the ABSOLUTE (r, c) of every cell, remember
 * the island's starting cell (r0, c0), then subtract (r0, c0) from
 * every collected coordinate. Two islands with the same shape produce
 * the exact same set of normalized (dr, dc) offsets regardless of
 * where they started. Store each normalized shape (as a sorted list
 * or canonical string) in a Set and the answer is the set's size.
 * This works but needs an extra full pass to normalize after collecting.
 *
 * APPROACH 2 (optimal, path signature / move sequence): instead of
 * recording WHERE we went, record the SEQUENCE OF MOVES we took
 * during DFS — 'U', 'D', 'L', 'R' for each direction stepped into,
 * plus a 'B' (backtrack) marker emitted when a recursive call
 * returns, to disambiguate branching shapes (e.g. an L-shape vs a
 * T-shape which could otherwise produce the same move multiset
 * without backtrack markers). This signature is AUTOMATICALLY
 * translation-invariant — it never mentions absolute coordinates at
 * all, only relative steps — so no separate normalization pass is
 * needed and we can build the canonical string directly during the
 * single DFS traversal.
 * ============================================================
 */
public class P694NumberOfDistinctIslands {

    // ── APPROACH 1: Brute force — collect + normalize absolute coords ──
    // Time : O(rows*cols)  |  Space: O(rows*cols)
    // TRICK: subtract the island's starting cell from every visited cell
    // so the resulting shape is anchored at (0,0) regardless of where in
    // the grid the island actually sits.
    public int numDistinctIslandsBruteForce(int[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        Set<String> shapes = new HashSet<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1 && !visited[r][c]) {
                    List<int[]> cells = new ArrayList<>();
                    collectCells(grid, visited, r, c, cells);
                    shapes.add(normalize(cells));
                }
            }
        }
        return shapes.size();
    }

    private void collectCells(int[][] grid, boolean[][] visited, int r, int c, List<int[]> cells) {
        int rows = grid.length, cols = grid[0].length;
        if (r < 0 || r >= rows || c < 0 || c >= cols || visited[r][c] || grid[r][c] != 1) return;
        visited[r][c] = true;
        cells.add(new int[]{r, c});
        collectCells(grid, visited, r + 1, c, cells);
        collectCells(grid, visited, r - 1, c, cells);
        collectCells(grid, visited, r, c + 1, cells);
        collectCells(grid, visited, r, c - 1, cells);
    }

    private String normalize(List<int[]> cells) {
        int r0 = cells.get(0)[0], c0 = cells.get(0)[1];
        // anchor is the FIRST cell visited (the DFS start), not min(r),min(c) —
        // still translation-invariant since every cell shifts by the same amount.
        List<String> offsets = new ArrayList<>();
        for (int[] cell : cells) {
            offsets.add((cell[0] - r0) + "," + (cell[1] - c0));
        }
        Collections.sort(offsets); // order-independent canonical form
        return String.join(";", offsets);
    }

    // ── APPROACH 2: Optimal — DFS path/move signature ───────────────────
    // Time : O(rows*cols)  |  Space: O(rows*cols)
    // TRICK: the move sequence (with backtrack markers) IS the shape,
    // expressed relative to the start — translation invariance is free,
    // and there's no separate normalization pass required.
    public int numDistinctIslandsPathSignature(int[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        Set<String> shapes = new HashSet<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1 && !visited[r][c]) {
                    StringBuilder path = new StringBuilder();
                    dfsSignature(grid, visited, r, c, 'S', path); // 'S' = start marker
                    shapes.add(path.toString());
                }
            }
        }
        return shapes.size();
    }

    private void dfsSignature(int[][] grid, boolean[][] visited, int r, int c, char moveTaken, StringBuilder path) {
        int rows = grid.length, cols = grid[0].length;
        if (r < 0 || r >= rows || c < 0 || c >= cols || visited[r][c] || grid[r][c] != 1) return;
        visited[r][c] = true;
        path.append(moveTaken);
        dfsSignature(grid, visited, r + 1, c, 'D', path);
        dfsSignature(grid, visited, r - 1, c, 'U', path);
        dfsSignature(grid, visited, r, c + 1, 'R', path);
        dfsSignature(grid, visited, r, c - 1, 'L', path);
        path.append('B'); // backtracking out of this cell — disambiguates branch shape
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P694NumberOfDistinctIslands sol = new P694NumberOfDistinctIslands();

        int[][] grid1 = {
            {1, 1, 0, 0, 0},
            {1, 1, 0, 0, 0},
            {0, 0, 0, 1, 1},
            {0, 0, 0, 1, 1}
        };
        System.out.println(sol.numDistinctIslandsBruteForce(grid1));     // 1
        System.out.println(sol.numDistinctIslandsPathSignature(grid1));  // 1

        int[][] grid2 = {
            {1, 1, 0, 1, 1},
            {1, 0, 0, 0, 1},
            {0, 0, 0, 0, 0},
            {1, 1, 0, 1, 1},
            {1, 0, 0, 0, 1}
        };
        // top-left & bottom-left corners share one shape; top-right & bottom-right
        // share a MIRRORED corner shape (bend on the opposite end) — mirroring is
        // NOT translation, so these count as 2 distinct shapes, not 1.
        System.out.println(sol.numDistinctIslandsBruteForce(grid2));     // 2
        System.out.println(sol.numDistinctIslandsPathSignature(grid2));  // 2

        int[][] grid3 = {
            {1, 1, 0},
            {0, 1, 1},
            {0, 0, 0}
        };
        int[][] grid4 = {
            {0, 0, 1},
            {1, 1, 1},
            {0, 0, 0}
        };
        // grid3's island is an S/Z-tetromino-like shape; grid4 is an L/T shape at a
        // different position — different shapes -> should NOT collapse to the same signature
        System.out.println(sol.numDistinctIslandsPathSignature(grid3)); // 1 (single island)
        System.out.println(sol.numDistinctIslandsPathSignature(grid4)); // 1 (single island)

        int[][] grid5 = {
            {1, 0, 1},
            {0, 0, 0},
            {1, 0, 1}
        };
        // 4 separate single-cell islands, all shape "S" -> 1 distinct shape
        System.out.println(sol.numDistinctIslandsBruteForce(grid5));    // 1
        System.out.println(sol.numDistinctIslandsPathSignature(grid5)); // 1
    }
}
