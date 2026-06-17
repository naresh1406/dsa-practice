package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #713 — Subarray Product Less Than K                 [MEDIUM]
 * ============================================================
 * Given an array nums of positive integers and integer k, return the
 * number of contiguous subarrays where the product of all elements
 * is strictly less than k.
 *
 * Example:
 *  Input : nums=[10,5,2,6], k=100
 *  Output: 8
 *  Explanation: [10],[5],[2],[6],[10,5],[5,2],[2,6],[5,2,6]
 *
 * Constraints:
 *  1 <= nums.length <= 3*10^4
 *  1 <= nums[i] <= 1000
 *  0 <= k <= 10^6
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Sliding Window — all elements are positive, so product
 * is monotonically non-decreasing as window expands.
 * When product >= k, shrink from left.
 *
 * TRICK: When window [left, right] is valid (product < k), it contains
 * exactly (right - left + 1) new valid subarrays ending at right:
 *  [right], [left+1..right], [left+2..right], ..., [left..right]
 * → Add (right - left + 1) to count.
 *
 * EDGE CASE: k <= 1 → no valid subarray (all products >= 1 >= k).
 * ============================================================
 */
public class P713SubarrayProductLessThanK {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Try every subarray.
    // Time : O(n²)  |  Space: O(1)
    public int numSubarrayProductLessThanKBrute(int[] nums, int k) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            long product = 1;
            for (int j = i; j < nums.length; j++) {
                product *= nums[j];
                if (product < k) count++;
                else break; // Since all positive, product only grows
            }
        }
        return count;
    }

    // ── APPROACH 2: Optimal — Sliding Window ─────────────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: Count subarrays ending at right = (right - left + 1) when valid.
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1) return 0; // Edge: product of positive ints >= 1

        int count = 0, product = 1, left = 0;
        for (int right = 0; right < nums.length; right++) {
            product *= nums[right];
            while (product >= k) {
                product /= nums[left++]; // Shrink window from left
            }
            // All subarrays ending at right with left as leftmost boundary are valid
            count += right - left + 1;
        }
        return count;
    }

    // ── APPROACH 3: Binary Search on Prefix Sums of Log ──────────────
    // Time : O(n log n)  |  Space: O(n)
    // TRICK: Take log of product → sum of logs. Use prefix sum + binary search.
    // Handles k=0 case cleanly. Less intuitive but good to know.
    public int numSubarrayProductLessThanKLog(int[] nums, int k) {
        if (k == 0) return 0;
        double logK = Math.log(k);
        double[] prefixLog = new double[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefixLog[i + 1] = prefixLog[i] + Math.log(nums[i]);
        }
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int lo = i + 1, hi = nums.length;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (prefixLog[mid] - prefixLog[i] >= logK - 1e-9) hi = mid;
                else lo = mid + 1;
            }
            count += lo - i - 1;
        }
        return count;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P713SubarrayProductLessThanK sol = new P713SubarrayProductLessThanK();
        System.out.println(sol.numSubarrayProductLessThanK(new int[]{10,5,2,6}, 100)); // 8
        System.out.println(sol.numSubarrayProductLessThanK(new int[]{1,2,3}, 0));       // 0
        System.out.println(sol.numSubarrayProductLessThanK(new int[]{1,1,1}, 1));       // 0
    }
}
