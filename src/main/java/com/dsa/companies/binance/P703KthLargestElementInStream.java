package com.dsa.companies.binance;

import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/**
 * ============================================================
 *  LC #703 — Kth Largest Element in a Stream                [EASY]
 * ============================================================
 * Design a class to find the kth largest element in a stream. Note that
 * it is the kth largest element in the sorted order, not the kth distinct
 * element. Implement KthLargest:
 *  - KthLargest(int k, int[] nums) initializes with the integer k and the
 *    stream of integers nums.
 *  - int add(int val) appends val to the stream and returns the element
 *    representing the kth largest element in the stream.
 *
 * Example:
 *  Input : k=3, nums=[4,5,8,2], then add(3), add(5), add(10), add(9), add(4)
 *  Output: 4, 5, 5, 8, 8
 *
 * Constraints:
 *  0 <= nums.length <= 10^4
 *  1 <= k <= nums.length + 1
 *  -10^4 <= nums[i] <= 10^4
 *  -10^4 <= val <= 10^4
 *  At least k elements will exist in the stream when add() is called.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: You never need to know the full sorted order of the stream —
 * you only ever need the kth largest value. That means you only need to
 * remember the k LARGEST values seen so far; everything smaller than the
 * smallest of those k values is irrelevant forever (a smaller value can
 * never become the kth largest while those k bigger values still exist).
 *
 * TRICK: Keep a MIN-heap of size k. The heap's root (the smallest of the
 * k largest values) is exactly the kth largest element overall. When a
 * new value arrives:
 *   - push it,
 *   - if the heap now has more than k elements, pop the smallest.
 * The root is always the answer in O(log k) per add, instead of resorting
 * everything in O(n log n).
 *
 * FOLLOW-UP: "what if the stream is distributed across 10 servers?"
 * No single machine sees the whole stream, so no single min-heap can hold
 * the true global top-k while staying current. The fix is a two-level
 * (hierarchical) heap:
 *   1. Each server keeps its OWN local top-k min-heap over the values it
 *      personally observes — exactly approach 2, applied locally.
 *   2. Periodically (or on query), every server reports its local top-k
 *      candidates to a coordinator.
 *   3. The coordinator merges all reported candidates (at most 10*k of
 *      them) into one global min-heap of size k.
 * This is correct because the true global top-k must be a SUBSET of the
 * union of every server's local top-k — a value can only be in the global
 * top-k if it would also be in the top-k of whichever single server saw
 * it. So no candidate is ever wrongly discarded. Cost: O(10k log k) at
 * merge time instead of resorting the entire distributed dataset.
 * ============================================================
 */
public class P703KthLargestElementInStream {

    // ── APPROACH 1: Brute Force — resort on every add ─────────────────
    // Time : O(n log n) per add()  |  Space: O(n)
    // Keep every value ever seen; sort the whole list each time and read
    // off index (size - k). Correct, but wasteful: we re-sort values we
    // already knew the relative order of on the previous call.
    static class KthLargestBruteForce {
        private final List<Integer> nums;
        private final int k;

        public KthLargestBruteForce(int k, int[] initial) {
            this.k = k;
            this.nums = new java.util.ArrayList<>();
            for (int n : initial) nums.add(n);
        }

        public int add(int val) {
            nums.add(val);
            Collections.sort(nums);
            return nums.get(nums.size() - k);
        }
    }

    // ── APPROACH 2: Optimal — min-heap of size k ───────────────────────
    // Time : O(log k) per add()  |  Space: O(k)
    // TRICK: the heap only ever needs to remember the k largest values;
    // its root is always the kth largest by construction.
    static class KthLargestOptimal {
        private final PriorityQueue<Integer> minHeap;
        private final int k;

        public KthLargestOptimal(int k, int[] initial) {
            this.k = k;
            this.minHeap = new PriorityQueue<>();
            for (int n : initial) add(n);
        }

        public int add(int val) {
            minHeap.offer(val);
            if (minHeap.size() > k) minHeap.poll();
            return minHeap.peek();
        }
    }

    // ── FOLLOW-UP: distributed across N servers ────────────────────────
    // Time : O(N*k log k) to merge  |  Space: O(N*k)
    // Each int[] in perServerTopK is one server's local top-k list (each
    // server must report min(k, itemsItHasSeen) candidates — under-
    // reporting can silently drop a true global top-k member).
    public static int kthLargestDistributed(List<int[]> perServerTopK, int k) {
        PriorityQueue<Integer> globalMinHeap = new PriorityQueue<>();
        for (int[] serverTopK : perServerTopK) {
            for (int val : serverTopK) {
                globalMinHeap.offer(val);
                if (globalMinHeap.size() > k) globalMinHeap.poll();
            }
        }
        return globalMinHeap.peek();
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        KthLargestBruteForce brute = new KthLargestBruteForce(3, new int[]{4, 5, 8, 2});
        System.out.println(brute.add(3));   // 4
        System.out.println(brute.add(5));   // 5
        System.out.println(brute.add(10));  // 5
        System.out.println(brute.add(9));   // 8
        System.out.println(brute.add(4));   // 8

        KthLargestOptimal opt = new KthLargestOptimal(3, new int[]{4, 5, 8, 2});
        System.out.println(opt.add(3));   // 4
        System.out.println(opt.add(5));   // 5
        System.out.println(opt.add(10));  // 5
        System.out.println(opt.add(9));   // 8
        System.out.println(opt.add(4));   // 8

        // 3 "servers", each reporting its local top-2; true global 2nd largest:
        List<int[]> serverReports = List.of(
                new int[]{50, 42},   // server A's local top-2
                new int[]{99, 10},   // server B's local top-2
                new int[]{7, 5}      // server C's local top-2
        );
        System.out.println(kthLargestDistributed(serverReports, 2)); // 50 (largest=99, 2nd largest=50)
    }
}
