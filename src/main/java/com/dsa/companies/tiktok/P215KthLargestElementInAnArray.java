package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #215 — Kth Largest Element in an Array               [MEDIUM]
 * ============================================================
 * Given an integer array nums and an integer k, return the kth
 * largest element in the array. Note: it is the kth largest element
 * in sorted order, not the kth distinct element.
 *
 * Example:
 *  Input : nums = [3,2,1,5,6,4], k = 2
 *  Output: 5
 *
 *  Input : nums = [3,2,3,1,2,4,5,5,6], k = 4
 *  Output: 4
 *
 * Constraints:
 *  1 <= k <= nums.length <= 10^5, -10^4 <= nums[i] <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: We don't need the array FULLY sorted — we only need to
 * know what value ends up at one specific rank. Full sort does more
 * work than necessary (O(n log n)). A min-heap of size k narrows this
 * to O(n log k) by only ever tracking the k largest candidates seen
 * so far. But the truly optimal approach is Quickselect: it reuses
 * quicksort's partitioning step, but — unlike quicksort — it only
 * ever recurses into the ONE side of the partition that contains the
 * target index, throwing away the other side entirely instead of
 * sorting it. That halving (on average) of the problem per step is
 * what drives the expected time down to O(n).
 *
 * WHY RANDOM PIVOT MATTERS: if we always pick a fixed pivot (e.g. the
 * last element), an adversarial or already-sorted input can force
 * worst-case O(n^2) behavior (partition sizes of 1 and n-1 every
 * time). Picking a RANDOM pivot index each time makes worst-case
 * behavior astronomically unlikely in practice, keeping expected time
 * at O(n) regardless of input order.
 * ============================================================
 */
public class P215KthLargestElementInAnArray {

    // ── APPROACH 1: Sort Descending ─────────────────────────────────────
    // Time : O(n log n)  |  Space: O(n) for the copy (O(log n)-O(n) sort space)
    public int findKthLargestSort(int[] nums, int k) {
        int[] copy = nums.clone();
        // Boxed sort descending — simplest correct approach.
        Integer[] boxed = new Integer[copy.length];
        for (int i = 0; i < copy.length; i++) boxed[i] = copy[i];
        Arrays.sort(boxed, Collections.reverseOrder());
        return boxed[k - 1];
    }

    // ── APPROACH 2: Min-Heap of Size k ──────────────────────────────────
    // Time : O(n log k)  |  Space: O(k)
    // Keep only the k largest elements seen so far; the heap's root is
    // always the smallest of those k, i.e. the kth largest overall once
    // we've processed the whole array.
    public int findKthLargestHeap(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll(); // evict the smallest, keeping only top k
            }
        }
        return minHeap.peek();
    }

    // ── APPROACH 3: Quickselect — optimal (expected O(n)) ───────────────
    // Time : O(n) average, O(n^2) worst case  |  Space: O(1) extra (in-place)
    // TRICK: quickselect only resolves ONE side of each partition —
    // whichever side contains the target rank — unlike quicksort, which
    // must fully sort both sides. Random pivot avoids adversarial O(n^2).
    private final Random random = new Random();

    public int findKthLargestQuickselect(int[] nums, int k) {
        // The kth largest is the element at index (n - k) in ascending order.
        int targetIndex = nums.length - k;
        int lo = 0, hi = nums.length - 1;

        while (lo < hi) {
            int pivotIndex = partition(nums, lo, hi);
            if (pivotIndex == targetIndex) {
                return nums[pivotIndex];
            } else if (pivotIndex < targetIndex) {
                lo = pivotIndex + 1; // target is in the right side only
            } else {
                hi = pivotIndex - 1; // target is in the left side only
            }
        }
        return nums[lo];
    }

    // Lomuto partition scheme with a randomly chosen pivot swapped to the end.
    private int partition(int[] nums, int lo, int hi) {
        int randomIndex = lo + random.nextInt(hi - lo + 1);
        swap(nums, randomIndex, hi); // move random pivot to the end
        int pivot = nums[hi];

        int storeIndex = lo;
        for (int i = lo; i < hi; i++) {
            if (nums[i] < pivot) {
                swap(nums, i, storeIndex);
                storeIndex++;
            }
        }
        swap(nums, storeIndex, hi); // place pivot in its final sorted position
        return storeIndex;
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P215KthLargestElementInAnArray sol = new P215KthLargestElementInAnArray();

        System.out.println(sol.findKthLargestSort(new int[]{3, 2, 1, 5, 6, 4}, 2));       // 5
        System.out.println(sol.findKthLargestHeap(new int[]{3, 2, 1, 5, 6, 4}, 2));        // 5
        System.out.println(sol.findKthLargestQuickselect(new int[]{3, 2, 1, 5, 6, 4}, 2)); // 5

        int[] nums2 = {3, 2, 3, 1, 2, 4, 5, 5, 6};
        System.out.println(sol.findKthLargestSort(nums2.clone(), 4));         // 4
        System.out.println(sol.findKthLargestHeap(nums2.clone(), 4));         // 4
        System.out.println(sol.findKthLargestQuickselect(nums2.clone(), 4));  // 4

        System.out.println(sol.findKthLargestQuickselect(new int[]{1}, 1)); // 1
        System.out.println(sol.findKthLargestQuickselect(new int[]{2, 1}, 1)); // 2
        System.out.println(sol.findKthLargestQuickselect(new int[]{2, 1}, 2)); // 1
    }
}
