package com.dsa.companies.binance;

import java.util.*;

/**
 * ============================================================
 *  LC #787 — Cheapest Flights Within K Stops              [MEDIUM]
 * ============================================================
 * There are n cities connected by flights[i] = [from, to, price].
 * Given src, dst, and k, return the cheapest price to travel from
 * src to dst with at most k stops (i.e. at most k+1 edges). Return
 * -1 if no such route exists.
 *
 * Example:
 *  Input : n=4, flights=[[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]],
 *          src=0, dst=3, k=1
 *  Output: 700   (0 -> 1 -> 3, exactly 1 stop)
 *
 * Constraints:
 *  1 <= n <= 100, 0 <= k <= n-1, 0 <= price <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: This is shortest-path with an EDGE-COUNT BUDGET, which
 * is exactly what Bellman-Ford is built for — Bellman-Ford relaxes
 * all edges in "rounds", and after exactly i rounds, dist[v] is the
 * cheapest cost to reach v using AT MOST i edges. So running it for
 * k+1 rounds gives the answer directly.
 *
 * WHY PLAIN DIJKSTRA FAILS HERE:
 *   Dijkstra greedily finalizes the shortest distance to a node the
 *   FIRST time it's popped from the priority queue, on the
 *   assumption that once popped, no other path can ever beat it.
 *   That assumption is only valid when there's no constraint other
 *   than total cost. Here, the cheapest path to an intermediate city
 *   might use MORE stops than our budget allows, while a slightly
 *   more expensive path uses fewer stops and is the only one that
 *   respects k. If Dijkstra finalizes the (cheap, too-many-stops)
 *   path first, it will never reconsider that node, and may report
 *   "no route" or the wrong price. Fix: track state as
 *   (node, stopsUsedSoFar) instead of just (node) — see Approach 3.
 *
 * BELLMAN-FORD TRICK (the critical detail): when relaxing edges for
 * round i, you MUST read distances from the PREVIOUS round's
 * snapshot, not values already updated in the CURRENT round. If you
 * update `dist` in place and immediately reuse it within the same
 * round, you can chain multiple edges together in one round and
 * silently exceed the stop budget.
 * ============================================================
 */
public class P787CheapestFlightsWithinKStops {

    // ── APPROACH 1: Brute Force DFS/Backtracking ──────────────────────
    // Time : O(V^K) worst case (exponential)  |  Space: O(V) recursion depth
    // Explore every path with at most k+1 edges, track the minimum cost.
    // Correct, but explodes combinatorially on larger graphs.
    public int findCheapestPriceBruteForce(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer, List<int[]>> graph = new HashMap<>();
        for (int[] f : flights) graph.computeIfAbsent(f[0], x -> new ArrayList<>()).add(new int[]{f[1], f[2]});

        int[] best = {Integer.MAX_VALUE};
        dfs(graph, src, dst, k + 1, 0, best);
        return best[0] == Integer.MAX_VALUE ? -1 : best[0];
    }

    private void dfs(Map<Integer, List<int[]>> graph, int curr, int dst, int edgesLeft, int costSoFar, int[] best) {
        if (curr == dst) { best[0] = Math.min(best[0], costSoFar); return; }
        if (edgesLeft == 0) return;
        for (int[] edge : graph.getOrDefault(curr, Collections.emptyList())) {
            int next = edge[0], price = edge[1];
            if (costSoFar + price >= best[0]) continue; // prune: can't possibly improve
            dfs(graph, next, dst, edgesLeft - 1, costSoFar + price, best);
        }
    }

    // ── APPROACH 2: Bellman-Ford relaxed exactly k+1 times — optimal ─
    // Time : O(K*E)  |  Space: O(V)
    // TRICK: relax from a SNAPSHOT of last round's distances so a single
    // round can never chain more than 1 new edge per node.
    public int findCheapestPriceBellmanFord(int n, int[][] flights, int src, int dst, int k) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for (int round = 0; round <= k; round++) {
            int[] prev = dist.clone(); // snapshot — read-only for this round
            for (int[] f : flights) {
                int from = f[0], to = f[1], price = f[2];
                if (prev[from] != Integer.MAX_VALUE && prev[from] + price < dist[to]) {
                    dist[to] = prev[from] + price;
                }
            }
        }

        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }

    // ── APPROACH 3: Dijkstra with state (node, stopsUsed) ─────────────
    // Time : O(E*K*log(V*K))  |  Space: O(V*K)
    // TRICK: push (cost, node, stopsUsed) into the min-heap ordered by
    // cost. Unlike plain Dijkstra, we DON'T mark a node permanently
    // visited on first pop — we only skip a (node, stops) PAIR we've
    // already beaten, since the same node with fewer/more stops used
    // is a genuinely different state that might still be worth exploring.
    public int findCheapestPriceDijkstra(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer, List<int[]>> graph = new HashMap<>();
        for (int[] f : flights) graph.computeIfAbsent(f[0], x -> new ArrayList<>()).add(new int[]{f[1], f[2]});

        // [cost, node, stopsUsed]
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, src, 0});
        int[] minStopsToReach = new int[n]; // best (fewest) stops seen for a given node at its best-known cost path
        Arrays.fill(minStopsToReach, Integer.MAX_VALUE);

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int cost = curr[0], node = curr[1], stops = curr[2];
            if (node == dst) return cost;
            if (stops > k || stops >= minStopsToReach[node]) continue; // can't improve via this state
            minStopsToReach[node] = stops;

            for (int[] edge : graph.getOrDefault(node, Collections.emptyList())) {
                pq.offer(new int[]{cost + edge[1], edge[0], stops + 1});
            }
        }
        return -1;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P787CheapestFlightsWithinKStops sol = new P787CheapestFlightsWithinKStops();
        int[][] flights = {{0,1,100},{1,2,100},{2,0,100},{1,3,600},{2,3,200}};

        System.out.println(sol.findCheapestPriceBruteForce(4, flights, 0, 3, 1));   // 700
        System.out.println(sol.findCheapestPriceBellmanFord(4, flights, 0, 3, 1));  // 700
        System.out.println(sol.findCheapestPriceDijkstra(4, flights, 0, 3, 1));     // 700

        System.out.println(sol.findCheapestPriceBellmanFord(4, flights, 0, 3, 0));  // -1 (no direct edge 0->3)

        int[][] flights2 = {{0,1,100},{1,2,100},{0,2,500}};
        System.out.println(sol.findCheapestPriceBellmanFord(3, flights2, 0, 2, 1)); // 200 (0->1->2, exactly 1 stop)
        System.out.println(sol.findCheapestPriceBellmanFord(3, flights2, 0, 2, 0)); // 500 (direct only)
    }
}
