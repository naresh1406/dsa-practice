package com.dsa.problems.arrays;

import java.util.Arrays;

/**
 * ============================================================
 *  LC #238 — Product of Array Except Self           [MEDIUM]
 * ============================================================
 * Return answer[i] = product of all elements except nums[i].
 * No division allowed, must be O(n).
 *
 * Example: [1,2,3,4] → [24,12,8,6]
 * ============================================================
 */
public class ProductExceptSelf {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // For each index multiply all other elements.
    // Time: O(n²)  |  Space: O(1) extra
    public int[] productExceptSelfBrute(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            int prod = 1;
            for (int j = 0; j < n; j++)
                if (j != i) prod *= nums[j];
            ans[i] = prod;
        }
        return ans;
    }

    // ── Approach 2: Better — Prefix + Suffix arrays ──────────────────
    // Store prefix products and suffix products in two extra arrays.
    // Time: O(n)  |  Space: O(n) extra
    public int[] productExceptSelfBetter(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n], suffix = new int[n], ans = new int[n];
        prefix[0] = 1;
        for (int i = 1; i < n; i++) prefix[i] = prefix[i - 1] * nums[i - 1];
        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) suffix[i] = suffix[i + 1] * nums[i + 1];
        for (int i = 0; i < n; i++) ans[i] = prefix[i] * suffix[i];
        return ans;
    }

    // ── Approach 3: Optimal — O(1) extra space ───────────────────────
    // Reuse the output array for prefix; fold suffix in a single pass.
    // Time: O(n)  |  Space: O(1) extra (output array not counted)
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        ans[0] = 1;
        for (int i = 1; i < n; i++)        ans[i] = ans[i - 1] * nums[i - 1];
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) { ans[i] *= suffix; suffix *= nums[i]; }
        return ans;
    }
}
