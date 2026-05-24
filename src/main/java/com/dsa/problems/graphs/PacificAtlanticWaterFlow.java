package com.dsa.problems.graphs;

import java.util.*;

/**
 * ============================================================
 *  LC #417 — Pacific Atlantic Water Flow            [MEDIUM]
 * ============================================================
 * Find cells from which water can flow to BOTH the Pacific
 * (top/left border) and Atlantic (bottom/right border).
 *
 * Example: heights=[[1,2,2,3,5],[3,2,3,4,4],[2,4,5,3,1],
 *                    [6,7,1,4,5],[5,1,1,2,4]]
 *  → [[0,4],[1,3],[1,4],[2,2],[3,0],[3,1],[4,0]]
 * ============================================================
 */
public class PacificAtlanticWaterFlow {

    // ── Approach 1: Brute Force — BFS/DFS from every cell ────────────
    // For each cell, DFS downhill to see if it reaches both oceans.
    // Time: O(m*n*(m+n))  |  Space: O(m*n)
    // (Omitted for brevity — too slow, shown conceptually)

    // ── Approach 2: Optimal — Reverse BFS from ocean borders ─────────
    // Instead of flowing DOWN from each cell, flow UP from ocean borders.
    // Pacific:  start from top row + left col.
    // Atlantic: start from bottom row + right col.
    // A cell is in the answer if reachable from BOTH.
    // Time: O(m*n)  |  Space: O(m*n)
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length, n = heights[0].length;
        boolean[][] pac = new boolean[m][n], atl = new boolean[m][n];
        Queue<int[]> pacQ = new LinkedList<>(), atlQ = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            pacQ.offer(new int[]{i, 0});   pac[i][0]   = true;
            atlQ.offer(new int[]{i, n-1}); atl[i][n-1] = true;
        }
        for (int j = 0; j < n; j++) {
            pacQ.offer(new int[]{0, j});   pac[0][j]   = true;
            atlQ.offer(new int[]{m-1, j}); atl[m-1][j] = true;
        }

        bfs(heights, pacQ, pac);
        bfs(heights, atlQ, atl);

        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                if (pac[i][j] && atl[i][j]) result.add(Arrays.asList(i, j));
        return result;
    }

    private void bfs(int[][] h, Queue<int[]> q, boolean[][] visited) {
        int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
        while (!q.isEmpty()) {
            int[] cell = q.poll();
            for (int[] d : dirs) {
                int r = cell[0] + d[0], c = cell[1] + d[1];
                if (r < 0 || r >= h.length || c < 0 || c >= h[0].length
                        || visited[r][c] || h[r][c] < h[cell[0]][cell[1]]) continue;
                visited[r][c] = true;
                q.offer(new int[]{r, c});
            }
        }
    }
}
