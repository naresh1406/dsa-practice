package com.dsa.companies.agoda;

import java.util.*;

/**
 * ============================================================
 *  LC #15 — 3Sum                                          [MEDIUM]
 * ============================================================
 * Given an integer array nums, return all triplets [nums[i], nums[j],
 * nums[k]] such that i != j != k and nums[i]+nums[j]+nums[k] == 0.
 * No duplicate triplets in result.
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
 * KEY INSIGHT: Sort the array. Fix one element, then use two-pointer
 * technique to find the other two in O(n) time.
 *
 * TRICK: After sorting, skip duplicate values for the fixed element
 * AND skip duplicates when moving pointers. This avoids using a HashSet
 * to deduplicate results.
 *
 * PATTERN: Sort + Two Pointers = O(n²) for k-sum problems.
 *
 * EARLY TERMINATION: If nums[i] > 0, all remaining are positive → break.
 * ============================================================
 */
public class P15ThreeSum {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Try all triplets with a Set to avoid duplicates.
    // Time : O(n³)  |  Space: O(n) for the set
    public List<List<Integer>> threeSumBrute(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> set = new HashSet<>();
        int n = nums.length;
        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (nums[i] + nums[j] + nums[k] == 0) {
                        set.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    }
                }
            }
        }
        return new ArrayList<>(set);
    }

    // ── APPROACH 2: Better — Sort + HashSet ──────────────────────────
    // Fix first element, use HashSet for the two-sum.
    // Time : O(n²)  |  Space: O(n)
    public List<List<Integer>> threeSumHash(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> result = new HashSet<>();
        int n = nums.length;
        for (int i = 0; i < n - 2; i++) {
            Set<Integer> seen = new HashSet<>();
            for (int j = i + 1; j < n; j++) {
                int complement = -nums[i] - nums[j];
                if (seen.contains(complement)) {
                    result.add(Arrays.asList(nums[i], complement, nums[j]));
                }
                seen.add(nums[j]);
            }
        }
        return new ArrayList<>(result);
    }

    // ── APPROACH 3: Optimal — Sort + Two Pointers ────────────────────
    // Time : O(n²)  |  Space: O(1) extra (output excluded)
    // TRICK: Skip duplicates inline — no extra set needed.
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {
            if (nums[i] > 0) break;                    // All remaining sums > 0
            if (i > 0 && nums[i] == nums[i - 1]) continue; // Skip duplicate i

            int left = i + 1, right = n - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) left++;   // Skip dup left
                    while (left < right && nums[right] == nums[right - 1]) right--; // Skip dup right
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P15ThreeSum sol = new P15ThreeSum();
        System.out.println(sol.threeSum(new int[]{-1, 0, 1, 2, -1, -4})); // [[-1,-1,2],[-1,0,1]]
        System.out.println(sol.threeSum(new int[]{0, 1, 1}));              // []
        System.out.println(sol.threeSum(new int[]{0, 0, 0}));              // [[0,0,0]]
    }
}
