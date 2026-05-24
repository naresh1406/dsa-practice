package com.dsa.problems.arrays;

import java.util.Arrays;
import java.util.HashSet;

/**
 * ============================================================
 *  LC #128 — Longest Consecutive Sequence           [MEDIUM]
 * ============================================================
 * Find the length of the longest consecutive sequence in O(n).
 *
 * Example: [100,4,200,1,3,2] → 4  ([1,2,3,4])
 * ============================================================
 */
public class LongestConsecutiveSequence {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // For each number keep looking for num+1 in the array.
    // Time: O(n³)  |  Space: O(1)
    public int longestConsecutiveBrute(int[] nums) {
        int max = 0;
        for (int num : nums) {
            int curr = num, streak = 1;
            while (contains(nums, curr + 1)) { curr++; streak++; }
            max = Math.max(max, streak);
        }
        return max;
    }
    private boolean contains(int[] nums, int target) {
        for (int n : nums) if (n == target) return true;
        return false;
    }

    // ── Approach 2: Better — Sort ────────────────────────────────────
    // Sort, then scan for consecutive runs.
    // Time: O(n log n)  |  Space: O(1)
    public int longestConsecutiveSort(int[] nums) {
        if (nums.length == 0) return 0;
        Arrays.sort(nums);
        int max = 1, streak = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) continue;       // skip duplicate
            if (nums[i] == nums[i - 1] + 1) streak++;   // extend streak
            else streak = 1;                             // reset
            max = Math.max(max, streak);
        }
        return max;
    }

    // ── Approach 3: Optimal — HashSet ────────────────────────────────
    // Start a streak only from numbers that have no left neighbour (n-1 absent).
    // That way each element is visited at most twice → O(n).
    // Time: O(n)  |  Space: O(n)
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int n : nums) set.add(n);
        int max = 0;
        for (int n : set) {
            if (!set.contains(n - 1)) {          // n is sequence start
                int curr = n, streak = 1;
                while (set.contains(curr + 1)) { curr++; streak++; }
                max = Math.max(max, streak);
            }
        }
        return max;
    }
}
