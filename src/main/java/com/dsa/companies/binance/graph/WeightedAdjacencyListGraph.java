package com.dsa.companies.binance.graph;

import java.util.*;

/** Weighted graph backed by a {@code List<List<int[]>>} adjacency list ({@code [neighbor, weight]} pairs). */
public class WeightedAdjacencyListGraph {

    private final List<List<int[]>> adjList;

    public WeightedAdjacencyListGraph(int size) {
        adjList = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    public void connect(int node1, int node2, int weight) {
        adjList.get(node1).add(new int[]{node2, weight});
        adjList.get(node2).add(new int[]{node1, weight});
    }

    /** BFS-based connectivity check; ignores edge weights. */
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
            for (int[] edge : adjList.get(node)) {
                int neighbor = edge[0];
                if (!visited.contains(neighbor)) {
                    queue.add(neighbor);
                }
            }
        }
        return false;
    }
}
