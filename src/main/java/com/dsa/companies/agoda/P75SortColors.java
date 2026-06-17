package com.dsa.companies.agoda;

import java.util.Arrays;

/**
 * ============================================================
 *  LC #75 — Sort Colors                                    [MEDIUM]
 * ============================================================
 * Given array nums with n objects colored red (0), white (1), or blue (2),
 * sort them in-place so that objects of the same color are adjacent,
 * in the order red, white, and blue.
 * Must solve in ONE pass without using library sort.
 *
 * Example:
 *  Input : nums = [2,0,2,1,1,0]
 *  Output: [0,0,1,1,2,2]
 *
 * Constraints:
 *  n == nums.length
 *  1 <= n <= 300
 *  nums[i] is 0, 1, or 2.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Dutch National Flag Algorithm (E.W. Dijkstra).
 * Three pointers: lo (boundary of 0s), mid (current), hi (boundary of 2s).
 *  - nums[mid]==0 → swap with lo, advance both lo and mid
 *  - nums[mid]==1 → advance mid only
 *  - nums[mid]==2 → swap with hi, advance hi backward (NOT mid, as swapped element unprocessed)
 *
 * TRICK: Only advance mid when NOT swapping with hi, because the
 * element swapped from hi hasn't been processed yet.
 *
 * PATTERN: Dutch National Flag / Three-way partition.
 * ============================================================
 */
public class P75SortColors {

    // ── APPROACH 1: Brute Force — Count Sort ─────────────────────────
    // Time : O(n)  |  Space: O(1) — but two passes
    public void sortColorsBrute(int[] nums) {
        int count0 = 0, count1 = 0, count2 = 0;
        for (int n : nums) {
            if (n == 0) count0++;
            else if (n == 1) count1++;
            else count2++;
        }
        int i = 0;
        while (count0-- > 0) nums[i++] = 0;
        while (count1-- > 0) nums[i++] = 1;
        while (count2-- > 0) nums[i++] = 2;
    }

    // ── APPROACH 2: Optimal — Dutch National Flag (One Pass) ─────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: Three pointers (lo, mid, hi) for three-way partitioning.
    public void sortColors(int[] nums) {
        int lo = 0, mid = 0, hi = nums.length - 1;

        while (mid <= hi) {
            if (nums[mid] == 0) {
                swap(nums, lo++, mid++); // 0 goes to front; lo and mid both advance
            } else if (nums[mid] == 1) {
                mid++;                    // 1 is in right place; just advance
            } else {
                swap(nums, mid, hi--);   // 2 goes to back; only hi shrinks (mid unprocessed)
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P75SortColors sol = new P75SortColors();
        int[] a = {2, 0, 2, 1, 1, 0};
        sol.sortColors(a);
        System.out.println(Arrays.toString(a)); // [0,0,1,1,2,2]

        int[] b = {2, 0, 1};
        sol.sortColors(b);
        System.out.println(Arrays.toString(b)); // [0,1,2]
    }
}
