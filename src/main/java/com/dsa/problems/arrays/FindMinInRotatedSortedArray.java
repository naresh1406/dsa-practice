package com.dsa.problems.arrays;

/**
 * ============================================================
 *  LC #153 — Find Minimum in Rotated Sorted Array   [MEDIUM]
 * ============================================================
 * Find the minimum of a rotated sorted array (no duplicates).
 *
 * Example: [3,4,5,1,2] → 1  |  [4,5,6,7,0,1,2] → 0
 * ============================================================
 */
public class FindMinInRotatedSortedArray {

    // ── Approach 1: Brute Force — Linear Scan ────────────────────────
    // Time: O(n)  |  Space: O(1)
    public int findMinBrute(int[] nums) {
        int min = nums[0];
        for (int n : nums) min = Math.min(min, n);
        return min;
    }

    // ── Approach 2: Optimal — Binary Search ──────────────────────────
    // The minimum lies in the UNSORTED half.
    // If nums[mid] > nums[right] → min is in right half; else left half.
    // Time: O(log n)  |  Space: O(1)
    public int findMin(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) left  = mid + 1; // min in right
            else                         right = mid;      // min in left (mid could be it)
        }
        return nums[left];
    }
}
