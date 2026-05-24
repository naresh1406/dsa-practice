package com.dsa.problems.graphs;

import java.util.*;

/**
 * ============================================================
 *  LC #261 — Graph Valid Tree                       [MEDIUM]
 * ============================================================
 * Given n nodes (0..n-1) and a list of undirected edges,
 * return true if they form a valid tree.
 *
 * A tree: connected + no cycles → must have exactly n-1 edges.
 *
 * Example: n=5, edges=[[0,1],[0,2],[0,3],[1,4]] → true
 * ============================================================
 */
public class GraphValidTree {

    // ── Approach 1: DFS ──────────────────────────────────────────────
    // Quick check: a tree has n-1 edges.
    // Then DFS to ensure all nodes are reachable (connected) and no cycle.
    // Time: O(V+E)  |  Space: O(V+E)
    public boolean validTreeDFS(int n, int[][] edges) {
        if (edges.length != n - 1) return false;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }

        boolean[] visited = new boolean[n];
        dfs(adj, visited, 0);
        for (boolean v : visited) if (!v) return false; // not connected
        return true;
    }
    private void dfs(List<List<Integer>> adj, boolean[] visited, int node) {
        visited[node] = true;
        for (int neighbor : adj.get(node))
            if (!visited[neighbor]) dfs(adj, visited, neighbor);
    }

    // ── Approach 2: Optimal — Union-Find ─────────────────────────────
    // Use DSU: for each edge, union its endpoints.
    // If they already share a root → cycle. At the end, check connectivity.
    // Time: O(E * α(n)) ≈ O(E)  |  Space: O(n)
    public boolean validTree(int n, int[][] edges) {
        if (edges.length != n - 1) return false;
        int[] parent = new int[n], rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        for (int[] e : edges) {
            int ra = find(parent, e[0]), rb = find(parent, e[1]);
            if (ra == rb) return false; // cycle!
            if (rank[ra] < rank[rb]) parent[ra] = rb;
            else if (rank[ra] > rank[rb]) parent[rb] = ra;
            else { parent[rb] = ra; rank[ra]++; }
        }
        return true;
    }
    private int find(int[] parent, int x) {
        if (parent[x] != x) parent[x] = find(parent, parent[x]); // path compression
        return parent[x];
    }
}
