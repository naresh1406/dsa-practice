package com.dsa.problems.twopointers;

import java.util.*;

/**
 * ============================================================
 *  LC #15 — 3Sum                                    [MEDIUM]
 * ============================================================
 * Return all unique triplets that sum to zero.
 *
 * Example: [-1,0,1,2,-1,-4] → [[-1,-1,2],[-1,0,1]]
 * ============================================================
 */
public class ThreeSum {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Try every triple, use a Set to deduplicate.
    // Time: O(n³)  |  Space: O(n) for the set
    public List<List<Integer>> threeSumBrute(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();
        for (int i = 0; i < nums.length; i++)
            for (int j = i + 1; j < nums.length; j++)
                for (int k = j + 1; k < nums.length; k++)
                    if (nums[i] + nums[j] + nums[k] == 0) {
                        List<Integer> t = Arrays.asList(nums[i], nums[j], nums[k]);
                        Collections.sort(t);
                        result.add(t);
                    }
        return new ArrayList<>(result);
    }

    // ── Approach 2: Better — Sort + HashSet for third element ────────
    // Fix i, fix j, look up -(nums[i]+nums[j]) in a HashSet.
    // Time: O(n²)  |  Space: O(n)
    public List<List<Integer>> threeSumHash(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> result = new HashSet<>();
        for (int i = 0; i < nums.length - 2; i++) {
            Set<Integer> seen = new HashSet<>();
            for (int j = i + 1; j < nums.length; j++) {
                int target = -(nums[i] + nums[j]);
                if (seen.contains(target)) {
                    List<Integer> t = Arrays.asList(nums[i], target, nums[j]);
                    Collections.sort(t);
                    result.add(t);
                }
                seen.add(nums[j]);
            }
        }
        return new ArrayList<>(result);
    }

    // ── Approach 3: Optimal — Sort + Two Pointers ────────────────────
    // Fix nums[i], use two pointers for the remaining pair.
    // Time: O(n²)  |  Space: O(1) extra (sort is in-place)
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue; // skip dup fixed
            if (nums[i] > 0) break;
            int left = i + 1, right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left]  == nums[left  + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    left++; right--;
                } else if (sum < 0) left++;
                else right--;
            }
        }
        return result;
    }
}
