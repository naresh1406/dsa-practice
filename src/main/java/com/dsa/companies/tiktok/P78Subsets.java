package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #78 — Subsets                                        [MEDIUM]
 * ============================================================
 * Given an integer array nums of unique elements, return all possible
 * subsets (the power set).
 *
 * Example:
 *  Input : nums = [1,2,3]
 *  Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]  (any order)
 *
 * Constraints:
 *  1 <= nums.length <= 10, all elements distinct
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: every subset is uniquely identified by an "include or
 * exclude" decision for each of the n elements — exactly n binary
 * digits, giving 2^n subsets. That single fact yields three different
 * ways to enumerate the same set: build it iteratively by doubling,
 * recurse over include/exclude decisions (backtracking), or read the
 * decisions directly off the binary digits of numbers 0..2^n-1
 * (bitmask). All three are O(2^n) — there is no way to do better,
 * since the output itself has 2^n elements.
 * ============================================================
 */
public class P78Subsets {

    // ── APPROACH 1: Iterative doubling ─────────────────────────────────
    // Time : O(n * 2^n)  |  Space: O(n * 2^n) for the output
    // For each new number, append it to every subset built so far.
    public List<List<Integer>> subsetsIterative(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());
        for (int num : nums) {
            int size = result.size();
            for (int i = 0; i < size; i++) {
                List<Integer> extended = new ArrayList<>(result.get(i));
                extended.add(num);
                result.add(extended);
            }
        }
        return result;
    }

    // ── APPROACH 2: Backtracking (include/exclude DFS) ─────────────────
    // Time : O(n * 2^n)  |  Space: O(n) recursion depth + O(n*2^n) output
    public List<List<Integer>> subsetsBacktracking(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayDeque<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int idx, Deque<Integer> path, List<List<Integer>> result) {
        if (idx == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        // exclude nums[idx]
        backtrack(nums, idx + 1, path, result);
        // include nums[idx]
        path.addLast(nums[idx]);
        backtrack(nums, idx + 1, path, result);
        path.removeLast();
    }

    // ── APPROACH 3: Bitmask enumeration — optimal, non-recursive ───────
    // Time : O(n * 2^n)  |  Space: O(n * 2^n) for the output
    // TRICK: bit i of mask set means "include nums[i]"; iterating mask
    // from 0 to 2^n-1 walks every combination of include/exclude bits.
    public List<List<Integer>> subsetsBitmask(int[] nums) {
        int n = nums.length;
        List<List<Integer>> result = new ArrayList<>();
        for (int mask = 0; mask < (1 << n); mask++) {
            List<Integer> subset = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) subset.add(nums[i]);
            }
            result.add(subset);
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P78Subsets sol = new P78Subsets();
        int[] nums = {1, 2, 3};

        System.out.println(sol.subsetsIterative(nums).size());   // 8
        System.out.println(sol.subsetsBacktracking(nums).size()); // 8
        System.out.println(sol.subsetsBitmask(nums));             // [[], [1], [2], [1,2], [3], [1,3], [2,3], [1,2,3]]
    }
}
