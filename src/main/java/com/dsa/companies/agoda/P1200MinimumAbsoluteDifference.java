package com.dsa.companies.agoda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * ============================================================
 *  LC #1200 — Minimum Absolute Difference               [EASY]
 * ============================================================
 * Given an array of distinct integers arr, find all pairs of elements
 * with the minimum absolute difference of any two elements.
 * Return a list of pairs [a, b] such that a < b and b - a equals the
 * minimum absolute difference.
 *
 * Example:
 *  Input : arr = [4,2,1,3]
 *  Output: [[1,2],[2,3],[3,4]]
 *
 * Constraints:
 *  2 <= arr.length <= 10^5
 *  -10^6 <= arr[i] <= 10^6
 *  All integers in arr are distinct.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Minimum absolute difference between any two elements
 * always occurs between ADJACENT elements in the SORTED array.
 * Proof: if a < b < c, then |a-c| > |a-b| and |a-c| > |b-c|.
 *
 * TRICK: Sort first, then single pass to find min diff, then
 * another pass to collect all pairs = O(n log n) overall.
 * ============================================================
 */
public class P1200MinimumAbsoluteDifference {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Check every pair of elements.
    // Time : O(n²)  |  Space: O(1) extra (output excluded)
    public List<List<Integer>> minimumAbsDifferenceBrute(int[] arr) {
        int minDiff = Integer.MAX_VALUE;
        // First pass: find minimum difference
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                minDiff = Math.min(minDiff, Math.abs(arr[i] - arr[j]));
            }
        }
        // Second pass: collect all pairs with that difference
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (Math.abs(arr[i] - arr[j]) == minDiff) {
                    int a = Math.min(arr[i], arr[j]);
                    int b = Math.max(arr[i], arr[j]);
                    result.add(Arrays.asList(a, b));
                }
            }
        }
        result.sort((x, y) -> x.get(0) != y.get(0) ? x.get(0) - y.get(0) : x.get(1) - y.get(1));
        return result;
    }

    // ── APPROACH 2: Optimal — Sort + Single Scan ─────────────────────
    // Time : O(n log n)  |  Space: O(1) extra (output excluded)
    // TRICK: After sorting, min diff only exists between adjacent pairs.
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);

        // Find the minimum difference among adjacent elements
        int minDiff = Integer.MAX_VALUE;
        for (int i = 1; i < arr.length; i++) {
            minDiff = Math.min(minDiff, arr[i] - arr[i - 1]);
        }

        // Collect all adjacent pairs that match the minimum difference
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] - arr[i - 1] == minDiff) {
                result.add(Arrays.asList(arr[i - 1], arr[i]));
            }
        }
        return result; // Already sorted because arr is sorted
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1200MinimumAbsoluteDifference sol = new P1200MinimumAbsoluteDifference();
        System.out.println(sol.minimumAbsDifference(new int[]{4, 2, 1, 3}));
        // [[1,2],[2,3],[3,4]]
        System.out.println(sol.minimumAbsDifference(new int[]{1, 3, 6, 10, 15}));
        // [[1,3]]
    }
}
