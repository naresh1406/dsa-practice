package com.dsa.problems.arrays;

/**
 * ============================================================
 *  LC #33 — Search in Rotated Sorted Array          [MEDIUM]
 * ============================================================
 * Search target in a rotated sorted array. Return index or -1.
 *
 * Example: [4,5,6,7,0,1,2], target=0 → 4
 * ============================================================
 */
public class SearchInRotatedSortedArray {

    // ── Approach 1: Brute Force — Linear Scan ────────────────────────
    // Time: O(n)  |  Space: O(1)
    public int searchBrute(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++)
            if (nums[i] == target) return i;
        return -1;
    }

    // ── Approach 2: Optimal — Modified Binary Search ─────────────────
    // At least one half is always sorted. Determine which half target is in.
    // Time: O(log n)  |  Space: O(1)
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;

            // Left half is sorted
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) right = mid - 1;
                else left = mid + 1;
            } else {
                // Right half is sorted
                if (nums[mid] < target && target <= nums[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        return -1;
    }
}
