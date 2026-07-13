package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #34 — Find First and Last Position of Element in
 *           Sorted Array                                 [MEDIUM]
 * ============================================================
 * Given an array of integers nums sorted in ascending order, find the
 * starting and ending position of a given target value. If target is
 * not found in the array, return [-1, -1]. Must run in O(log n).
 *
 * Example:
 *  Input : nums = [5,7,7,8,8,10], target = 8
 *  Output: [3,4]
 *
 *  Input : nums = [5,7,7,8,8,10], target = 6
 *  Output: [-1,-1]
 *
 * Constraints:
 *  0 <= nums.length <= 10^5, array sorted ascending (non-strictly),
 *  -10^9 <= nums[i], target <= 10^9
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: A single binary search can only find *a* match, not
 * necessarily the leftmost or rightmost one, when duplicates exist.
 * The trick is to run TWO separately-biased binary searches:
 *   - "Find leftmost": when nums[mid] == target, don't stop — keep
 *     searching the LEFT half (hi = mid - 1) to see if an earlier
 *     occurrence exists, while remembering mid as the best candidate.
 *   - "Find rightmost": symmetric — when nums[mid] == target, keep
 *     searching the RIGHT half (lo = mid + 1) to push the candidate
 *     as far right as possible.
 * Because the bias is applied consistently every time we hit a match,
 * the search deterministically converges on the true boundary instead
 * of stopping at an arbitrary occurrence. Both searches are O(log n),
 * so the combined algorithm is still O(log n).
 *
 * WHY BRUTE FORCE FALLS SHORT: a linear scan finds the boundaries
 * trivially in O(n), but the problem explicitly demands O(log n),
 * which only binary search (used twice, with different bias) achieves.
 * ============================================================
 */
public class P34FindFirstAndLastPositionOfElementInSortedArray {

    // ── APPROACH 1: Brute Force Linear Scan ────────────────────────────
    // Time : O(n)  |  Space: O(1)
    // Scan once, tracking the first and last index where target occurs.
    public int[] searchRangeBruteForce(int[] nums, int target) {
        int first = -1, last = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                if (first == -1) first = i;
                last = i;
            }
        }
        return new int[]{first, last};
    }

    // ── APPROACH 2: Two Biased Binary Searches — optimal ───────────────
    // Time : O(log n)  |  Space: O(1)
    // TRICK: on a match, keep pushing the search boundary in a fixed
    // direction (left for first-occurrence, right for last-occurrence)
    // instead of stopping, so it converges exactly on the true edge.
    public int[] searchRange(int[] nums, int target) {
        int first = findBound(nums, target, true);
        if (first == -1) return new int[]{-1, -1}; // not present at all
        int last = findBound(nums, target, false);
        return new int[]{first, last};
    }

    private int findBound(int[] nums, int target, boolean findLeftmost) {
        int lo = 0, hi = nums.length - 1;
        int result = -1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) {
                result = mid; // record candidate, but keep searching
                if (findLeftmost) {
                    hi = mid - 1; // bias left: look for an earlier match
                } else {
                    lo = mid + 1; // bias right: look for a later match
                }
            } else if (nums[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P34FindFirstAndLastPositionOfElementInSortedArray sol =
                new P34FindFirstAndLastPositionOfElementInSortedArray();

        int[] nums1 = {5, 7, 7, 8, 8, 10};
        System.out.println(Arrays.toString(sol.searchRangeBruteForce(nums1, 8))); // [3, 4]
        System.out.println(Arrays.toString(sol.searchRange(nums1, 8)));            // [3, 4]

        System.out.println(Arrays.toString(sol.searchRange(nums1, 6))); // [-1, -1]

        int[] nums2 = {};
        System.out.println(Arrays.toString(sol.searchRange(nums2, 0))); // [-1, -1]

        int[] nums3 = {1};
        System.out.println(Arrays.toString(sol.searchRange(nums3, 1))); // [0, 0]

        int[] nums4 = {2, 2, 2, 2, 2};
        System.out.println(Arrays.toString(sol.searchRange(nums4, 2))); // [0, 4]
    }
}
