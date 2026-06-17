package com.dsa.companies.binance;

import java.util.LinkedList;
import java.util.Queue;

/**
 * ============================================================
 *  LC #200 — Number of Islands                            [MEDIUM]
 * ============================================================
 * Given an m x n 2D binary grid which represents a map of '1's (land)
 * and '0's (water), return the number of islands. An island is
 * surrounded by water and is formed by connecting adjacent lands
 * horizontally or vertically.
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
 *  grid[i][j] is '0' or '1'
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: This is connected-component counting on an implicit
 * grid graph (4-directional adjacency). Every time we find an
 * unvisited land cell, it is the seed of a brand new island — flood
 * fill (DFS/BFS) from it to mark every cell that belongs to the same
 * island, then move on. The number of times we trigger a fresh flood
 * fill IS the answer.
 *
 * Three equivalent mental models for "connectivity":
 *  1. DFS flood fill   — recursive, marks reachable land as visited.
 *  2. BFS flood fill   — same idea, iterative with a queue (avoids
 *                          recursion-depth limits on huge grids).
 *  3. Union-Find        — instead of *traversing* the component, we
 *                          *merge* every land cell with its land
 *                          neighbors; islands = number of distinct
 *                          roots among land cells. Useful when edges
 *                          arrive incrementally (e.g., land is added
 *                          over time) rather than all at once.
 *
 * FOLLOW-UP: "What if the grid is too large to fit in memory?"
 * If the grid is backed by disk/stream and only a window of rows fits
 * in RAM at once, we can't do a global flood fill. Trick: process the
 * grid in horizontal STRIPES that do fit in memory.
 *   - Flood-fill / union each stripe independently → every stripe
 *     produces a set of local islands, each with a label.
 *   - The only state we need to carry to the NEXT stripe is the
 *     LABELS ON THE STRIPE'S BOTTOM BOUNDARY ROW (not the whole
 *     stripe) — because that's the only row through which the next
 *     stripe could connect back to this one.
 *   - When the next stripe is processed, if its TOP row touches land
 *     directly below a labeled boundary cell from the previous
 *     stripe, union the new stripe's local label with the old
 *     boundary label in a small "global" Union-Find that only ever
 *     holds boundary-row labels — this stays tiny no matter how big
 *     the grid is.
 *   - Final island count = number of distinct roots across ALL
 *     stripe-local labels after resolving them through the global
 *     Union-Find. This generalizes directly to a real disk/stream
 *     grid: each stripe is one disk read, and the cross-stripe state
 *     is O(width) instead of O(width * height).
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
        grid[r][c] = '0'; // sink it so we never revisit
        dfsSink(grid, r + 1, c);
        dfsSink(grid, r - 1, c);
        dfsSink(grid, r, c + 1);
        dfsSink(grid, r, c - 1);
    }

    // ── APPROACH 2: BFS Flood Fill ────────────────────────────────────
    // Time : O(rows*cols)  |  Space: O(min(rows,cols)) queue, no recursion
    // TRICK: Same flood fill, but iterative — safe for grids large enough
    // that DFS recursion would blow the call stack.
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
    // TRICK: Union every land cell with its right and down neighbor (only
    // 2 directions needed since we sweep left-to-right, top-to-bottom —
    // up/left unions already happened from the neighbor's perspective).
    // Islands = number of distinct roots among land cells.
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

        java.util.Set<Integer> roots = new java.util.HashSet<>();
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

    // ── FOLLOW-UP: Grid too large to fit in memory — stripe streaming ──
    // Time : O(rows*cols) total (same work, just bounded extra memory)
    // Space: O(cols * stripeHeight) per stripe + O(cols) for boundary state
    // TRICK: Process the grid in horizontal stripes of `stripeHeight` rows.
    // Each stripe gets its OWN local Union-Find (cheap, fits in memory).
    // We only carry forward the LABELS on a stripe's last row into the
    // next stripe via a tiny "global" Union-Find keyed by stripe-local
    // roots — that map stays O(cols) no matter how tall the grid is.
    public int numIslandsStriped(char[][] grid, int stripeHeight) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length;

        // globalLabel[r][c] is a label unique across the whole grid for
        // land cells; cells in the same island end up with the same
        // root once we resolve through globalUF.
        int[][] globalLabel = new int[rows][cols];
        UnionFind globalUF = new UnionFind(rows * cols);
        int[] prevStripeBottomLabel = new int[cols]; // label of bottom row of previous stripe (-1 = no land)
        java.util.Arrays.fill(prevStripeBottomLabel, -1);

        for (int stripeStart = 0; stripeStart < rows; stripeStart += stripeHeight) {
            int stripeEnd = Math.min(stripeStart + stripeHeight, rows); // exclusive

            // 1) Flood/union *within* this stripe only (simulates loading
            //    just this stripe into memory).
            for (int r = stripeStart; r < stripeEnd; r++) {
                for (int c = 0; c < cols; c++) {
                    if (grid[r][c] != '1') continue;
                    int id = r * cols + c;
                    if (r + 1 < stripeEnd && grid[r + 1][c] == '1') globalUF.union(id, (r + 1) * cols + c);
                    if (c + 1 < cols && grid[r][c + 1] == '1') globalUF.union(id, r * cols + (c + 1));
                    globalLabel[r][c] = id;
                }
            }

            // 2) Stitch this stripe's TOP row to the previous stripe's
            //    BOTTOM row boundary labels — the only cross-stripe link.
            if (stripeStart > 0) {
                for (int c = 0; c < cols; c++) {
                    if (grid[stripeStart][c] == '1' && grid[stripeStart - 1][c] == '1') {
                        globalUF.union(stripeStart * cols + c, prevStripeBottomLabel[c]);
                    }
                }
            }

            // 3) Remember this stripe's bottom row labels for the next stripe.
            int bottomRow = stripeEnd - 1;
            for (int c = 0; c < cols; c++) {
                prevStripeBottomLabel[c] = grid[bottomRow][c] == '1' ? bottomRow * cols + c : -1;
            }
        }

        java.util.Set<Integer> roots = new java.util.HashSet<>();
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (grid[r][c] == '1') roots.add(globalUF.find(r * cols + c));
        return roots.size();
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
        System.out.println(sol.numIslandsBFS(deepCopy(g1)));         // 3
        System.out.println(sol.numIslandsUnionFind(deepCopy(g1)));   // 3
        System.out.println(sol.numIslandsStriped(deepCopy(g1), 2));  // 3 (stripes of height 2)
        System.out.println(sol.numIslandsStriped(deepCopy(g1), 1));  // 3 (stripes of height 1 — worst case)

        char[][] g2 = {
            {'1','1','1'},
            {'0','1','0'},
            {'1','0','1'}
        };
        System.out.println(sol.numIslandsBFS(deepCopy(g2)));         // 3
        System.out.println(sol.numIslandsStriped(deepCopy(g2), 2));  // 3
    }

    private static char[][] deepCopy(char[][] grid) {
        char[][] copy = new char[grid.length][];
        for (int i = 0; i < grid.length; i++) copy[i] = grid[i].clone();
        return copy;
    }
}
