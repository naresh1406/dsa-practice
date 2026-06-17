package com.dsa.companies.noon;

/**
 * ============================================================
 *  LC #53 — Maximum Subarray (Kadane's Algorithm)         [MEDIUM]
 * ============================================================
 * Given an integer array nums, find the contiguous subarray (at
 * least one element) with the largest sum, and return that sum.
 *
 * Example:
 *  Input : nums=[-2,1,-3,4,-1,2,1,-5,4]
 *  Output: 6   ([4,-1,2,1])
 *
 * Constraints:
 *  1 <= nums.length <= 10^5 ; values can be negative
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT (Kadane's algorithm): As you scan left to right, track
 * "best sum of a subarray ENDING exactly at the current index" —
 * call it currentSum. The recurrence:
 *    currentSum = max(nums[i], currentSum + nums[i])
 * says: if extending the previous best run with nums[i] would make it
 * WORSE than just starting fresh at nums[i], throw away everything
 * before i — a negative-enough prefix can never help a future sum,
 * so there's no harm discarding it. The global answer is simply the
 * max currentSum seen at any index. This is an O(n), O(1) single
 * pass — and it's a DP in disguise: dp[i] = max sum ending at i,
 * dp[i] = max(nums[i], dp[i-1]+nums[i]), and we only ever need dp[i-1]
 * to compute dp[i], hence the rolling variable instead of an array.
 *
 * TRICK (Divide & Conquer alternative): split the array in half. The
 * max subarray either lies entirely in the left half, entirely in the
 * right half, OR straddles the midpoint. The straddling case is found
 * by computing the best suffix sum of the left half + best prefix sum
 * of the right half. Recurse on both halves and combine — O(n log n).
 * Strictly worse than Kadane's here, but the SAME divide-and-conquer
 * "combine across the midpoint" trick is the basis for solving the 2D
 * version (Maximum Submatrix Sum) and is a good fallback to mention
 * if asked "solve it WITHOUT Kadane's".
 * ============================================================
 */
public class P53MaximumSubarray {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Time : O(n^2)  |  Space: O(1)
    public int maxSubArrayBrute(int[] nums) {
        int best = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                best = Math.max(best, sum);
            }
        }
        return best;
    }

    // ── APPROACH 2: Divide & Conquer ──────────────────────────────────
    // Time : O(n log n)  |  Space: O(log n) recursion
    public int maxSubArrayDivideConquer(int[] nums) {
        return divideAndConquer(nums, 0, nums.length - 1);
    }

    private int divideAndConquer(int[] nums, int lo, int hi) {
        if (lo == hi) return nums[lo];
        int mid = lo + (hi - lo) / 2;

        int leftMax = divideAndConquer(nums, lo, mid);
        int rightMax = divideAndConquer(nums, mid + 1, hi);
        int crossMax = maxCrossingSum(nums, lo, mid, hi);

        return Math.max(Math.max(leftMax, rightMax), crossMax);
    }

    private int maxCrossingSum(int[] nums, int lo, int mid, int hi) {
        int leftSum = 0, bestLeft = nums[mid];
        for (int i = mid; i >= lo; i--) {
            leftSum += nums[i];
            bestLeft = Math.max(bestLeft, leftSum);
        }
        int rightSum = 0, bestRight = nums[mid + 1];
        for (int i = mid + 1; i <= hi; i++) {
            rightSum += nums[i];
            bestRight = Math.max(bestRight, rightSum);
        }
        return bestLeft + bestRight;
    }

    // ── APPROACH 3: Kadane's Algorithm (Optimal) ──────────────────────
    // Time : O(n)  |  Space: O(1)
    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P53MaximumSubarray sol = new P53MaximumSubarray();

        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(sol.maxSubArray(nums));                 // 6
        System.out.println(sol.maxSubArrayBrute(nums));             // 6
        System.out.println(sol.maxSubArrayDivideConquer(nums));     // 6

        System.out.println(sol.maxSubArray(new int[]{1}));          // 1
        System.out.println(sol.maxSubArray(new int[]{5, 4, -1, 7, 8})); // 23
        System.out.println(sol.maxSubArray(new int[]{-1, -2, -3}));     // -1 (least negative single element)
    }
}
