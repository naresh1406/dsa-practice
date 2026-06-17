package com.dsa.companies.noon;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.HashSet;

/**
 * ============================================================
 *  LC #200 — Number of Islands                            [MEDIUM]
 * ============================================================
 * Given an m x n 2D binary grid of '1's (land) and '0's (water),
 * return the number of islands — maximal groups of '1's connected
 * 4-directionally (horizontally/vertically).
 *
 * Example:
 *  Input:
 *   11000
 *   11000
 *   00100
 *   00011
 *  Output: 3
 *
 * Constraints:
 *  1 <= m, n <= 300
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: This is connected-component counting on an implicit
 * grid graph. Every time we encounter an UNVISITED land cell, it must
 * be the seed of a brand-new island (if it belonged to an island
 * we'd already explored, it would already be marked visited). Flood
 * fill from that seed to mark the WHOLE island as visited, then keep
 * scanning. The number of times we trigger a fresh flood fill is the
 * answer — there is no meaningfully "slower" brute force here, since
 * you must touch every land cell at least once anyway; the real
 * choice is HOW you flood fill.
 *
 * TRICK 1 (DFS flood fill): Recursively sink every connected land
 * cell to '0' so it's never counted again. Simple to write, but
 * recursion depth can hit O(rows*cols) for one giant snake-shaped
 * island — risking stack overflow on large grids.
 *
 * TRICK 2 (BFS flood fill): Same marking idea, but iterative via a
 * queue — avoids recursion-depth limits entirely; memory cost moves
 * from the call stack to the queue (bounded by the island's frontier
 * width, typically much smaller than its total size).
 *
 * TRICK 3 (Union-Find): Instead of TRAVERSING a component, MERGE
 * every land cell with its right/down land neighbors as you do one
 * left-to-right, top-to-bottom sweep (no need to also check up/left —
 * those unions already happened symmetrically from the neighbor's own
 * sweep). Islands = number of distinct roots among land cells. This
 * is the right tool when edges arrive incrementally (e.g., land is
 * added to the grid over time, and you need running island counts) —
 * DFS/BFS would need a full re-scan after every update, Union-Find
 * just unions the new cell in.
 * ============================================================
 */
public class P200NumberOfIslands {

    // ── APPROACH 1: DFS Flood Fill ────────────────────────────────────
    // Time : O(rows*cols)  |  Space: O(rows*cols) worst-case recursion stack
    // TRICK: Mutate the grid in place ('1' -> '0') to mark visited —
    // avoids a separate visited[][] array.
    public int numIslandsDFS(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int count = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == '1') {
                    count++;
                    dfsSink(grid, r, c);
                }
            }
        }
        return count;
    }

    private void dfsSink(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] != '1') return;
        grid[r][c] = '0';
        dfsSink(grid, r + 1, c);
        dfsSink(grid, r - 1, c);
        dfsSink(grid, r, c + 1);
        dfsSink(grid, r, c - 1);
    }

    // ── APPROACH 2: BFS Flood Fill ─────────────────────────────────────
    // Time : O(rows*cols)  |  Space: O(min(rows,cols)) queue, no recursion
    public int numIslandsBFS(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length, count = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != '1') continue;
                count++;
                Queue<int[]> queue = new LinkedList<>();
                queue.offer(new int[]{r, c});
                grid[r][c] = '0';
                while (!queue.isEmpty()) {
                    int[] cell = queue.poll();
                    for (int[] d : dirs) {
                        int nr = cell[0] + d[0], nc = cell[1] + d[1];
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
                            grid[nr][nc] = '0';
                            queue.offer(new int[]{nr, nc});
                        }
                    }
                }
            }
        }
        return count;
    }

    // ── APPROACH 3: Union-Find (Disjoint Set) ─────────────────────────
    // Time : O(rows*cols)  |  Space: O(rows*cols)
    // TRICK: Union every land cell with its right/down neighbor only —
    // the left-to-right, top-to-bottom sweep guarantees up/left unions
    // already happened from the neighbor's perspective.
    public int numIslandsUnionFind(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length;
        UnionFind uf = new UnionFind(rows * cols);
        int landCount = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != '1') continue;
                landCount++;
                int id = r * cols + c;
                if (r + 1 < rows && grid[r + 1][c] == '1') uf.union(id, (r + 1) * cols + c);
                if (c + 1 < cols && grid[r][c + 1] == '1') uf.union(id, r * cols + (c + 1));
            }
        }

        Set<Integer> roots = new HashSet<>();
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (grid[r][c] == '1') roots.add(uf.find(r * cols + c));

        return landCount == 0 ? 0 : roots.size();
    }

    private static class UnionFind {
        int[] parent;
        UnionFind(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }
        int find(int x) {
            while (parent[x] != x) { parent[x] = parent[parent[x]]; x = parent[x]; }
            return x;
        }
        void union(int a, int b) {
            int ra = find(a), rb = find(b);
            if (ra != rb) parent[ra] = rb;
        }
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P200NumberOfIslands sol = new P200NumberOfIslands();

        char[][] g1 = {
            {'1','1','0','0','0'},
            {'1','1','0','0','0'},
            {'0','0','1','0','0'},
            {'0','0','0','1','1'}
        };
        System.out.println(sol.numIslandsDFS(deepCopy(g1)));        // 3
        System.out.println(sol.numIslandsBFS(deepCopy(g1)));        // 3
        System.out.println(sol.numIslandsUnionFind(deepCopy(g1)));  // 3

        char[][] g2 = {
            {'1','1','1'},
            {'0','1','0'},
            {'1','0','1'}
        };
        System.out.println(sol.numIslandsBFS(deepCopy(g2)));        // 3
    }

    private static char[][] deepCopy(char[][] grid) {
        char[][] copy = new char[grid.length][];
        for (int i = 0; i < grid.length; i++) copy[i] = grid[i].clone();
        return copy;
    }
}
