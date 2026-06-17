package com.dsa.companies.agoda;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * ============================================================
 *  LC #1331 — Rank Transform of an Array                  [EASY]
 * ============================================================
 * Given an integer array arr, replace each element with its rank.
 * The rank represents how large the element is:
 *  - Rank starts at 1.
 *  - The larger the element, the larger the rank.
 *  - If two elements are equal, their rank must be the same.
 *  - Rank should be as small as possible.
 *
 * Example:
 *  Input : arr = [40,10,20,30]
 *  Output: [4,1,2,3]
 *
 * Constraints:
 *  0 <= arr.length <= 10^5
 *  -10^9 <= arr[i] <= 10^9
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Sort unique values, assign ranks 1, 2, 3, ...
 * Then map each original element to its rank.
 *
 * TRICK 1: Sort a copy, use HashMap to store value → rank.
 * Rank is assigned only for unique values (duplicates share rank).
 *
 * TRICK 2: Use TreeMap (sorted) to avoid explicit sort step.
 *
 * TRICK 3 (Most Efficient): Sort indices by value, assign rank 1..n
 * while skipping when previous value == current value.
 * ============================================================
 */
public class P1331RankTransformOfArray {

    // ── APPROACH 1: Sort + HashMap ─────────────────────────────────────
    // Time : O(n log n)  |  Space: O(n)
    public int[] arrayRankTransform(int[] arr) {
        if (arr.length == 0) return arr;

        // Sort a copy to assign ranks
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        // Assign rank to each unique value
        Map<Integer, Integer> rankMap = new HashMap<>();
        int rank = 1;
        for (int val : sorted) {
            if (!rankMap.containsKey(val)) {
                rankMap.put(val, rank++);
            }
        }

        // Replace each element with its rank
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = rankMap.get(arr[i]);
        }
        return result;
    }

    // ── APPROACH 2: Sort Indices — No Map ─────────────────────────────
    // Time : O(n log n)  |  Space: O(n)
    // TRICK: Sort indices by value, assign rank in sorted order.
    public int[] arrayRankTransformIndexSort(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) indices[i] = i;
        Arrays.sort(indices, (a, b) -> arr[a] - arr[b]);

        int rank = 0;
        for (int i = 0; i < n; i++) {
            // Increment rank only if not a duplicate value
            if (i == 0 || arr[indices[i]] != arr[indices[i - 1]]) rank++;
            result[indices[i]] = rank;
        }
        return result;
    }

    // ── APPROACH 3: TreeMap (Sorted Map) ──────────────────────────────
    // Time : O(n log n)  |  Space: O(n)
    public int[] arrayRankTransformTreeMap(int[] arr) {
        TreeMap<Integer, Integer> rankMap = new TreeMap<>();
        for (int val : arr) rankMap.put(val, 0); // Keys auto-sorted

        int rank = 1;
        for (int key : rankMap.keySet()) rankMap.put(key, rank++);

        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) result[i] = rankMap.get(arr[i]);
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1331RankTransformOfArray sol = new P1331RankTransformOfArray();
        System.out.println(Arrays.toString(sol.arrayRankTransform(new int[]{40,10,20,30}))); // [4,1,2,3]
        System.out.println(Arrays.toString(sol.arrayRankTransform(new int[]{100,100,100}))); // [1,1,1]
        System.out.println(Arrays.toString(sol.arrayRankTransform(new int[]{37,12,28,9,100,56,80,5,12}))); // [5,3,4,2,8,6,7,1,3]
    }
}
