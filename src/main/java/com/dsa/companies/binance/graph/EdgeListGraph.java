package com.dsa.companies.binance.graph;

import java.util.*;

/** Graph backed by a plain edge list ({@code List<int[]>}); no adjacency structure at all. */
public class EdgeListGraph {

    private final List<int[]> edges = new ArrayList<>();

    public void connect(int node1, int node2) {
        edges.add(new int[]{node1, node2});
    }

    /** BFS-based connectivity check, scanning the edge list on every expansion. */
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
            for (int[] edge : edges) {
                if (edge[0] == node && !visited.contains(edge[1])) {
                    queue.add(edge[1]);
                } else if (edge[1] == node && !visited.contains(edge[0])) {
                    queue.add(edge[0]);
                }
            }
        }
        return false;
    }
}
