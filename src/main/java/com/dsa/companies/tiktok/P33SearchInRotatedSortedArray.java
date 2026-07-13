package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #33 — Search in Rotated Sorted Array                [MEDIUM]
 * ============================================================
 * There is an integer array nums sorted in ascending order (with
 * distinct values). Prior to being passed to your function, nums is
 * possibly rotated at an unknown pivot index k. Given the rotated
 * array nums and an integer target, return the index of target if it
 * is in nums, or -1 if it is not.
 *
 * Example:
 *  Input : nums = [4,5,6,7,0,1,2], target = 0
 *  Output: 4
 *
 *  Input : nums = [4,5,6,7,0,1,2], target = 3
 *  Output: -1
 *
 * Constraints:
 *  1 <= nums.length <= 5000, all values distinct, array is a rotation
 *  of an ascending-sorted array, -10^4 <= nums[i], target <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: A rotated sorted array is NOT globally sorted, so plain
 * binary search doesn't directly apply — but at ANY split point mid,
 * at least ONE of the two halves [lo..mid] or [mid..hi] is still
 * perfectly ascending-sorted (the rotation "break point" can only live
 * in one of the two halves, never both). So on every iteration we:
 *   1. Figure out which half is sorted by comparing nums[lo] vs nums[mid].
 *   2. Check whether target falls within that sorted half's [low,high]
 *      range. If yes, recurse/iterate into it (plain binary search
 *      logic applies there). If no, the target — if it exists at all —
 *      MUST be in the other (still-rotated) half, so go there instead.
 * This preserves O(log n) because we always halve the search space,
 * we just pick which half using a range-containment check instead of
 * a simple less-than/greater-than compare.
 *
 * WHY BRUTE FORCE FALLS SHORT: a linear scan trivially works in O(n)
 * but throws away the fact that the array is "almost sorted" — the
 * whole point of the problem is to exploit that structure for O(log n).
 * ============================================================
 */
public class P33SearchInRotatedSortedArray {

    // ── APPROACH 1: Brute Force Linear Scan ────────────────────────────
    // Time : O(n)  |  Space: O(1)
    // Ignore the rotation structure entirely; just scan for the target.
    public int searchBruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) return i;
        }
        return -1;
    }

    // ── APPROACH 2: Modified Binary Search — optimal ───────────────────
    // Time : O(log n)  |  Space: O(1)
    // TRICK: at least one half around mid is always properly sorted;
    // use that half's range to decide which side to search next.
    public int search(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return mid;

            if (nums[lo] <= nums[mid]) {
                // Left half [lo..mid] is sorted.
                if (nums[lo] <= target && target < nums[mid]) {
                    hi = mid - 1; // target in the sorted left half
                } else {
                    lo = mid + 1; // target must be in the other half
                }
            } else {
                // Right half [mid..hi] is sorted.
                if (nums[mid] < target && target <= nums[hi]) {
                    lo = mid + 1; // target in the sorted right half
                } else {
                    hi = mid - 1; // target must be in the other half
                }
            }
        }
        return -1;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P33SearchInRotatedSortedArray sol = new P33SearchInRotatedSortedArray();

        int[] nums1 = {4, 5, 6, 7, 0, 1, 2};
        System.out.println(sol.searchBruteForce(nums1, 0)); // 4
        System.out.println(sol.search(nums1, 0));            // 4

        System.out.println(sol.searchBruteForce(nums1, 3)); // -1
        System.out.println(sol.search(nums1, 3));            // -1

        int[] nums2 = {1};
        System.out.println(sol.search(nums2, 0)); // -1
        System.out.println(sol.search(nums2, 1)); // 0

        int[] nums3 = {5, 1, 3};
        System.out.println(sol.search(nums3, 5)); // 0
        System.out.println(sol.search(nums3, 3)); // 2

        int[] nums4 = {1, 2, 3, 4, 5, 6, 7};
        System.out.println(sol.search(nums4, 7)); // 6 (no rotation)
    }
}
