package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #200 — Number of Islands                            [MEDIUM]
 * ============================================================
 * Given an m x n 2D binary grid `grid` which represents a map of
 * '1' (land) and '0' (water), return the number of islands. An
 * island is surrounded by water and formed by connecting adjacent
 * lands horizontally or vertically (4-directional).
 *
 * Example:
 *  Input : grid = [
 *    ["1","1","0","0","0"],
 *    ["1","1","0","0","0"],
 *    ["0","0","1","0","0"],
 *    ["0","0","0","1","1"]]
 *  Output: 3
 *
 * Constraints:
 *  1 <= m, n <= 300, grid[i][j] is '0' or '1'
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: An island is a CONNECTED COMPONENT of '1' cells under
 * 4-directional adjacency. Counting islands is exactly counting
 * connected components in an implicit grid graph. Any traversal that
 * visits every cell of a component in one "flood fill" and marks it
 * so it's never counted again works — the only real design choice is
 * HOW we flood-fill (recursive DFS, explicit-stack DFS, BFS) and
 * whether we mutate the grid in place or track a separate `visited`
 * array, plus a completely different lens: Union-Find, which unions
 * adjacent land cells and counts distinct roots instead of doing a
 * full traversal per island.
 *
 * WHY RECURSIVE DFS CAN BE RISKY: on a grid up to 300x300 = 90,000
 * cells, a single island snaking through the whole grid can recurse
 * 90,000 levels deep, risking a StackOverflowError on some JVM stack
 * sizes. Iterative DFS (explicit stack) or BFS (queue) avoid this by
 * moving the "call stack" onto the heap.
 *
 * UNION-FIND'S REAL VALUE: for a single static query it's overkill
 * compared to DFS/BFS, but it shines on FOLLOW-UPS where land is
 * added incrementally over time (LC 305 Number of Islands II) —
 * Union-Find supports online "add land + union with neighbors, then
 * report current island count" in near O(1) amortized per operation,
 * something a fresh DFS/BFS per query cannot do efficiently.
 * ============================================================
 */
public class P200NumberOfIslands {

