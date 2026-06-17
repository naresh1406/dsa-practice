package com.dsa.companies.binance;

import java.util.PriorityQueue;

/**
 * ============================================================
 *  LC #42 — Trapping Rain Water                            [HARD]
 *  (follow-up below: LC #407 — Trapping Rain Water II, 2D grid)
 * ============================================================
 * Given n non-negative integers representing an elevation map where the
 * width of each bar is 1, compute how much water it can trap after
 * raining.
 *
 * Example:
 *  Input : height = [0,1,0,2,1,0,1,3,2,1,2,1]
 *  Output: 6
 *
 * Constraints:
 *  1 <= height.length <= 2*10^4
 *  0 <= height[i] <= 10^5
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: water trapped ABOVE index i is bounded by the shorter
 * of the tallest bar to its left and the tallest bar to its right:
 *   water[i] = max(0, min(leftMax[i], rightMax[i]) - height[i])
 *
 * Brute force recomputes leftMax/rightMax by scanning outward from
 * every index — wasteful repeated work. Precomputing leftMax[] and
 * rightMax[] arrays in one pass each removes the repetition.
 *
 * TRICK (O(1) space): you don't actually need both arrays stored at
 * once. Walk two pointers inward from both ends, tracking running
 * leftMax/rightMax. Whichever side has the SMALLER running max is the
 * side that determines water at that pointer's position right now —
 * because the other side is GUARANTEED to have something at least
 * that tall between here and the end (its running max already proves
 * it). So you can safely settle that pointer's water level immediately
 * and move it inward — exactly the same "move the smaller bound"
 * trick as Container With Most Water.
 *
 * 2D FOLLOW-UP (LC 407): water trapped at an interior cell is bounded
 * by the LOWEST point along its surrounding boundary (think of the
 * boundary as a wall — water leaks out wherever the wall is lowest).
 * Use a min-heap seeded with all border cells; repeatedly expand from
 * the globally lowest boundary cell into its unvisited neighbors
 * (Prim's/Dijkstra-style greedy) — this guarantees correctness because
 * once a cell is the minimum in the current boundary, no future,
 * not-yet-processed boundary cell can offer a lower wall around it.
 * ============================================================
 */
public class P42TrappingRainWater {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // For each index, scan left and right to find leftMax/rightMax.
    // Time : O(n^2)  |  Space: O(1)
    public int trapBrute(int[] height) {
        int n = height.length;
        int total = 0;
        for (int i = 0; i < n; i++) {
            int leftMax = 0;
            for (int l = 0; l <= i; l++) leftMax = Math.max(leftMax, height[l]);

            int rightMax = 0;
            for (int r = i; r < n; r++) rightMax = Math.max(rightMax, height[r]);

            total += Math.min(leftMax, rightMax) - height[i];
        }
        return total;
    }

    // ── APPROACH 2: DP — Precomputed leftMax[] / rightMax[] ───────────
    // Time : O(n)  |  Space: O(n)
    public int trapDP(int[] height) {
        int n = height.length;
        if (n == 0) return 0;

        int[] leftMax = new int[n];
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) leftMax[i] = Math.max(leftMax[i - 1], height[i]);

        int[] rightMax = new int[n];
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) rightMax[i] = Math.max(rightMax[i + 1], height[i]);

        int total = 0;
        for (int i = 0; i < n; i++) {
            total += Math.min(leftMax[i], rightMax[i]) - height[i];
        }
        return total;
    }

    // ── APPROACH 3: Optimal — Two Pointers ────────────────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: move inward from whichever side has the smaller running
    // max — the other side is already proven tall enough by its own
    // running max, so the smaller side's water level is fully decided.
    public int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int total = 0;

        while (left < right) {
            if (height[left] <= height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                total += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                total += rightMax - height[right];
                right--;
            }
        }
        return total;
    }

    // ── FOLLOW-UP: LC 407 — Trapping Rain Water II (2D grid) ──────────
    // Time : O(rows*cols*log(rows*cols))  |  Space: O(rows*cols)
    // TRICK: water at any interior cell is bounded by the LOWEST point
    // on its surrounding boundary. Seed a min-heap with all border
    // cells, then repeatedly expand from the lowest current boundary
    // cell into unvisited neighbors (Dijkstra/Prim's-style greedy) —
    // once a cell is popped as the global min of the boundary, no
    // later cell can lower the wall around its neighbors, so the water
    // level computed at pop time is final.
    public int trapRainWater2D(int[][] heightMap) {
        if (heightMap == null || heightMap.length == 0 || heightMap[0].length == 0) return 0;

        int rows = heightMap.length, cols = heightMap[0].length;
        if (rows < 3 || cols < 3) return 0; // no interior cells possible

        boolean[][] visited = new boolean[rows][cols];
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // [height, row, col]

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (r == 0 || r == rows - 1 || c == 0 || c == cols - 1) {
                    minHeap.offer(new int[]{heightMap[r][c], r, c});
                    visited[r][c] = true;
                }
            }
        }

        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int totalWater = 0;

        while (!minHeap.isEmpty()) {
            int[] cell = minHeap.poll();
            int boundaryHeight = cell[0], row = cell[1], col = cell[2];

            for (int[] dir : dirs) {
                int nr = row + dir[0], nc = col + dir[1];
                if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || visited[nr][nc]) continue;

                visited[nr][nc] = true;
                totalWater += Math.max(0, boundaryHeight - heightMap[nr][nc]);
                // the neighbor becomes part of the new boundary at whichever
                // height is taller — the water surface can't be lower than
                // the wall that's currently holding it back
                minHeap.offer(new int[]{Math.max(boundaryHeight, heightMap[nr][nc]), nr, nc});
            }
        }
        return totalWater;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P42TrappingRainWater sol = new P42TrappingRainWater();

        int[] h1 = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println(sol.trapBrute(h1)); // expected: 6
        System.out.println(sol.trapDP(h1));    // expected: 6
        System.out.println(sol.trap(h1));      // expected: 6

        int[] h2 = {4, 2, 0, 3, 2, 5};
        System.out.println(sol.trap(h2));      // expected: 9

        int[][] grid = {
            {1, 4, 3, 1, 3, 2},
            {3, 2, 1, 3, 2, 4},
            {2, 3, 3, 2, 3, 1}
        };
        System.out.println(sol.trapRainWater2D(grid)); // expected: 4
    }
}
