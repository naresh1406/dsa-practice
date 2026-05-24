package com.dsa.problems.graphs;

import java.util.*;

/**
 * ============================================================
 *  LC #269 — Alien Dictionary                       [HARD]
 * ============================================================
 * Given a sorted list of alien words, determine the character order.
 * Return any valid ordering, or "" if impossible (cycle).
 *
 * Example: ["wrt","wrf","er","ett","rftt"] → "wertf"
 * ============================================================
 */
public class AlienDictionary {

    // ── Approach: Topological Sort (Kahn's BFS) ──────────────────────
    // 1. Build adjacency list from adjacent word comparisons.
    // 2. Topological sort with in-degree tracking.
    //    - If we can't process all chars → cycle → return "".
    // Time: O(C) where C = total chars in all words  |  Space: O(1) (26 chars max)
    public String alienOrder(String[] words) {
        // Build graph: only chars that appear
        Map<Character, Set<Character>> adj = new HashMap<>();
        Map<Character, Integer> inDegree = new HashMap<>();
        for (String w : words) for (char c : w.toCharArray()) {
            adj.put(c, new HashSet<>());
            inDegree.put(c, 0);
        }

        // Compare adjacent words
        for (int i = 0; i < words.length - 1; i++) {
            String w1 = words[i], w2 = words[i + 1];
            int minLen = Math.min(w1.length(), w2.length());
            // Check invalid: "abc" before "ab" → impossible
            if (w1.length() > w2.length() && w1.startsWith(w2)) return "";
            for (int j = 0; j < minLen; j++) {
                char c1 = w1.charAt(j), c2 = w2.charAt(j);
                if (c1 != c2) {
                    if (!adj.get(c1).contains(c2)) {
                        adj.get(c1).add(c2);
                        inDegree.put(c2, inDegree.get(c2) + 1);
                    }
                    break;
                }
            }
        }

        // Kahn's BFS
        Queue<Character> queue = new LinkedList<>();
        for (char c : inDegree.keySet()) if (inDegree.get(c) == 0) queue.offer(c);
        StringBuilder sb = new StringBuilder();
        while (!queue.isEmpty()) {
            char c = queue.poll(); sb.append(c);
            for (char next : adj.get(c)) {
                inDegree.put(next, inDegree.get(next) - 1);
                if (inDegree.get(next) == 0) queue.offer(next);
            }
        }
        return sb.length() == inDegree.size() ? sb.toString() : "";
    }
}
