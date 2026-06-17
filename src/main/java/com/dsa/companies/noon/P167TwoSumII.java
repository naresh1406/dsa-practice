package com.dsa.companies.noon;

/**
 * ============================================================
 *  LC #167 — Two Sum II - Input Array Is Sorted           [MEDIUM]
 * ============================================================
 * Given a 1-indexed array of integers numbers already sorted in
 * non-decreasing order, find two numbers such that they add up to a
 * specific target. Return the indices (1-indexed) as [index1, index2].
 *
 * Example:
 *  Input : numbers=[2,7,11,15], target=9
 *  Output: [1,2]   (2+7=9)
 *
 * Constraints:
 *  2 <= numbers.length <= 3*10^4
 *  numbers is sorted in non-decreasing order
 *  Exactly one solution exists
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: The array being SORTED is the whole game. It lets us
 * replace a HashMap lookup (the classic unsorted Two-Sum trick) with
 * two pointers that only ever move INWARD, for O(1) extra space.
 *
 * TRICK: Start left=0, right=n-1.
 *   - If numbers[left]+numbers[right] == target → answer found.
 *   - If sum < target → we need a BIGGER sum → move left pointer right
 *     (the only way to increase the sum, since the array is sorted).
 *   - If sum > target → we need a SMALLER sum → move right pointer
 *     left.
 * Each comparison eliminates at least one candidate permanently, so
 * the pointers cross after at most n steps → O(n) total, O(1) space.
 *
 * This is the canonical "two pointers on a sorted array" pattern: it
 * generalizes directly to 3Sum (fix one element, two-pointer the
 * rest), container-with-most-water (move the shorter side), and
 * partitioning problems.
 *
 * WHY NOT THE UNSORTED-ARRAY HASHMAP TRICK?
 * It still works here (O(n) time, O(n) space) but throws away the
 * sorted-order information for no benefit — interviewers expect you
 * to recognize when O(1) extra space is available because of a
 * precondition like "already sorted".
 * ============================================================
 */
public class P167TwoSumII {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Time : O(n^2)  |  Space: O(1)
    public int[] twoSumBrute(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    return new int[]{i + 1, j + 1};
                }
            }
        }
        return new int[]{-1, -1};
    }

    // ── APPROACH 2: Binary Search per element ─────────────────────────
    // Time : O(n log n)  |  Space: O(1)
    // TRICK: For each i, binary search for (target - numbers[i]) in the
    // remaining sorted suffix — exploits sortedness without two pointers.
    public int[] twoSumBinarySearch(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            int complement = target - numbers[i];
            int lo = i + 1, hi = numbers.length - 1;
            while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;
                if (numbers[mid] == complement) return new int[]{i + 1, mid + 1};
                if (numbers[mid] < complement) lo = mid + 1;
                else hi = mid - 1;
            }
        }
        return new int[]{-1, -1};
    }

    // ── APPROACH 3: Two Pointers (Optimal) ────────────────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: Move the pointer that can actually change the sum in the
    // direction we need — sum too small -> advance left, too big ->
    // retreat right. Sorted order guarantees this is always safe.
    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) return new int[]{left + 1, right + 1};
            if (sum < target) left++;
            else right--;
        }
        return new int[]{-1, -1};
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P167TwoSumII sol = new P167TwoSumII();

        int[] numbers1 = {2, 7, 11, 15};
        System.out.println(java.util.Arrays.toString(sol.twoSum(numbers1, 9)));              // [1, 2]
        System.out.println(java.util.Arrays.toString(sol.twoSumBrute(numbers1, 9)));         // [1, 2]
        System.out.println(java.util.Arrays.toString(sol.twoSumBinarySearch(numbers1, 9)));  // [1, 2]

        int[] numbers2 = {2, 3, 4};
        System.out.println(java.util.Arrays.toString(sol.twoSum(numbers2, 6)));              // [1, 3]

        int[] numbers3 = {-1, 0};
        System.out.println(java.util.Arrays.toString(sol.twoSum(numbers3, -1)));             // [1, 2]
    }
}
