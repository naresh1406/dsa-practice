package com.dsa.problems.backtracking;

import java.util.*;

/**
 * ============================================================
 *  LC #78 — Subsets                                 [MEDIUM]
 * ============================================================
 * Given an integer array nums of unique elements,
 * return all possible subsets (the power set).
 * The solution set must not contain duplicate subsets.
 *
 * Example:
 *  Input : [1, 2, 3]
 *  Output: [[], [1], [2], [3], [1,2], [1,3], [2,3], [1,2,3]]
 *
 * Approach: Backtracking  →  O(2^n) time | O(n) space
 *  At each step, decide to INCLUDE or EXCLUDE nums[i].
 *  Start with empty subset, explore all choices recursively.
 *
 *  Decision tree:
 *       []
 *      /   \
 *    [1]    []
 *   /  \   /  \
 * [1,2][1][2] []  ... and so on
 * ============================================================
 */
public class Subsets {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start,
                           List<Integer> current,
                           List<List<Integer>> result) {
        // Every state (not just leaves) is a valid subset
        result.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);          // choose nums[i]
            backtrack(nums, i + 1, current, result);
            current.remove(current.size() - 1);  // un-choose (backtrack)
        }
    }
}
