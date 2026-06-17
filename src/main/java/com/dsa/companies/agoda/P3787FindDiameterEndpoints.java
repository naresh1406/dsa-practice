package com.dsa.companies.agoda;

import java.util.*;

/**
 * ============================================================
 *  LC #3787 — Find Diameter Endpoints of a Tree           [MEDIUM]
 * ============================================================
 * Given an undirected tree with n nodes (0-indexed) and n-1 edges,
 * find the two endpoints of the diameter (the longest path in the tree).
 * Return them as [u, v] where u <= v. If multiple answers, return any.
 *
 * Example:
 *  Input : n=5, edges=[[0,1],[1,2],[2,3],[0,4]]
 *  Output: [3,4]  (path: 3-2-1-0-4, length 4)
 *
 * Constraints:
 *  1 <= n <= 10^4
 *  edges.length == n-1
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Classic 2-BFS algorithm for tree diameter:
 *  1. BFS from any node → find the farthest node u.
 *  2. BFS from u → find the farthest node v.
 *  The path u→v is the diameter.
 *
 * TRICK: In a tree (no cycles), the farthest node from any node
 * is always one endpoint of a diameter. This can be proved by
 * contradiction. Two BFS runs give both endpoints in O(n).
 *
 * PATTERN: Double BFS for tree diameter.
 * ============================================================
 */
public class P3787FindDiameterEndpoints {

    // ── APPROACH 1: Brute Force — BFS/DFS from Every Node ────────────
    // Time : O(n²)  |  Space: O(n)
    public int[] findDiameterEndpointsBrute(int n, int[][] edges) {
        List<List<Integer>> adj = buildGraph(n, edges);
        int maxDist = -1, u = 0, v = 0;
        for (int start = 0; start < n; start++) {
            int[] dist = bfs(start, adj, n);
            for (int end = 0; end < n; end++) {
                if (dist[end] > maxDist) {
                    maxDist = dist[end];
                    u = start;
                    v = end;
                }
            }
        }
        return new int[]{Math.min(u, v), Math.max(u, v)};
    }

    // ── APPROACH 2: Optimal — Double BFS ─────────────────────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: BFS from node 0 → find farthest u, BFS from u → find farthest v.
    public int[] findDiameterEndpoints(int n, int[][] edges) {
        List<List<Integer>> adj = buildGraph(n, edges);

        // Step 1: BFS from node 0 to find one endpoint u
        int[] dist1 = bfs(0, adj, n);
        int u = 0;
        for (int i = 1; i < n; i++) {
            if (dist1[i] > dist1[u]) u = i;
        }

        // Step 2: BFS from u to find the other endpoint v
        int[] dist2 = bfs(u, adj, n);
        int v = 0;
        for (int i = 1; i < n; i++) {
            if (dist2[i] > dist2[v]) v = i;
        }

        return new int[]{Math.min(u, v), Math.max(u, v)};
    }

    private List<List<Integer>> buildGraph(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        return adj;
    }

    private int[] bfs(int start, List<List<Integer>> adj, int n) {
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);
        dist[start] = 0;
        while (!q.isEmpty()) {
            int node = q.poll();
            for (int neighbor : adj.get(node)) {
                if (dist[neighbor] == -1) {
                    dist[neighbor] = dist[node] + 1;
                    q.offer(neighbor);
                }
            }
        }
        return dist;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P3787FindDiameterEndpoints sol = new P3787FindDiameterEndpoints();
        System.out.println(Arrays.toString(sol.findDiameterEndpoints(5,
            new int[][]{{0,1},{1,2},{2,3},{0,4}}))); // [3,4]
        System.out.println(Arrays.toString(sol.findDiameterEndpoints(4,
            new int[][]{{0,1},{1,2},{1,3}}))); // [0,2] or [0,3] or [2,3]
    }
}
