package com.dsa.problems.heap;

import java.util.PriorityQueue;

/**
 * ============================================================
 *  LC #215 — Kth Largest Element in an Array        [MEDIUM]
 * ============================================================
 * Given an integer array nums and an integer k, return the
 * kth largest element in the array (not kth distinct).
 *
 * Example:
 *  nums=[3,2,1,5,6,4], k=2 → 5
 *  nums=[3,2,3,1,2,4,5,5,6], k=4 → 4
 *
 * Approach: Min-Heap of size k  →  O(n log k) time | O(k) space
 *  Maintain a min-heap of the k largest elements seen so far.
 *  When heap exceeds size k, remove the minimum.
 *  At the end, the heap's top (minimum) = kth largest.
 * ============================================================
 */
public class KthLargestElement {

    public int findKthLargest(int[] nums, int k) {
        // Min-heap: smallest element is at the top
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();  // remove the smallest → keep only top-k
            }
        }
        return minHeap.peek();  // top of min-heap = kth largest
    }
}
