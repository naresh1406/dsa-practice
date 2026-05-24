package com.dsa.problems.arrays;

import java.util.Arrays;
import java.util.HashSet;

/**
 * ============================================================
 *  LC #217 — Contains Duplicate                     [EASY]
 * ============================================================
 * Return true if any value appears at least twice.
 *
 * Example: [1,2,3,1] → true  |  [1,2,3,4] → false
 * ============================================================
 */
public class ContainsDuplicate {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Compare every pair.
    // Time: O(n²)  |  Space: O(1)
    public boolean containsDuplicateBrute(int[] nums) {
        for (int i = 0; i < nums.length; i++)
            for (int j = i + 1; j < nums.length; j++)
                if (nums[i] == nums[j]) return true;
        return false;
    }

    // ── Approach 2: Better — Sort then check neighbours ──────────────
    // After sorting, duplicates are adjacent.
    // Time: O(n log n)  |  Space: O(1) (ignoring sort)
    public boolean containsDuplicateSort(int[] nums) {
        Arrays.sort(nums);
        for (int i = 1; i < nums.length; i++)
            if (nums[i] == nums[i - 1]) return true;
        return false;
    }

    // ── Approach 3: Optimal — HashSet ────────────────────────────────
    // Add each number; if already present → duplicate found.
    // Time: O(n)  |  Space: O(n)
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int n : nums) if (!set.add(n)) return true;
        return false;
    }
}
