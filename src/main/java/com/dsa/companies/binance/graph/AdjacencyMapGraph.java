package com.dsa.companies.binance.graph;

import java.util.*;

/** Graph backed by a {@code Map<Integer, List<Integer>>} adjacency list; handy for sparse / non-contiguous node ids. */
public class AdjacencyMapGraph {

    private final Map<Integer, List<Integer>> adjMap = new HashMap<>();

    public void connect(int node1, int node2) {
        adjMap.computeIfAbsent(node1, k -> new ArrayList<>()).add(node2);
        adjMap.computeIfAbsent(node2, k -> new ArrayList<>()).add(node1);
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
            for (Integer neighbor : adjMap.getOrDefault(node, List.of())) {
                if (!visited.contains(neighbor)) {
                    queue.add(neighbor);
                }
            }
        }
        return false;
    }
}
