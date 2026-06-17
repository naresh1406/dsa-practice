package com.dsa.companies.binance;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * ============================================================
 *  LC #15 — 3Sum                                          [MEDIUM]
 *  (extended below to LC #18 — 4Sum)
 * ============================================================
 * Given an integer array nums, return all the triplets
 * [nums[i], nums[j], nums[k]] such that i != j, j != k, i != k, and
 * nums[i] + nums[j] + nums[k] == 0. The result must not contain
 * duplicate triplets.
 *
 * Example:
 *  Input : nums = [-1,0,1,2,-1,-4]
 *  Output: [[-1,-1,2],[-1,0,1]]
 *
 * Constraints:
 *  3 <= nums.length <= 3000
 *  -10^5 <= nums[i] <= 10^5
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: 3Sum reduces to "Two Sum" once one element is fixed:
 * for a fixed nums[i], we need two OTHER numbers that sum to -nums[i].
 *
 * TRICK: Sort the array first. With it sorted, "find two numbers that
 * sum to a target" can be solved in O(n) with two pointers (low/high)
 * instead of O(n) extra space with a hash set — and sorting also makes
 * duplicate-skipping trivial (equal values sit next to each other).
 *
 * DEDUPING: after picking i, skip over repeated values of nums[i]; once
 * inside the two-pointer scan, after a valid match, skip repeated
 * values at both low and high before continuing.
 *
 * GENERALIZATION (4Sum, LC 18): fix TWO elements with nested loops
 * (each with duplicate-skipping) and two-pointer scan the remaining
 * two — this is the same pattern recursively: a "k-Sum" problem is
 * solved by fixing elements one at a time until exactly 2 remain, at
 * which point you fall back to the two-pointer base case. The number
 * of fixed loops is (k - 2).
 * ============================================================
 */
public class P15ThreeSum {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Try every triplet, dedupe with a Set of sorted-triplet lists.
    // Time : O(n^3)  |  Space: O(n) for the dedup set (ignoring output)
    public List<List<Integer>> threeSumBrute(int[] nums) {
        Set<List<Integer>> seen = new HashSet<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (nums[i] + nums[j] + nums[k] == 0) {
                        List<Integer> triplet = Arrays.asList(nums[i], nums[j], nums[k]);
                        triplet = new ArrayList<>(triplet);
                        triplet.sort(null);
                        seen.add(triplet);
                    }
                }
            }
        }
        return new ArrayList<>(seen);
    }

    // ── APPROACH 2: Optimal — Sort + Two Pointers ─────────────────────
    // Time : O(n^2)  |  Space: O(1) extra (excluding sort & output)
    // TRICK: fix nums[i], two-pointer scan the rest for a pair summing
    // to -nums[i]; skip duplicate values to avoid duplicate triplets.
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue; // skip duplicate "first" element

            int low = i + 1, high = n - 1;
            int target = -nums[i];

            while (low < high) {
                int sum = nums[low] + nums[high];
                if (sum == target) {
                    result.add(Arrays.asList(nums[i], nums[low], nums[high]));
                    low++;
                    high--;
                    while (low < high && nums[low] == nums[low - 1]) low++;   // skip dup
                    while (low < high && nums[high] == nums[high + 1]) high--; // skip dup
                } else if (sum < target) {
                    low++;
                } else {
                    high--;
                }
            }
        }
        return result;
    }

    // ── EXTENSION: 4Sum (LC 18) ───────────────────────────────────────
    // Time : O(n^3)  |  Space: O(1) extra (excluding sort & output)
    // TRICK: generalizes 3Sum by fixing TWO elements (nested loops with
    // duplicate-skipping), then two-pointer scanning the remaining two.
    // This is the base pattern for the general recursive "k-Sum":
    // fix elements one at a time until 2 remain, then two-pointer scan.
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                long remaining = (long) target - nums[i] - nums[j];
                int low = j + 1, high = n - 1;

                while (low < high) {
                    long sum = (long) nums[low] + nums[high];
                    if (sum == remaining) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[low], nums[high]));
                        low++;
                        high--;
                        while (low < high && nums[low] == nums[low - 1]) low++;
                        while (low < high && nums[high] == nums[high + 1]) high--;
                    } else if (sum < remaining) {
                        low++;
                    } else {
                        high--;
                    }
                }
            }
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P15ThreeSum sol = new P15ThreeSum();

        System.out.println(sol.threeSumBrute(new int[]{-1, 0, 1, 2, -1, -4}));
        // expected (order may vary): [[-1, -1, 2], [-1, 0, 1]]

        System.out.println(sol.threeSum(new int[]{-1, 0, 1, 2, -1, -4}));
        // expected: [[-1, -1, 2], [-1, 0, 1]]

        System.out.println(sol.threeSum(new int[]{0, 0, 0}));
        // expected: [[0, 0, 0]]

        System.out.println(sol.fourSum(new int[]{1, 0, -1, 0, -2, 2}, 0));
        // expected (order may vary): [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]

        System.out.println(sol.fourSum(new int[]{2, 2, 2, 2, 2}, 8));
        // expected: [[2, 2, 2, 2]]
    }
}
