package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #886 — Possible Bipartition                         [MEDIUM]
 * ============================================================
 * We want to split n people (labeled 1..n) into two groups of any
 * size. Each person may dislike some other people, and they should
 * not go into the same group. Given the array `dislikes` where
 * dislikes[i] = [a, b] means a and b dislike each other, return
 * true if it is possible to split everyone into two groups this way.
 * (Equivalent to LC #785 Is Graph Bipartite, phrased as an edge list.)
 *
 * Example:
 *  Input : n = 4, dislikes = [[1,2],[1,3],[2,4]]
 *  Output: true   (group A = {1,4}, group B = {2,3})
 *
 *  Input : n = 3, dislikes = [[1,2],[1,3],[2,3]]
 *  Output: false  (triangle -> odd cycle -> impossible)
 *
 * Constraints:
 *  1 <= n <= 2000, 0 <= dislikes.length <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: splitting people into two groups such that no
 * "dislike" edge has both endpoints in the same group is EXACTLY
 * 2-COLORING the dislike graph. A graph is 2-colorable iff it is
 * BIPARTITE iff it contains no ODD-LENGTH cycle.
 *
 * APPROACH 1 (brute force): try every one of the 2^n possible
 * colorings of the n people and check whether ANY of them satisfies
 * every dislike edge (endpoints differently colored). Correct but
 * exponential — only tractable for tiny n, which is why the test in
 * main() below is deliberately kept small so it actually finishes.
 *
 * APPROACH 2 (optimal, greedy alternating BFS/DFS coloring): assign
 * an arbitrary color (say 0) to an unvisited node, then BFS/DFS to
 * every neighbor assigning the OPPOSITE color. If we ever reach a
 * neighbor that already has a color and it's the SAME as the current
 * node's color, we found a conflict -> not bipartite -> return false.
 * Must loop over every node as a potential BFS/DFS root because the
 * dislike graph may be DISCONFONNECTED (isolated people, or people
 * with no listed dislikes, still need to be accounted for and don't
 * block each other).
 * TRICK: this greedy strategy is optimal, not just a heuristic — a
 * graph is 2-colorable iff no odd cycle exists, and alternating BFS
 * either successfully 2-colors the whole component or hits a
 * same-color clash, WHICH ONLY HAPPENS when an odd cycle forces two
 * nodes an even distance apart (same color under alternation) to
 * also be directly connected by an edge (forcing them to differ) —
 * i.e. exactly when the component is non-bipartite.
 * ============================================================
 */
public class P886PossibleBipartition {

    // ── APPROACH 1: Brute force — try all 2^n colorings ─────────────────
    // Time : O(2^n * E)  |  Space: O(n)
    // Exponential; only usable for very small n. Included to make the
    // "coloring" framing explicit before the greedy optimal approach.
    public boolean possibleBipartitionBruteForce(int n, int[][] dislikes) {
        int[] color = new int[n + 1]; // color[i] in {0, 1}, 1-indexed people
        return tryColorings(1, n, dislikes, color);
    }

    private boolean tryColorings(int person, int n, int[][] dislikes, int[] color) {
        if (person > n) return isValidColoring(dislikes, color);
        color[person] = 0;
        if (tryColorings(person + 1, n, dislikes, color)) return true;
        color[person] = 1;
        if (tryColorings(person + 1, n, dislikes, color)) return true;
        return false;
    }

    private boolean isValidColoring(int[][] dislikes, int[] color) {
        for (int[] d : dislikes) {
            if (color[d[0]] == color[d[1]]) return false;
        }
        return true;
    }

    // ── APPROACH 2: Optimal — greedy alternating-color BFS ─────────────
    // Time : O(n + E)  |  Space: O(n + E)
    // TRICK: color[] doubles as both "visited" (unset = -1) and the
    // actual color assignment (0 or 1). A same-color neighbor found
    // during BFS is a direct proof of an odd cycle -> not bipartite.
    public boolean possibleBipartitionBFS(int n, int[][] dislikes) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) graph.add(new ArrayList<>());
        for (int[] d : dislikes) {
            graph.get(d[0]).add(d[1]);
            graph.get(d[1]).add(d[0]);
        }

        int[] color = new int[n + 1];
        Arrays.fill(color, -1); // -1 = uncolored/unvisited

        for (int start = 1; start <= n; start++) {
            if (color[start] != -1) continue; // already colored via an earlier component
            color[start] = 0;
            Queue<Integer> queue = new LinkedList<>();
            queue.offer(start);

            while (!queue.isEmpty()) {
                int node = queue.poll();
                for (int neighbor : graph.get(node)) {
                    if (color[neighbor] == -1) {
                        color[neighbor] = 1 - color[node]; // opposite color
                        queue.offer(neighbor);
                    } else if (color[neighbor] == color[node]) {
                        return false; // conflict: neighbor forced to same color -> odd cycle
                    }
                }
            }
        }
        return true;
    }

    // ── APPROACH 2b: Optimal — greedy alternating-color DFS (equivalent) ─
    // Time : O(n + E)  |  Space: O(n + E) + O(n) recursion depth
    public boolean possibleBipartitionDFS(int n, int[][] dislikes) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) graph.add(new ArrayList<>());
        for (int[] d : dislikes) {
            graph.get(d[0]).add(d[1]);
            graph.get(d[1]).add(d[0]);
        }

        int[] color = new int[n + 1];
        Arrays.fill(color, -1);

        for (int start = 1; start <= n; start++) {
            if (color[start] == -1) {
                color[start] = 0;
                if (!colorDFS(graph, start, color)) return false;
            }
        }
        return true;
    }

    private boolean colorDFS(List<List<Integer>> graph, int node, int[] color) {
        for (int neighbor : graph.get(node)) {
            if (color[neighbor] == -1) {
                color[neighbor] = 1 - color[node];
                if (!colorDFS(graph, neighbor, color)) return false;
            } else if (color[neighbor] == color[node]) {
                return false;
            }
        }
        return true;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P886PossibleBipartition sol = new P886PossibleBipartition();

        int[][] dislikes1 = {{1, 2}, {1, 3}, {2, 4}};
        System.out.println(sol.possibleBipartitionBruteForce(4, dislikes1)); // true
        System.out.println(sol.possibleBipartitionBFS(4, dislikes1));        // true
        System.out.println(sol.possibleBipartitionDFS(4, dislikes1));        // true

        int[][] dislikes2 = {{1, 2}, {1, 3}, {2, 3}}; // triangle -> odd cycle
        System.out.println(sol.possibleBipartitionBruteForce(3, dislikes2)); // false
        System.out.println(sol.possibleBipartitionBFS(3, dislikes2));        // false
        System.out.println(sol.possibleBipartitionDFS(3, dislikes2));        // false

        int[][] dislikes3 = {{1, 2}, {2, 3}, {3, 4}, {4, 5}, {5, 1}}; // 5-cycle, odd
        System.out.println(sol.possibleBipartitionBFS(5, dislikes3)); // false

        int[][] dislikes4 = {}; // no dislikes at all -> trivially bipartitionable
        System.out.println(sol.possibleBipartitionBFS(5, dislikes4)); // true

        // disconnected components: {1-2} bipartite pair, and isolated 3,4,5
        int[][] dislikes5 = {{1, 2}};
        System.out.println(sol.possibleBipartitionBFS(5, dislikes5)); // true
    }
}
