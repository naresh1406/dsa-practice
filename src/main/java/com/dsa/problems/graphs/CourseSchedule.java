package com.dsa.problems.graphs;

import java.util.*;

/**
 * ============================================================
 *  LC #207 — Course Schedule                        [MEDIUM]
 * ============================================================
 * Given numCourses and prerequisites, can you finish all courses?
 * (Detect if directed graph has a cycle.)
 *
 * Example: numCourses=2, prerequisites=[[1,0]] → true
 *          numCourses=2, prerequisites=[[1,0],[0,1]] → false (cycle)
 * ============================================================
 */
public class CourseSchedule {

    // ── Approach 1: DFS Cycle Detection ──────────────────────────────
    // Use a visited state: 0=unvisited, 1=visiting(in stack), 2=done.
    // If we revisit a "visiting" node → cycle found.
    // Time: O(V+E)  |  Space: O(V+E)
    public boolean canFinishDFS(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        for (int[] p : prerequisites) adj.get(p[1]).add(p[0]);

        int[] state = new int[numCourses]; // 0=unvisited,1=visiting,2=done
        for (int i = 0; i < numCourses; i++)
            if (state[i] == 0 && hasCycle(adj, state, i)) return false;
        return true;
    }
    private boolean hasCycle(List<List<Integer>> adj, int[] state, int node) {
        state[node] = 1;
        for (int neighbor : adj.get(node)) {
            if (state[neighbor] == 1) return true;  // back edge → cycle
            if (state[neighbor] == 0 && hasCycle(adj, state, neighbor)) return true;
        }
        state[node] = 2;
        return false;
    }

    // ── Approach 2: Optimal — BFS Topological Sort (Kahn's Algorithm) ─
    // Count in-degrees. Add nodes with in-degree=0 to queue.
    // If we can process all nodes → no cycle.
    // Time: O(V+E)  |  Space: O(V+E)
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        for (int[] p : prerequisites) { adj.get(p[1]).add(p[0]); inDegree[p[0]]++; }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) if (inDegree[i] == 0) queue.offer(i);

        int processed = 0;
        while (!queue.isEmpty()) {
            int node = queue.poll(); processed++;
            for (int neighbor : adj.get(node))
                if (--inDegree[neighbor] == 0) queue.offer(neighbor);
        }
        return processed == numCourses;
    }
}
