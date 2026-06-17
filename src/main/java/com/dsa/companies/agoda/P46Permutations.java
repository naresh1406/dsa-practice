package com.dsa.companies.agoda;

import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================
 *  LC #46 — Permutations                                  [MEDIUM]
 * ============================================================
 * Given an array nums of distinct integers, return all possible permutations.
 * You can return the answer in any order.
 *
 * Example:
 *  Input : nums = [1,2,3]
 *  Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
 *
 * Constraints:
 *  1 <= nums.length <= 6
 *  -10 <= nums[i] <= 10
 *  All integers in nums are unique.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Backtracking — at each position, choose an unused element.
 * Mark as "used" before recursing, unmark after (classic backtrack pattern).
 *
 * TRICK 1 (Swap-Based): Swap nums[start] with nums[i], recurse, swap back.
 * No extra visited array needed — operates in-place. More cache-efficient.
 *
 * TRICK 2 (Insert-based): Insert the new element at every position of
 * existing permutations. Build iteratively.
 *
 * TRICK 3: Use the existing list as current path — pass index of remaining
 * elements instead of copying.
 * ============================================================
 */
public class P46Permutations {

    // ── APPROACH 1: Backtracking with visited[] ───────────────────────
    // Time : O(n * n!)  |  Space: O(n) recursion + O(n * n!) output
    public List<List<Integer>> permuteBrute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, boolean[] visited, List<Integer> curr, List<List<Integer>> result) {
        if (curr.size() == nums.length) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!visited[i]) {
                visited[i] = true;
                curr.add(nums[i]);
                backtrack(nums, visited, curr, result);
                curr.remove(curr.size() - 1);
                visited[i] = false;
            }
        }
    }

    // ── APPROACH 2: Optimal — Swap-Based Backtracking (In-Place) ─────
    // Time : O(n * n!)  |  Space: O(n) recursion depth only
    // TRICK: Swap nums[start] with nums[i] to fix element at position 'start',
    //        recurse for remaining, then swap back.
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        swapBacktrack(nums, 0, result);
        return result;
    }

    private void swapBacktrack(int[] nums, int start, List<List<Integer>> result) {
        if (start == nums.length) {
            List<Integer> perm = new ArrayList<>();
            for (int n : nums) perm.add(n);
            result.add(perm);
            return;
        }
        for (int i = start; i < nums.length; i++) {
            swap(nums, start, i);           // Choose nums[i] for position 'start'
            swapBacktrack(nums, start + 1, result);
            swap(nums, start, i);           // Restore (backtrack)
        }
    }

    // ── APPROACH 3: Iterative — Insert at Every Position ─────────────
    // Time : O(n * n!)  |  Space: O(n * n!)
    // TRICK: Start with [[]], then for each new number insert it at every
    //        position of every existing permutation.
    public List<List<Integer>> permuteIterative(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());

        for (int num : nums) {
            List<List<Integer>> newResult = new ArrayList<>();
            for (List<Integer> perm : result) {
                for (int i = 0; i <= perm.size(); i++) {
                    List<Integer> newPerm = new ArrayList<>(perm);
                    newPerm.add(i, num); // Insert at every possible position
                    newResult.add(newPerm);
                }
            }
            result = newResult;
        }
        return result;
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i]; nums[i] = nums[j]; nums[j] = tmp;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P46Permutations sol = new P46Permutations();
        System.out.println(sol.permute(new int[]{1, 2, 3})); // 6 permutations
        System.out.println(sol.permute(new int[]{0, 1}));    // [[0,1],[1,0]]
        System.out.println(sol.permute(new int[]{1}));        // [[1]]
    }
}
