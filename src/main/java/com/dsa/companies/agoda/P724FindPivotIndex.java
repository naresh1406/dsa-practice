package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #724 — Find Pivot Index                              [EASY]
 * ============================================================
 * Given an array nums, return the leftmost pivot index such that the
 * sum of all elements to its left equals the sum of all elements to
 * its right. Return -1 if no such index exists.
 * Note: elements at index 0 have empty left sum = 0.
 *
 * Example:
 *  Input : nums = [1,7,3,6,5,6]
 *  Output: 3  (left: 1+7+3=11, right: 5+6=11)
 *
 * Constraints:
 *  1 <= nums.length <= 10^4
 *  -1000 <= nums[i] <= 1000
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: total = sum of all elements.
 * At index i: leftSum + nums[i] + rightSum = total
 * → pivot condition: leftSum == rightSum
 *   ⟺ leftSum == (total - leftSum - nums[i]) / 2
 *   ⟺ 2*leftSum + nums[i] == total
 *   ⟺ leftSum == (total - nums[i]) / 2
 *
 * TRICK: Single pass — accumulate leftSum and check condition.
 * No need for prefix sum array. O(n) time, O(1) space.
 * ============================================================
 */
public class P724FindPivotIndex {

    // ── APPROACH 1: Prefix Sum Array ─────────────────────────────────
    // Time : O(n)  |  Space: O(n)
    public int pivotIndexPrefixArray(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n + 1]; // prefix[i] = sum of nums[0..i-1]
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        for (int i = 0; i < n; i++) {
            int leftSum = prefix[i];
            int rightSum = prefix[n] - prefix[i + 1];
            if (leftSum == rightSum) return i;
        }
        return -1;
    }

    // ── APPROACH 2: Optimal — Single Pass O(1) Space ─────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: total sum upfront; check 2*leftSum + nums[i] == total.
    public int pivotIndex(int[] nums) {
        int total = 0;
        for (int n : nums) total += n;

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            // Right sum = total - leftSum - nums[i]
            // Pivot when leftSum == rightSum → leftSum*2 + nums[i] == total
            if (2 * leftSum + nums[i] == total) return i;
            leftSum += nums[i];
        }
        return -1;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P724FindPivotIndex sol = new P724FindPivotIndex();
        System.out.println(sol.pivotIndex(new int[]{1, 7, 3, 6, 5, 6})); // 3
        System.out.println(sol.pivotIndex(new int[]{1, 2, 3}));           // -1
        System.out.println(sol.pivotIndex(new int[]{2, 1, -1}));          // 0
    }
}
