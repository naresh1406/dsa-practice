package com.dsa.problems.backtracking;

import java.util.*;

/**
 * ============================================================
 *  LC #46 — Permutations                            [MEDIUM]
 * ============================================================
 * Given an array nums of distinct integers, return all
 * possible permutations in any order.
 *
 * Example:
 *  Input : [1, 2, 3]
 *  Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
 *
 * Approach: Backtracking  →  O(n! × n) time | O(n) space
 *  At each position, try placing each unused number.
 *  Use a boolean[] used array to track which numbers are in use.
 * ============================================================
 */
public class Permutations {

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(nums, used, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, boolean[] used,
                           List<Integer> current,
                           List<List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;

            used[i] = true;
            current.add(nums[i]);
            backtrack(nums, used, current, result);
            current.remove(current.size() - 1);  // backtrack
            used[i] = false;
        }
    }
}
