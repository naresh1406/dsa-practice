package com.dsa.companies.agoda;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================
 *  LC #496 — Next Greater Element I                        [EASY]
 * ============================================================
 * nums1 is a subset of nums2. For each element in nums1, find the
 * next greater element in nums2 (to the right of that element in nums2).
 * If no greater element, return -1 for that element.
 *
 * Example:
 *  Input : nums1=[4,1,2], nums2=[1,3,4,2]
 *  Output: [-1,3,-1]
 *
 * Constraints:
 *  1 <= nums1.length <= nums2.length <= 1000
 *  0 <= nums1[i], nums2[i] <= 10^4
 *  All integers in nums2 are unique.
 *  All integers in nums1 are in nums2.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Pre-compute next greater element for ALL elements in nums2
 * using monotonic stack. Then answer queries from nums1 using a HashMap.
 *
 * TRICK: Monotonic decreasing stack processes nums2 once.
 * When current element > stack top → stack top's NGE = current element.
 * Pop all smaller elements, recording their NGE.
 *
 * PATTERN: Separate the "preprocessing" (NGE computation) from the
 * "query" phase (looking up nums1 elements).
 * ============================================================
 */
public class P496NextGreaterElementI {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // For each element in nums1, find its position in nums2, scan right.
    // Time : O(m*n)  |  Space: O(1) extra
    public int[] nextGreaterElementBrute(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = -1;
            boolean found = false;
            for (int j = 0; j < nums2.length; j++) {
                if (nums2[j] == nums1[i]) found = true;
                else if (found && nums2[j] > nums1[i]) { result[i] = nums2[j]; break; }
            }
        }
        return result;
    }

    // ── APPROACH 2: Optimal — Monotonic Stack + HashMap ───────────────
    // Time : O(m+n)  |  Space: O(n) for map and stack
    // TRICK: Pre-compute NGE for every element in nums2 using stack.
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> nge = new HashMap<>(); // element → its NGE
        Deque<Integer> stack = new ArrayDeque<>();    // Monotonic decreasing stack

        for (int num : nums2) {
            // Pop all elements smaller than current → their NGE is num
            while (!stack.isEmpty() && stack.peek() < num) {
                nge.put(stack.pop(), num);
            }
            stack.push(num);
        }
        // Remaining elements in stack have no NGE → default to -1 in map

        // Answer queries for nums1
        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = nge.getOrDefault(nums1[i], -1);
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P496NextGreaterElementI sol = new P496NextGreaterElementI();
        System.out.println(Arrays.toString(
            sol.nextGreaterElement(new int[]{4,1,2}, new int[]{1,3,4,2}))); // [-1,3,-1]
        System.out.println(Arrays.toString(
            sol.nextGreaterElement(new int[]{2,4}, new int[]{1,2,3,4}))); // [3,-1]
    }
}
