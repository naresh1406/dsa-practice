package com.dsa.problems.graphs;

import java.util.*;

/**
 * ============================================================
 *  LC #133 — Clone Graph                            [MEDIUM]
 * ============================================================
 * Given a reference of a node in a connected undirected graph,
 * return a deep copy (clone) of the graph.
 *
 * Each node has:  int val,  List<Node> neighbors
 *
 * Approach: DFS + HashMap  →  O(V+E) time | O(V) space
 *  HashMap maps original node → cloned node (tracks visited).
 *  For each original node: clone it, then recursively clone neighbors.
 * ============================================================
 */
public class CloneGraph {

    // Node definition (same as LeetCode)
    static class Node {
        public int val;
        public List<Node> neighbors;
        public Node(int val) {
            this.val = val;
            this.neighbors = new ArrayList<>();
        }
    }

    private HashMap<Node, Node> visited = new HashMap<>();

    public Node cloneGraph(Node node) {
        if (node == null) return null;

        // Already cloned this node? Return the clone.
        if (visited.containsKey(node)) return visited.get(node);

        // Create clone and register BEFORE recursing (handles cycles)
        Node clone = new Node(node.val);
        visited.put(node, clone);

        // Recursively clone all neighbors
        for (Node neighbor : node.neighbors) {
            clone.neighbors.add(cloneGraph(neighbor));
        }
        return clone;
    }
}
