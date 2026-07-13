package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #55 — Jump Game                                      [MEDIUM]
 * ============================================================
 * Given an array nums where nums[i] is the max jump length from index
 * i, return true if you can reach the last index starting from index 0.
 *
 * Example:
 *  Input : nums = [2,3,1,1,4]
 *  Output: true
 *
 * Constraints:
 *  1 <= nums.length <= 10^4, 0 <= nums[i] <= 10^5
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: you don't need to know how you can reach a given
 * index, only THAT you can — so instead of memoizing reachability
 * per-index (DP), you can track a single greedy frontier value,
 * "farthest index reachable so far", updated as you scan left to
 * right. If at any point the current index exceeds that frontier, it
 * means no earlier index could jump far enough to even reach here, so
 * the answer is false.
 * ============================================================
 */
public class P55JumpGame {

    // ── APPROACH 1: Brute Force — recursive backtracking over jump lengths ─
    // Time : O(2^n) worst case  |  Space: O(n) recursion depth
    public boolean canJumpBruteForce(int[] nums) {
        return canJumpFrom(nums, 0);
    }

    private boolean canJumpFrom(int[] nums, int pos) {
        if (pos >= nums.length - 1) return true;
        int furthest = Math.min(pos + nums[pos], nums.length - 1);
        for (int next = pos + 1; next <= furthest; next++) {
            if (canJumpFrom(nums, next)) return true;
        }
        return false;
    }

    // ── APPROACH 2: DP — canReach[i] from any earlier reachable j ─────
    // Time : O(n^2)  |  Space: O(n)
    public boolean canJumpDP(int[] nums) {
        int n = nums.length;
        boolean[] canReach = new boolean[n];
        canReach[0] = true;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (canReach[j] && j + nums[j] >= i) { canReach[i] = true; break; }
            }
        }
        return canReach[n - 1];
    }

    // ── APPROACH 3: Greedy frontier — optimal ──────────────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: maintain only the single farthest-reachable-index frontier;
    // no per-index memoization needed.
    public boolean canJumpGreedy(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) return false;
            maxReach = Math.max(maxReach, i + nums[i]);
        }
        return true;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P55JumpGame sol = new P55JumpGame();

        int[] n1 = {2,3,1,1,4};
        System.out.println(sol.canJumpBruteForce(n1)); // true
        System.out.println(sol.canJumpDP(n1));          // true
        System.out.println(sol.canJumpGreedy(n1));      // true

        int[] n2 = {3,2,1,0,4};
        System.out.println(sol.canJumpBruteForce(n2)); // false
        System.out.println(sol.canJumpDP(n2));          // false
        System.out.println(sol.canJumpGreedy(n2));      // false
    }
}
