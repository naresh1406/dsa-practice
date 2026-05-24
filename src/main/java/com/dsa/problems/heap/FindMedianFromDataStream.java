package com.dsa.problems.heap;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * ============================================================
 *  LC #295 — Find Median from Data Stream           [HARD]
 * ============================================================
 * MedianFinder: addNum(int num), double findMedian()
 *
 * Example: addNum(1), addNum(2), findMedian()→1.5, addNum(3), findMedian()→2.0
 * ============================================================
 */
public class FindMedianFromDataStream {

    // ── Approach 1: Brute Force — Sorted List ────────────────────────
    // Insert into sorted list each time; find median by index.
    // addNum: O(n)  |  findMedian: O(1)  |  Space: O(n)
    public static class MedianFinderBrute {
        java.util.List<Integer> list = new java.util.ArrayList<>();
        public void addNum(int num) {
            int pos = java.util.Collections.binarySearch(list, num);
            list.add(pos < 0 ? -(pos + 1) : pos, num);
        }
        public double findMedian() {
            int n = list.size();
            return n % 2 == 0
                ? (list.get(n/2 - 1) + list.get(n/2)) / 2.0
                : list.get(n/2);
        }
    }

    // ── Approach 2: Optimal — Two Heaps ──────────────────────────────
    // maxHeap (lower half) + minHeap (upper half).
    // Always keep: |maxHeap.size() - minHeap.size()| <= 1.
    // Median = top of the larger heap, or average of both tops.
    // addNum: O(log n)  |  findMedian: O(1)  |  Space: O(n)
    public static class MedianFinder {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder()); // lower half
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // upper half

        public void addNum(int num) {
            maxHeap.offer(num);
            minHeap.offer(maxHeap.poll());  // always push to minHeap via maxHeap
            if (maxHeap.size() < minHeap.size())  // rebalance: maxHeap should be >= minHeap
                maxHeap.offer(minHeap.poll());
        }

        public double findMedian() {
            return maxHeap.size() > minHeap.size()
                ? maxHeap.peek()
                : (maxHeap.peek() + minHeap.peek()) / 2.0;
        }
    }
}
