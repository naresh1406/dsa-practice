package com.dsa.companies.noon;

import java.util.Arrays;

/**
 * ============================================================
 *  LC #209 — Minimum Size Subarray Sum                    [MEDIUM]
 * ============================================================
 * Given an array of positive integers nums and a positive integer
 * target, return the minimal length of a contiguous subarray whose
 * sum is >= target. If no such subarray exists, return 0.
 *
 * Example:
 *  Input : target=7, nums=[2,3,1,2,4,3,3]
 *  Output: 2  ([4,3] has the minimal length under the problem constraint)
 *
 * Constraints:
 *  1 <= target <= 10^9
 *  1 <= nums.length <= 10^5
 *  1 <= nums[i] <= 10^4   (all POSITIVE — this is what makes sliding window valid)
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * This single problem is a great vehicle for the full "subarray" toolbox
 * because all THREE classic tricks apply and you can see why each one
 * is/isn't appropriate:
 *
 * 1. BRUTE FORCE — try every (start, end) pair, sum on the fly.
 *    O(n^2). No trick, just the baseline to beat.
 *
 * 2. PREFIX SUM + BINARY SEARCH — O(n log n).
 *    Since every element is POSITIVE, prefixSum[] is strictly
 *    increasing. That means for a fixed start index i, the smallest
 *    end index j such that prefixSum[j]-prefixSum[i] >= target can be
 *    found with binary search (the array is sorted by construction).
 *    This generalizes prefix-sum thinking to "find the boundary"
 *    problems even when a plain sliding window wouldn't obviously
 *    apply.
 *
 * 3. SLIDING WINDOW (variable size) — O(n), the OPTIMAL approach.
 *    TRICK: Because all numbers are positive, the window sum only
 *    grows when we extend the right edge and only shrinks when we
 *    contract the left edge — sum is monotonic in both directions.
 *    That monotonicity is EXACTLY the precondition a sliding window
 *    needs. Expand right to gather sum; once sum >= target, shrink
 *    from the left as much as possible while still satisfying the
 *    condition, recording the window length each time. Each pointer
 *    only ever moves forward → O(n) total, not O(n^2).
 *
 * WHY NOT SLIDING WINDOW IF NEGATIVES WERE ALLOWED?
 * If nums could contain negative numbers, shrinking the window could
 * either increase OR decrease the sum unpredictably, so "shrink while
 * sum >= target" is no longer a safe greedy move — you'd need prefix
 * sums + a monotonic structure (or just prefix sum + HashMap for the
 * "equals target" version, see P560SubarraySumEqualsK). This is the
 * single biggest interview trap with this problem family.
 * ============================================================
 */
public class P209MinimumSizeSubarraySum {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Time : O(n^2)  |  Space: O(1)
    public int minSubArrayLenBrute(int target, int[] nums) {
        int n = nums.length;
        int minLen = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += nums[j];
                if (sum >= target) {
                    minLen = Math.min(minLen, j - i + 1);
                    break; // extending further only grows the window for this i
                }
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    // ── APPROACH 2: Prefix Sum + Binary Search ────────────────────────
    // Time : O(n log n)  |  Space: O(n)
    // TRICK: prefixSum[] is strictly increasing (all positive nums), so
    // for each start i we binary search the smallest j with
    // prefixSum[j] >= prefixSum[i-1] + target.
    public int minSubArrayLenBinarySearch(int target, int[] nums) {
        int n = nums.length;
        int[] prefixSum = new int[n + 1]; // prefixSum[i] = sum of nums[0..i-1]
        for (int i = 0; i < n; i++) prefixSum[i + 1] = prefixSum[i] + nums[i];

        int minLen = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int needed = prefixSum[i] + target;
            int bound = lowerBound(prefixSum, i + 1, needed);
            if (bound <= n) minLen = Math.min(minLen, bound - i);
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    // first index >= from in prefixSum with value >= needed
    private int lowerBound(int[] prefixSum, int from, int needed) {
        int lo = from, hi = prefixSum.length - 1, ans = prefixSum.length;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (prefixSum[mid] >= needed) { ans = mid; hi = mid - 1; }
            else lo = mid + 1;
        }
        return ans;
    }

    // ── APPROACH 3: Sliding Window (Optimal) ──────────────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: Expand right to accumulate sum; once sum >= target, greedily
    // shrink from the left — every shrink either improves the answer or
    // is forced because we've satisfied the condition with room to spare.
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0, sum = 0, minLen = Integer.MAX_VALUE;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left];
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P209MinimumSizeSubarraySum sol = new P209MinimumSizeSubarraySum();

        int[] nums1 = {2, 3, 1, 2, 4, 3, 3};
        System.out.println(sol.minSubArrayLenBrute(7, nums1));        // 2
        System.out.println(sol.minSubArrayLenBinarySearch(7, nums1)); // 2
        System.out.println(sol.minSubArrayLen(7, nums1));             // 2

        int[] nums2 = {1, 4, 4};
        System.out.println(sol.minSubArrayLen(4, nums2));             // 1

        int[] nums3 = {1, 1, 1, 1, 1, 1, 1, 1};
        System.out.println(sol.minSubArrayLen(11, nums3));            // 0 (no subarray sums to >= 11)

        System.out.println(Arrays.toString(nums1));
    }
}
