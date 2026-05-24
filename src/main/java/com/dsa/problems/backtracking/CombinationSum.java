package com.dsa.problems.backtracking;

import java.util.*;

/**
 * ============================================================
 *  LC #39 — Combination Sum                         [MEDIUM]
 * ============================================================
 * Given candidates (distinct), find all unique combinations that sum to target.
 * The same number may be used unlimited times.
 *
 * Example: candidates=[2,3,6,7], target=7 → [[2,2,3],[7]]
 * ============================================================
 */
public class CombinationSum {

    // ── Approach 1: Brute Force — Generate all subsets ───────────────
    // Generate every combination (with repetition) — exponential.
    // Not feasible; skip to Approach 2.

    // ── Approach 2: Optimal — Backtracking ───────────────────────────
    // At each step: include candidates[i] (can reuse) or move on.
    // Prune: if remaining < 0, backtrack.
    // Time: O(2^(target/min_candidate))  |  Space: O(target/min)
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates); // sort enables early pruning
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int remaining, int start,
                           List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) { result.add(new ArrayList<>(current)); return; }
        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > remaining) break; // pruning: sorted → no point going further
            current.add(candidates[i]);
            backtrack(candidates, remaining - candidates[i], i, current, result); // i, not i+1 (reuse allowed)
            current.remove(current.size() - 1);
        }
    }
}
