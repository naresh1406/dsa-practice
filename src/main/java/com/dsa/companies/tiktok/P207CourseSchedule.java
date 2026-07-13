package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #207 — Course Schedule                              [MEDIUM]
 * ============================================================
 * There are `numCourses` courses labeled 0..numCourses-1. You are
 * given an array `prerequisites` where prerequisites[i] = [a, b]
 * means you must take course b before course a. Return true if you
 * can finish all courses, i.e. there is no cycle in the directed
 * graph of dependencies.
 *
 * Example:
 *  Input : numCourses = 2, prerequisites = [[1,0]]
 *  Output: true   (take 0, then 1)
 *
 *  Input : numCourses = 2, prerequisites = [[1,0],[0,1]]
 *  Output: false  (0 needs 1, 1 needs 0 -> cycle)
 *
 * Constraints:
 *  1 <= numCourses <= 2000, 0 <= prerequisites.length <= 5000
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: "Can I finish all courses?" is exactly "is this
 * directed graph of prerequisite edges ACYCLIC?" A course schedule
 * is feasible iff the graph has a valid topological order, which
 * exists iff there is no cycle.
 *
 * APPROACH 1 (DFS coloring): mark each node WHITE (unvisited), GRAY
 * (currently on the recursion stack / being explored), or BLACK
 * (fully explored, safe). If DFS ever reaches a GRAY node, that's a
 * back-edge to an ancestor in the current path -> a cycle. Reaching
 * a BLACK node means "already proven safe, skip it" (memoization,
 * keeps this O(V+E) instead of exponential).
 *
 * APPROACH 2 (Kahn's algorithm, optimal, BFS topological sort):
 * compute in-degree of every node. Seed a queue with all nodes that
 * have in-degree 0 (no prerequisites — safe to take immediately).
 * Repeatedly pop a node, "take" it, and decrement the in-degree of
 * each neighbor; whenever a neighbor's in-degree hits 0, push it.
 * TRICK: this detects a cycle IMPLICITLY, with no explicit
 * visited/gray bookkeeping — nodes trapped in a cycle always have
 * at least one incoming edge from another node in that same cycle,
 * so their in-degree can never reach 0 and they are never dequeued.
 * If the count of dequeued (processed) nodes at the end is less than
 * numCourses, some nodes were never freed -> a cycle exists.
 * ============================================================
 */
public class P207CourseSchedule {

    // ── APPROACH 1: DFS cycle detection with white/gray/black coloring ─
    // Time : O(V+E)  |  Space: O(V+E) for adjacency list + O(V) recursion
    // TRICK: GRAY = "on the current DFS path" -> revisiting a GRAY node
    // means we looped back onto our own path, i.e. a cycle. BLACK =
    // "fully explored and cycle-free" -> revisiting is fine, skip it.
    private static final int WHITE = 0, GRAY = 1, BLACK = 2;

    public boolean canFinishDFS(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = buildGraph(numCourses, prerequisites);
        int[] color = new int[numCourses]; // defaults to WHITE (0)

        for (int course = 0; course < numCourses; course++) {
            if (color[course] == WHITE) {
                if (hasCycleDFS(graph, course, color)) return false;
            }
        }
        return true;
    }

    private boolean hasCycleDFS(List<List<Integer>> graph, int node, int[] color) {
        color[node] = GRAY;
        for (int next : graph.get(node)) {
            if (color[next] == GRAY) return true;               // back-edge -> cycle
            if (color[next] == WHITE && hasCycleDFS(graph, next, color)) return true;
            // color[next] == BLACK -> already proven acyclic from here, skip
        }
        color[node] = BLACK;
        return false;
    }

    // ── APPROACH 2: Kahn's algorithm — BFS topological sort (optimal) ──
    // Time : O(V+E)  |  Space: O(V+E)
    // TRICK: nodes stuck in a cycle never reach in-degree 0 because every
    // node in a cycle has at least one prerequisite also inside the
    // cycle, which never gets processed first. So a cycle shows up simply
    // as "processedCount < numCourses" at the end — no explicit
    // visiting-state tracking needed.
    public boolean canFinishKahn(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = buildGraph(numCourses, prerequisites);
        int[] inDegree = new int[numCourses];
        for (int[] pre : prerequisites) {
            inDegree[pre[0]]++; // edge b -> a (take b before a), so a's in-degree grows
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int course = 0; course < numCourses; course++) {
            if (inDegree[course] == 0) queue.offer(course);
        }

        int processed = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            processed++;
            for (int next : graph.get(course)) {
                if (--inDegree[next] == 0) queue.offer(next);
            }
        }

        return processed == numCourses;
    }

    private List<List<Integer>> buildGraph(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        for (int[] pre : prerequisites) {
            int course = pre[0], prereq = pre[1];
            graph.get(prereq).add(course); // edge prereq -> course
        }
        return graph;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P207CourseSchedule sol = new P207CourseSchedule();

        int[][] pre1 = {{1, 0}};
        System.out.println(sol.canFinishDFS(2, pre1));  // true
        System.out.println(sol.canFinishKahn(2, pre1)); // true

        int[][] pre2 = {{1, 0}, {0, 1}};
        System.out.println(sol.canFinishDFS(2, pre2));  // false
        System.out.println(sol.canFinishKahn(2, pre2)); // false

        int[][] pre3 = {{1, 0}, {2, 1}, {3, 2}};
        System.out.println(sol.canFinishDFS(4, pre3));  // true
        System.out.println(sol.canFinishKahn(4, pre3)); // true

        int[][] pre4 = {{1, 0}, {2, 1}, {0, 2}}; // 0 -> 1 -> 2 -> 0 cycle
        System.out.println(sol.canFinishDFS(3, pre4));  // false
        System.out.println(sol.canFinishKahn(3, pre4)); // false

        int[][] pre5 = {};
        System.out.println(sol.canFinishKahn(5, pre5)); // true (no prerequisites at all)
    }
}
