package com.dsa.problems.arrays;

import java.util.*;

/**
 * ============================================================
 *  LC #347 — Top K Frequent Elements               [MEDIUM]
 * ============================================================
 * Return the k most frequent elements in any order.
 *
 * Example: [1,1,1,2,2,3], k=2 → [1,2]
 * ============================================================
 */
public class TopKFrequentElements {

    // ── Approach 1: Brute Force — Sort by frequency ──────────────────
    // Count frequencies, sort entries by count descending.
    // Time: O(n log n)  |  Space: O(n)
    public int[] topKFrequentSort(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);
        return freq.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .limit(k).mapToInt(Map.Entry::getKey).toArray();
    }

    // ── Approach 2: Better — Min-Heap of size k ───────────────────────
    // Maintain a min-heap of size k; keep the top-k freq elements.
    // Time: O(n log k)  |  Space: O(n)
    public int[] topKFrequentHeap(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);
        // min-heap by frequency
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.comparingInt(freq::get));
        for (int key : freq.keySet()) {
            pq.offer(key);
            if (pq.size() > k) pq.poll();
        }
        return pq.stream().mapToInt(x -> x).toArray();
    }

    // ── Approach 3: Optimal — Bucket Sort ────────────────────────────
    // Buckets indexed by frequency (max freq = n). Collect from the end.
    // Time: O(n)  |  Space: O(n)
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);

        // buckets[i] = list of numbers with frequency i
        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new List[nums.length + 1];
        for (int key : freq.keySet()) {
            int f = freq.get(key);
            if (buckets[f] == null) buckets[f] = new ArrayList<>();
            buckets[f].add(key);
        }
        int[] result = new int[k];
        int idx = 0;
        for (int f = buckets.length - 1; f >= 0 && idx < k; f--)
            if (buckets[f] != null)
                for (int num : buckets[f])
                    if (idx < k) result[idx++] = num;
        return result;
    }
}
