package com.dsa.companies.binance;

import java.util.*;

/**
 * ============================================================
 *  LC #210 — Course Schedule II                           [MEDIUM]
 * ============================================================
 * Framed for Binance: you are given a dependency graph of internal
 * SERVICES — prerequisites[i] = [a, b] means "service b must be
 * deployed before service a". Return a valid DEPLOYMENT ORDER for
 * all `numServices` services. If no valid order exists (a circular
 * dependency), return an empty array.
 *
 * Example:
 *  Input : numServices=4, prerequisites=[[1,0],[2,0],[3,1],[3,2]]
 *  Output: [0,1,2,3] (or [0,2,1,3] — any valid topological order)
 *
 * Constraints:
 *  1 <= numServices <= 2000
 *  0 <= prerequisites.length <= numServices*(numServices-1)
 *  No duplicate edges, no self-loops.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: "Valid deployment order" = topological sort of the
 * dependency DAG. If the graph has a cycle, there is NO valid order
 * (service A needs B, B needs A — deadlock), so cycle detection is
 * baked into both approaches below.
 *
 * APPROACH A — DFS + 3-color cycle detection:
 *   WHITE (0) = unvisited, GRAY (1) = currently on the recursion
 *   stack (being explored), BLACK (2) = fully finished.
 *   TRICK: if DFS reaches a GRAY node, that's a back-edge — we've
 *   looped back to an ancestor in the current path, i.e. a cycle.
 *   A node only gets appended to the result AFTER all its
 *   dependencies are fully explored (post-order), so reversing the
 *   post-order gives "things with no deps first".
 *
 * APPROACH B — Kahn's algorithm (BFS by in-degree), the one most
 * commonly used in practice for build/deploy systems:
 *   TRICK: a service with in-degree 0 has no unresolved
 *   dependencies — it's safe to deploy right now. Deploy it, then
 *   decrement the in-degree of everything that depended on it (those
 *   dependencies are now satisfied). Whenever a node's in-degree hits
 *   0, it becomes deployable — push it to the queue.
 *   If we deploy fewer than numServices services before the queue
 *   empties, the leftover services are stuck in a cycle.
 * ============================================================
 */
public class P210CourseScheduleII {

    // ── APPROACH 1: DFS Topological Sort (3-color cycle detection) ───
    // Time : O(V+E)  |  Space: O(V+E)
    public int[] findOrderDFS(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = buildGraph(numCourses, prerequisites);
        int[] color = new int[numCourses]; // 0=white, 1=gray, 2=black
        Deque<Integer> postOrder = new ArrayDeque<>();

        for (int i = 0; i < numCourses; i++) {
            if (color[i] == 0 && hasCycleDFS(graph, i, color, postOrder)) {
                return new int[0]; // cycle -> no valid order
            }
        }

        int[] result = new int[numCourses];
        int idx = 0;
        for (int node : postOrder) result[idx++] = node; // ArrayDeque pushed front -> already in order
        return result;
    }

    private boolean hasCycleDFS(List<List<Integer>> graph, int node, int[] color, Deque<Integer> postOrder) {
        color[node] = 1; // gray: currently exploring
        for (int next : graph.get(node)) {
            if (color[next] == 1) return true;             // back-edge -> cycle
            if (color[next] == 0 && hasCycleDFS(graph, next, color, postOrder)) return true;
        }
        color[node] = 2; // black: fully explored
        postOrder.addFirst(node); // push to FRONT so final deque is already root-first order
        return false;
    }

    // ── APPROACH 2: Kahn's Algorithm (BFS via in-degree) — optimal ───
    // Time : O(V+E)  |  Space: O(V+E)
    // TRICK: services with in-degree 0 are immediately deployable.
    // Peel them off, decrement neighbors' in-degree, repeat.
    public int[] findOrderKahn(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        int[] inDegree = new int[numCourses];

        for (int[] p : prerequisites) {
            int service = p[0], dependsOn = p[1];
            graph.get(dependsOn).add(service);
            inDegree[service]++;
        }

        Queue<Integer> deployable = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) if (inDegree[i] == 0) deployable.offer(i);

        int[] order = new int[numCourses];
        int idx = 0;
        while (!deployable.isEmpty()) {
            int curr = deployable.poll();
            order[idx++] = curr;
            for (int dependent : graph.get(curr)) {
                if (--inDegree[dependent] == 0) deployable.offer(dependent);
            }
        }

        return idx == numCourses ? order : new int[0]; // didn't deploy everything -> cycle
    }

    private List<List<Integer>> buildGraph(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        for (int[] p : prerequisites) graph.get(p[1]).add(p[0]); // dependsOn -> service
        return graph;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P210CourseScheduleII sol = new P210CourseScheduleII();

        System.out.println(Arrays.toString(sol.findOrderDFS(4, new int[][]{{1,0},{2,0},{3,1},{3,2}})));   // e.g. [0,2,1,3]
        System.out.println(Arrays.toString(sol.findOrderKahn(4, new int[][]{{1,0},{2,0},{3,1},{3,2}})));  // e.g. [0,1,2,3]

        System.out.println(Arrays.toString(sol.findOrderDFS(2, new int[][]{{1,0}})));   // [0,1]
        System.out.println(Arrays.toString(sol.findOrderKahn(2, new int[][]{{1,0}})));  // [0,1]

        // circular dependency: 0 needs 1, 1 needs 0
        System.out.println(Arrays.toString(sol.findOrderDFS(2, new int[][]{{1,0},{0,1}})));   // []
        System.out.println(Arrays.toString(sol.findOrderKahn(2, new int[][]{{1,0},{0,1}})));  // []
    }
}
