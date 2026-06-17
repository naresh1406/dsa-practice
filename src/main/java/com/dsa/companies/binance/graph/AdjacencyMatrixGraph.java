package com.dsa.companies.binance.graph;

import java.util.*;

/** Graph backed by a {@code boolean[][]} adjacency matrix. */
public class AdjacencyMatrixGraph {

    private final int size;
    private final boolean[][] matrix;

    public AdjacencyMatrixGraph(int size) {
        this.size = size;
        matrix = new boolean[size][size];
    }

    public void connect(int node1, int node2) {
        matrix[node1][node2] = true;
        matrix[node2][node1] = true;
    }

    /** BFS-based connectivity check. */
    public boolean isConnected(int node1, int node2) {
        Queue<Integer> queue = new LinkedList<>();
        boolean[] visited = new boolean[size];
        queue.add(node1);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            if (node == node2) {
                return true;
            }
            visited[node] = true;
            for (int neighbor = 0; neighbor < size; neighbor++) {
                if (matrix[node][neighbor] && !visited[neighbor]) {
                    queue.add(neighbor);
                }
            }
        }
        return false;
    }
}