    // ── APPROACH 1: Recursive DFS flood-fill (mutates grid) ───────────
    // Time : O(rows*cols)  |  Space: O(rows*cols) worst-case recursion depth
    // TRICK: mark visited land as '0' in place so we never revisit it and
    // never need a separate visited[][]. Each unvisited '1' we encounter
    // triggers exactly one flood-fill and counts as exactly one island.
    // RISK: worst-case recursion depth = number of land cells -> can
    // StackOverflow on very large, snake-shaped islands.
    public int numIslandsRecursiveDFS(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length;
        int islands = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    islands++;
                    floodFillRecursive(grid, r, c);
                }
            }
        }
        return islands;
    }

    private void floodFillRecursive(char[][] grid, int r, int c) {
        int rows = grid.length, cols = grid[0].length;
        if (r < 0 || r >= rows || c < 0 || c >= cols || grid[r][c] != '1') return;
        grid[r][c] = '0'; // sink this cell so it's never revisited
        floodFillRecursive(grid, r + 1, c);
        floodFillRecursive(grid, r - 1, c);
        floodFillRecursive(grid, r, c + 1);
        floodFillRecursive(grid, r, c - 1);
    }

    // ── APPROACH 2: Iterative DFS with an explicit stack ───────────────
    // Time : O(rows*cols)  |  Space: O(rows*cols) worst-case stack size
    // TRICK: same flood-fill logic as Approach 1, but the traversal
    // stack lives on the HEAP (an ArrayDeque) instead of the JVM call
    // stack, eliminating the StackOverflow risk on huge/snaking islands.
    public int numIslandsIterativeDFS(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length;
        int islands = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != '1') continue;
                islands++;
                Deque<int[]> stack = new ArrayDeque<>();
                stack.push(new int[]{r, c});
                grid[r][c] = '0'; // mark on push to avoid duplicate pushes
                while (!stack.isEmpty()) {
                    int[] cell = stack.pop();
                    for (int[] d : dirs) {
                        int nr = cell[0] + d[0], nc = cell[1] + d[1];
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
                            grid[nr][nc] = '0';
                            stack.push(new int[]{nr, nc});
                        }
                    }
                }
            }
        }
        return islands;
    }

    // ── APPROACH 3: BFS with a queue ────────────────────────────────────
    // Time : O(rows*cols)  |  Space: O(min(rows,cols)) typical queue size
    // TRICK: identical flood-fill idea, but explores level-by-level via a
    // FIFO queue instead of LIFO stack/recursion — no depth-related risk
    // at all, and often has a smaller peak frontier than DFS on wide grids.
    public int numIslandsBFS(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length;
        int islands = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != '1') continue;
                islands++;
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
        return islands;
    }

    // ── APPROACH 4: Union-Find (Disjoint Set Union) ─────────────────────
    // Time : O(rows*cols*alpha(rows*cols)) ~ O(rows*cols)  |  Space: O(rows*cols)
    // TRICK: give every cell a unique id (r*cols+c). Start by counting
    // every '1' cell as its own island, then union each land cell with
    // its land neighbors to the RIGHT and DOWN only (enough to cover all
    // adjacent pairs without double-work). Each successful union merges
    // two components, so decrement the island count. Less efficient than
    // DFS/BFS for one-shot queries, but this structure generalizes
    // directly to online/incremental variants like LC 305.
    public int numIslandsUnionFind(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length;
        UnionFind uf = new UnionFind(rows * cols);
        int islands = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') islands++;
            }
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != '1') continue;
                int id = r * cols + c;
                if (r + 1 < rows && grid[r + 1][c] == '1') {
                    int downId = (r + 1) * cols + c;
                    if (uf.union(id, downId)) islands--;
                }
                if (c + 1 < cols && grid[r][c + 1] == '1') {
                    int rightId = r * cols + (c + 1);
                    if (uf.union(id, rightId)) islands--;
                }
            }
        }
        return islands;
    }

    private static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]); // path compression
            return parent[x];
        }

        // returns true if a merge actually happened (were in different sets)
        boolean union(int a, int b) {
            int ra = find(a), rb = find(b);
            if (ra == rb) return false;
            if (rank[ra] < rank[rb]) { int tmp = ra; ra = rb; rb = tmp; }
            parent[rb] = ra;
            if (rank[ra] == rank[rb]) rank[ra]++;
            return true;
        }
    }

    // ── helper: deep-copy a char[][] grid so each approach gets a fresh one ──
    private static char[][] copyGrid(char[][] grid) {
        char[][] copy = new char[grid.length][];
        for (int i = 0; i < grid.length; i++) copy[i] = grid[i].clone();
        return copy;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P200NumberOfIslands sol = new P200NumberOfIslands();

        char[][] grid1 = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };

        System.out.println(sol.numIslandsRecursiveDFS(copyGrid(grid1))); // 3
        System.out.println(sol.numIslandsIterativeDFS(copyGrid(grid1))); // 3
        System.out.println(sol.numIslandsBFS(copyGrid(grid1)));          // 3
        System.out.println(sol.numIslandsUnionFind(copyGrid(grid1)));    // 3

        char[][] grid2 = {
            {'1', '1', '1'},
            {'0', '1', '0'},
            {'1', '1', '1'}
        };
        System.out.println(sol.numIslandsRecursiveDFS(copyGrid(grid2))); // 1
        System.out.println(sol.numIslandsUnionFind(copyGrid(grid2)));    // 1

        char[][] grid3 = {{'0'}};
        System.out.println(sol.numIslandsBFS(copyGrid(grid3))); // 0

        char[][] grid4 = {{'1'}};
        System.out.println(sol.numIslandsIterativeDFS(copyGrid(grid4))); // 1
    }
}
