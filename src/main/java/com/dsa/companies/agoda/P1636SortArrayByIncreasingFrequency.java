package com.dsa.companies.agoda;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================
 *  LC #1636 — Sort Array by Increasing Frequency          [EASY]
 * ============================================================
 * Given an array nums, sort the array in increasing order based on
 * the frequency of the values. If multiple values have the same frequency,
 * sort them in decreasing order.
 *
 * Example:
 *  Input : nums = [1,1,2,2,2,3]
 *  Output: [3,1,1,2,2,2]
 *
 * Constraints:
 *  1 <= nums.length <= 100
 *  -100 <= nums[i] <= 100
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Custom comparator with two-key sort:
 *   Primary: ascending frequency
 *   Secondary: descending value (for same frequency)
 *
 * TRICK: Use a HashMap for frequency, then sort with comparator.
 * For primitives, box to Integer[] or use a counting array (since
 * values are in [-100, 100]).
 *
 * COUNTING SORT TRICK: Since values are bounded in [-100, 100],
 * use int[201] offset array for O(n) frequency counting.
 * ============================================================
 */
public class P1636SortArrayByIncreasingFrequency {

    // ── APPROACH 1: Sort with Comparator (HashMap) ────────────────────
    // Time : O(n log n)  |  Space: O(n)
    public int[] frequencySort(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);

        // Box to Integer[] for custom comparator
        Integer[] boxed = new Integer[nums.length];
        for (int i = 0; i < nums.length; i++) boxed[i] = nums[i];

        Arrays.sort(boxed, (a, b) -> {
            int fa = freq.get(a), fb = freq.get(b);
            return fa != fb ? fa - fb : b - a; // Asc freq, desc value for ties
        });

        for (int i = 0; i < nums.length; i++) nums[i] = boxed[i];
        return nums;
    }

    // ── APPROACH 2: Counting Array (Optimal for bounded values) ───────
    // Time : O(n + k log k)  |  Space: O(k) where k = value range
    // TRICK: Since -100 <= nums[i] <= 100, use array offset by 100.
    public int[] frequencySortCounting(int[] nums) {
        int[] count = new int[201]; // Index 0..200 represents value -100..100
        for (int n : nums) count[n + 100]++;

        // Sort indices by (freq asc, value desc)
        Integer[] indices = new Integer[201];
        for (int i = 0; i < 201; i++) indices[i] = i;
        Arrays.sort(indices, (a, b) -> {
            if (count[a] != count[b]) return count[a] - count[b]; // Asc freq
            return b - a; // Desc value (higher index = higher value)
        });

        int idx = 0;
        for (int i : indices) {
            int val = i - 100; // Convert back to value
            for (int c = 0; c < count[i]; c++) nums[idx++] = val;
        }
        return nums;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1636SortArrayByIncreasingFrequency sol = new P1636SortArrayByIncreasingFrequency();
        System.out.println(Arrays.toString(sol.frequencySort(new int[]{1,1,2,2,2,3})));    // [3,1,1,2,2,2]
        System.out.println(Arrays.toString(sol.frequencySort(new int[]{2,3,1,3,2})));      // [1,3,3,2,2]
        System.out.println(Arrays.toString(sol.frequencySort(new int[]{-1,1,-6,4,5,-6,1,4,1}))); // [5,-1,4,4,-6,-6,1,1,1]
    }
}
