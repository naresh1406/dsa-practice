package com.dsa.companies.agoda;

import java.util.Arrays;

/**
 * ============================================================
 *  LC #977 — Squares of a Sorted Array                    [EASY]
 * ============================================================
 * Given an integer array nums sorted in non-decreasing order, return
 * an array of the squares of each number sorted in non-decreasing order.
 *
 * Example:
 *  Input : nums = [-4,-1,0,3,10]
 *  Output: [0,1,9,16,100]
 *
 * Constraints:
 *  1 <= nums.length <= 10^4
 *  -10^4 <= nums[i] <= 10^4
 *  nums is sorted in non-decreasing order.
 *
 * FOLLOW-UP: O(n) time algorithm.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: The array is sorted, so the largest squares come from
 * either the leftmost (most negative) or rightmost (most positive) end.
 * Use two pointers from both ends, filling result from RIGHT to LEFT.
 *
 * TRICK: Fill result array backwards (largest first) using two pointers.
 * Compare absolute values at left and right pointers.
 * This gives O(n) time and O(n) output space (no extra space).
 * ============================================================
 */
public class P977SquaresOfSortedArray {

    // ── APPROACH 1: Sort After Squaring ───────────────────────────────
    // Time : O(n log n)  |  Space: O(n) output
    public int[] sortedSquaresBrute(int[] nums) {
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) result[i] = nums[i] * nums[i];
        Arrays.sort(result);
        return result;
    }

    // ── APPROACH 2: Optimal — Two Pointers ───────────────────────────
    // Time : O(n)  |  Space: O(n) output only
    // TRICK: Largest squares are at the ends. Fill result from right.
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int left = 0, right = n - 1, pos = n - 1;

        while (left <= right) {
            int sqLeft  = nums[left] * nums[left];
            int sqRight = nums[right] * nums[right];
            if (sqLeft > sqRight) {
                result[pos--] = sqLeft;
                left++;
            } else {
                result[pos--] = sqRight;
                right--;
            }
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P977SquaresOfSortedArray sol = new P977SquaresOfSortedArray();
        System.out.println(Arrays.toString(sol.sortedSquares(new int[]{-4,-1,0,3,10}))); // [0,1,9,16,100]
        System.out.println(Arrays.toString(sol.sortedSquares(new int[]{-7,-3,2,3,11}))); // [4,9,9,49,121]
        System.out.println(Arrays.toString(sol.sortedSquares(new int[]{-5,-3,-2,-1}))); // [1,4,9,25]
    }
}
