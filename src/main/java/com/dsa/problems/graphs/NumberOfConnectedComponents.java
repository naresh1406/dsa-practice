package com.dsa.problems.graphs;

import java.util.*;

/**
 * ============================================================
 *  LC #323 — Number of Connected Components in Undirected Graph [MEDIUM]
 * ============================================================
 * Given n nodes and edges, find the number of connected components.
 *
 * Example: n=5, edges=[[0,1],[1,2],[3,4]] → 2
 * ============================================================
 */
public class NumberOfConnectedComponents {

    // ── Approach 1: DFS / BFS ────────────────────────────────────────
    // Visit every unvisited node via DFS; count starts.
    // Time: O(V+E)  |  Space: O(V+E)
    public int countComponentsDFS(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        boolean[] visited = new boolean[n];
        int count = 0;
        for (int i = 0; i < n; i++)
            if (!visited[i]) { dfs(adj, visited, i); count++; }
        return count;
    }
    private void dfs(List<List<Integer>> adj, boolean[] visited, int node) {
        visited[node] = true;
        for (int nb : adj.get(node)) if (!visited[nb]) dfs(adj, visited, nb);
    }

    // ── Approach 2: Optimal — Union-Find ─────────────────────────────
    // Union nodes for each edge. Count distinct roots.
    // Time: O(E * α(n))  |  Space: O(n)
    public int countComponents(int n, int[][] edges) {
        int[] parent = new int[n], rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        int components = n;
        for (int[] e : edges) {
            int ra = find(parent, e[0]), rb = find(parent, e[1]);
            if (ra != rb) {
                components--;
                if (rank[ra] < rank[rb]) parent[ra] = rb;
                else if (rank[ra] > rank[rb]) parent[rb] = ra;
                else { parent[rb] = ra; rank[ra]++; }
            }
        }
        return components;
    }
    private int find(int[] parent, int x) {
        if (parent[x] != x) parent[x] = find(parent, parent[x]);
        return parent[x];
    }
}
