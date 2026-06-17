package com.dsa.companies.binance.graph;

import java.util.*;

/** Graph backed by a {@code List<List<Integer>>} adjacency list. */
public class AdjacencyListGraph {

    private final List<List<Integer>> adjList;

    public AdjacencyListGraph(int size) {
        adjList = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    public void connect(int node1, int node2) {
        adjList.get(node1).add(node2);
        adjList.get(node2).add(node1);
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
            for (Integer neighbor : adjList.get(node)) {
                if (!visited.contains(neighbor)) {
                    queue.add(neighbor);
                }
            }
        }
        return false;
    }

    /** Recursive DFS-based connectivity check. */
    public boolean isConnectedDFS(int node1, int node2) {
        return dfs(node1, node2, new HashSet<>());
    }

    private boolean dfs(int node, int target, Set<Integer> visited) {
        if (node == target) {
            return true;
        }
        visited.add(node);
        for (Integer neighbor : adjList.get(node)) {
            if (!visited.contains(neighbor) && dfs(neighbor, target, visited)) {
                return true;
            }
        }
        return false;
    }

    /** Iterative DFS (explicit stack) connectivity check. */
    public boolean isConnectedDFSIterative(int node1, int node2) {
        Deque<Integer> stack = new ArrayDeque<>();
        Set<Integer> visited = new HashSet<>();
        stack.push(node1);

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (node == node2) {
                return true;
            }
            if (!visited.add(node)) {
                continue;
            }
            for (Integer neighbor : adjList.get(node)) {
                if (!visited.contains(neighbor)) {
                    stack.push(neighbor);
                }
            }
        }
        return false;
    }
}
