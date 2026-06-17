package com.dsa.companies.binance.graph;

import java.util.*;

/** Graph backed by a raw array of {@code ArrayList}s ({@code List<Integer>[]}). */
public class AdjacencyArrayGraph {

    private final List<Integer>[] adj;

    @SuppressWarnings("unchecked")
    public AdjacencyArrayGraph(int size) {
        adj = (List<Integer>[]) new ArrayList[size];
        for (int i = 0; i < size; i++) {
            adj[i] = new ArrayList<>();
        }
    }

    public void connect(int node1, int node2) {
        adj[node1].add(node2);
        adj[node2].add(node1);
    }

    /** BFS-based connectivity check. */
    public boolean isConnected(int node1, int node2) {
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        queue.add(node1);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            if (node == node2) {
                return true;
            }
            visited.add(node);
            for (Integer neighbor : adj[node]) {
                if (!visited.contains(neighbor)) {
                    queue.add(neighbor);
                }
            }
        }
        return false;
    }
}
