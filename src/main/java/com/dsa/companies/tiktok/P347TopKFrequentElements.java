package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #347 — Top K Frequent Elements                       [MEDIUM]
 * ============================================================
 * Given an integer array nums and an integer k, return the k most
 * frequent elements. The answer may be returned in any order.
 *
 * Example:
 *  Input : nums = [1,1,1,2,2,3], k = 2
 *  Output: [1,2]
 *
 *  Input : nums = [1], k = 1
 *  Output: [1]
 *
 * Constraints:
 *  1 <= nums.length <= 10^5, k is in range [1, number of distinct
 *  elements], the answer is guaranteed to be unique.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Frequencies are just counts, and every count is bounded
 * between 1 and n (the array length) — they can NEVER exceed n. That
 * bounded range means we can use frequency directly as an ARRAY INDEX
 * (bucket sort) instead of paying for a comparison-based sort or a
 * heap. Concretely: build buckets[0..n], where buckets[f] is the list
 * of all distinct elements that occur exactly f times. Then scan the
 * buckets from f = n down to f = 1, collecting elements until we have
 * k of them. This sidesteps comparison sort's O(n log n) lower bound
 * entirely, since we never compare two frequencies against each other
 * — we just place each element straight into its bucket.
 *
 * WHY THE HEAP APPROACH IS ONLY "PRETTY GOOD": a min-heap of size k
 * gets us to O(n log k), an improvement over full sort's O(n log n),
 * but it's still paying a logarithmic factor for comparisons the
 * bucket-sort approach avoids entirely by exploiting the bounded
 * frequency range.
 * ============================================================
 */
public class P347TopKFrequentElements {

    // ── APPROACH 1: HashMap Count + Sort by Frequency ──────────────────
    // Time : O(n log n)  |  Space: O(n)
    public int[] topKFrequentSort(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) freq.merge(num, 1, Integer::sum);

        List<Integer> distinct = new ArrayList<>(freq.keySet());
        distinct.sort((a, b) -> freq.get(b) - freq.get(a)); // descending by frequency

        int[] result = new int[k];
        for (int i = 0; i < k; i++) result[i] = distinct.get(i);
        return result;
    }

    // ── APPROACH 2: Min-Heap of Size k by Frequency ─────────────────────
    // Time : O(n log k)  |  Space: O(n)
    // Keep only the k most frequent candidates seen so far; the heap
    // root is always the least-frequent of the current top-k set.
    public int[] topKFrequentHeap(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) freq.merge(num, 1, Integer::sum);

        PriorityQueue<Map.Entry<Integer, Integer>> minHeap =
                new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());

        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > k) {
                minHeap.poll(); // evict the least frequent, keeping top k
            }
        }

        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            result[i] = minHeap.poll().getKey();
        }
        return result;
    }

    // ── APPROACH 3: Bucket Sort by Frequency — optimal ──────────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: frequency is bounded by array length n, so it can be used
    // directly as an array index instead of a comparison sort/heap key.
    public int[] topKFrequentBucket(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) freq.merge(num, 1, Integer::sum);

        // buckets[f] = all distinct elements that occur exactly f times.
        List<List<Integer>> buckets = new ArrayList<>(Collections.nCopies(nums.length + 1, null));
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int f = entry.getValue();
            if (buckets.get(f) == null) buckets.set(f, new ArrayList<>());
            buckets.get(f).add(entry.getKey());
        }

        int[] result = new int[k];
        int idx = 0;
        for (int f = nums.length; f >= 1 && idx < k; f--) {
            List<Integer> bucket = buckets.get(f);
            if (bucket == null) continue;
            for (int num : bucket) {
                if (idx == k) break;
                result[idx++] = num;
            }
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P347TopKFrequentElements sol = new P347TopKFrequentElements();

        int[] nums1 = {1, 1, 1, 2, 2, 3};
        System.out.println(Arrays.toString(sortedCopy(sol.topKFrequentSort(nums1, 2))));   // [1, 2]
        System.out.println(Arrays.toString(sortedCopy(sol.topKFrequentHeap(nums1, 2))));   // [1, 2]
        System.out.println(Arrays.toString(sortedCopy(sol.topKFrequentBucket(nums1, 2)))); // [1, 2]

        int[] nums2 = {1};
        System.out.println(Arrays.toString(sol.topKFrequentBucket(nums2, 1))); // [1]

        int[] nums3 = {4, 1, -1, 2, -1, 2, 3};
        System.out.println(Arrays.toString(sortedCopy(sol.topKFrequentBucket(nums3, 2)))); // [-1, 2]
    }

    private static int[] sortedCopy(int[] arr) {
        int[] copy = arr.clone();
        Arrays.sort(copy);
        return copy;
    }
}
