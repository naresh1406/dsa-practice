package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #787 — Cheapest Flights Within K Stops              [MEDIUM]
 * ============================================================
 * There are n cities connected by some flights. flights[i] =
 * [from_i, to_i, price_i] indicates a flight from city from_i to
 * city to_i with cost price_i. Given src, dst, and k, find the
 * cheapest price from src to dst with AT MOST k stops along the
 * way (i.e. at most k+1 edges/flights). If no such route exists,
 * return -1.
 *
 * Example:
 *  Input : n=3, flights=[[0,1,100],[1,2,100],[0,2,500]],
 *          src=0, dst=2, k=1
 *  Output: 200   (0 -> 1 -> 2, exactly 1 stop)
 *
 * Constraints:
 *  1 <= n <= 100, 0 <= k <= n-1, 1 <= flights.length <= (n*(n-1))/2
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: this is shortest-path with a hard cap on the number of
 * EDGES used, not just "shortest path" in the usual sense. That extra
 * constraint (at most k+1 edges) is precisely what Bellman-Ford's
 * round structure captures for free: after relaxing all edges for i
 * rounds, dist[v] holds the cheapest cost to reach v using AT MOST i
 * edges. Run exactly k+1 rounds and read off dist[dst].
 *
 * WHY PLAIN DIJKSTRA IS WRONG HERE: Dijkstra finalizes a node's
 * shortest distance the first time it's popped off the priority
 * queue, assuming no cheaper path can ever appear later. That
 * assumption silently breaks once there's a SEPARATE constraint
 * (stop count) — the globally cheapest path to some intermediate
 * city might blow the stop budget, while a pricier-but-fewer-stops
 * path is the only one that respects k, and plain Dijkstra would
 * never reconsider that city once popped. Fix: track state as
 * (node, stopsUsedSoFar), not just (node) — see Approach 3.
 *
 * BELLMAN-FORD'S CRITICAL DETAIL: within round i, relax edges using a
 * SNAPSHOT of round (i-1)'s distances, never distances already
 * updated earlier in round i. Updating `dist` in place and re-reading
 * it mid-round lets a single round silently chain 2+ edges together,
 * exceeding the stop budget without you noticing.
 * ============================================================
 */
public class P787CheapestFlightsWithinKStops {

    // ── APPROACH 1: Brute Force DFS with pruning ────────────────────────
    // Time : O(V^K) worst case (exponential)  |  Space: O(V) recursion depth
    // Explore every path using at most k+1 edges, tracking the best cost
    // found so far and pruning any partial path that already exceeds it.
    public int findCheapestPriceBruteForce(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer, List<int[]>> graph = buildGraph(flights);
        int[] best = {Integer.MAX_VALUE};
        dfsExplore(graph, src, dst, k + 1, 0, best);
        return best[0] == Integer.MAX_VALUE ? -1 : best[0];
    }

    private void dfsExplore(Map<Integer, List<int[]>> graph, int city, int dst, int edgesLeft, int costSoFar, int[] best) {
        if (city == dst) {
            best[0] = Math.min(best[0], costSoFar);
            return;
        }
        if (edgesLeft == 0) return;
        for (int[] flight : graph.getOrDefault(city, Collections.emptyList())) {
            int nextCity = flight[0], price = flight[1];
            if (costSoFar + price >= best[0]) continue; // prune: can never beat current best
            dfsExplore(graph, nextCity, dst, edgesLeft - 1, costSoFar + price, best);
        }
    }

    // ── APPROACH 2: Bellman-Ford relaxed exactly k+1 times — optimal ───
    // Time : O(K*E)  |  Space: O(V)
    // TRICK: relax from a frozen snapshot of the PREVIOUS round so each
    // round can only extend a path by exactly one more edge.
    public int findCheapestPriceBellmanFord(int n, int[][] flights, int src, int dst, int k) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for (int round = 0; round <= k; round++) {
            int[] snapshot = dist.clone(); // read-only view of last round's results
            for (int[] flight : flights) {
                int from = flight[0], to = flight[1], price = flight[2];
                if (snapshot[from] != Integer.MAX_VALUE && snapshot[from] + price < dist[to]) {
                    dist[to] = snapshot[from] + price;
                }
            }
        }

        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }

    // ── APPROACH 3: Dijkstra with state (node, stopsUsed) ───────────────
    // Time : O(E*K*log(V*K))  |  Space: O(V*K)
    // TRICK: push (cost, node, stopsUsed) into a min-heap ordered by
    // cost. Never permanently "close" a node on first pop the way plain
    // Dijkstra does — only skip a (node, stops) state once we've already
    // reached that SAME node with an equal-or-fewer number of stops,
    // since more stops at the same or worse cost can never help later.
    public int findCheapestPriceDijkstra(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer, List<int[]>> graph = buildGraph(flights);
        // heap entries: [cost, city, stopsUsed]
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        minHeap.offer(new int[]{0, src, 0});

        int[] bestStopsSeen = new int[n]; // fewest stops used to reach city so far (via heap order)
        Arrays.fill(bestStopsSeen, Integer.MAX_VALUE);

        while (!minHeap.isEmpty()) {
            int[] curr = minHeap.poll();
            int cost = curr[0], city = curr[1], stops = curr[2];
            if (city == dst) return cost;
            if (stops > k || stops >= bestStopsSeen[city]) continue;
            bestStopsSeen[city] = stops;

            for (int[] flight : graph.getOrDefault(city, Collections.emptyList())) {
                int nextCity = flight[0], price = flight[1];
                minHeap.offer(new int[]{cost + price, nextCity, stops + 1});
            }
        }
        return -1;
    }

    private Map<Integer, List<int[]>> buildGraph(int[][] flights) {
        Map<Integer, List<int[]>> graph = new HashMap<>();
        for (int[] flight : flights) {
            int from = flight[0], to = flight[1], price = flight[2];
            graph.computeIfAbsent(from, x -> new ArrayList<>()).add(new int[]{to, price});
        }
        return graph;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P787CheapestFlightsWithinKStops sol = new P787CheapestFlightsWithinKStops();

        int[][] flights1 = {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}};
        System.out.println(sol.findCheapestPriceBruteForce(3, flights1, 0, 2, 1));   // 200
        System.out.println(sol.findCheapestPriceBellmanFord(3, flights1, 0, 2, 1));  // 200
        System.out.println(sol.findCheapestPriceDijkstra(3, flights1, 0, 2, 1));     // 200

        System.out.println(sol.findCheapestPriceBellmanFord(3, flights1, 0, 2, 0));  // 500 (direct only)
        System.out.println(sol.findCheapestPriceDijkstra(3, flights1, 0, 2, 0));     // 500

        int[][] flights2 = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}};
        System.out.println(sol.findCheapestPriceBruteForce(4, flights2, 0, 3, 1));   // 700
        System.out.println(sol.findCheapestPriceBellmanFord(4, flights2, 0, 3, 1));  // 700
        System.out.println(sol.findCheapestPriceDijkstra(4, flights2, 0, 3, 1));     // 700

        System.out.println(sol.findCheapestPriceBellmanFord(4, flights2, 0, 3, 0));  // -1 (no direct edge 0->3)

        int[][] flights3 = {{0, 1, 1}, {1, 2, 1}, {2, 0, 1}};
        System.out.println(sol.findCheapestPriceBellmanFord(3, flights3, 0, 2, 5));  // 2 (0->1->2)
    }
}
