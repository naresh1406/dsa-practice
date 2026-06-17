package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #1283 — Find the Smallest Divisor Given a Threshold [MEDIUM]
 * ============================================================
 * Given an integer array nums and an integer threshold, find the
 * smallest integer divisor such that the result of dividing all
 * elements by it (rounded up) is <= threshold.
 *
 * Example:
 *  Input : nums=[1,2,5,9], threshold=6
 *  Output: 5   (ceil(1/5)+ceil(2/5)+ceil(5/5)+ceil(9/5) = 1+1+1+2 = 5 ≤ 6)
 *
 * Constraints:
 *  1 <= nums.length <= 5*10^4
 *  1 <= nums[i] <= 10^6
 *  nums.length <= threshold <= 10^6
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Binary search on the divisor.
 *  - Lower bound: 1 (minimum meaningful divisor)
 *  - Upper bound: max(nums) (each element rounds up to 1)
 *
 * TRICK: Ceiling division: ceil(a/b) = (a + b - 1) / b
 * As divisor increases, sum decreases → monotone → binary search!
 *
 * PATTERN: "Find minimum X s.t. f(X) <= threshold" → binary search.
 * ============================================================
 */
public class P1283SmallestDivisorGivenThreshold {

    // ── APPROACH 1: Brute Force — Linear Search ───────────────────────
    // Time : O(n * max)  |  Space: O(1)
    public int smallestDivisorBrute(int[] nums, int threshold) {
        int maxNum = 0;
        for (int n : nums) maxNum = Math.max(maxNum, n);
        for (int div = 1; div <= maxNum; div++) {
            if (computeSum(nums, div) <= threshold) return div;
        }
        return maxNum;
    }

    // ── APPROACH 2: Optimal — Binary Search ──────────────────────────
    // Time : O(n log(max))  |  Space: O(1)
    // TRICK: Binary search on divisor range [1, max(nums)].
    public int smallestDivisor(int[] nums, int threshold) {
        int lo = 1, hi = 0;
        for (int n : nums) hi = Math.max(hi, n);

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (computeSum(nums, mid) <= threshold) {
                hi = mid;      // mid works, try smaller
            } else {
                lo = mid + 1;  // mid too small, increase
            }
        }
        return lo;
    }

    // Compute sum of ceil(nums[i] / divisor) for all i
    // TRICK: ceil(a/b) = (a + b - 1) / b  (integer ceiling without floating point)
    private int computeSum(int[] nums, int divisor) {
        int sum = 0;
        for (int n : nums) {
            sum += (n + divisor - 1) / divisor; // Ceiling division
        }
        return sum;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1283SmallestDivisorGivenThreshold sol = new P1283SmallestDivisorGivenThreshold();
        System.out.println(sol.smallestDivisor(new int[]{1,2,5,9}, 6));      // 5
        System.out.println(sol.smallestDivisor(new int[]{44,22,33,11,1}, 5)); // 44
    }
}
