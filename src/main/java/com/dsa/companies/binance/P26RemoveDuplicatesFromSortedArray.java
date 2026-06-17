package com.dsa.companies.binance;

import java.util.LinkedHashSet;

/**
 * ============================================================
 *  LC #26 — Remove Duplicates from Sorted Array            [EASY]
 *  (variant below: LC #80 — allow each value at most TWICE)
 * ============================================================
 * Given an integer array nums sorted in non-decreasing order, remove
 * the duplicates in-place such that each unique element appears only
 * once. Return k, the number of unique elements; the first k elements
 * of nums should hold the result.
 *
 * Example:
 *  Input : nums = [0,0,1,1,1,2,2,3,3,4]
 *  Output: 5, nums = [0,1,2,3,4,...]
 *
 * Constraints:
 *  1 <= nums.length <= 3*10^4
 *  -100 <= nums[i] <= 100
 *  nums sorted in non-decreasing order
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: because the array is already SORTED, every duplicate of
 * a value sits immediately next to it — you never need a hash set to
 * know "have I seen this before," you only need to compare against
 * the LAST value you decided to keep.
 *
 * TRICK: two pointers, `slow` (next write position) and `fast` (scan
 * position). Write nums[fast] into nums[slow] only when it differs
 * from the most recently kept value, then advance slow. This does the
 * removal IN-PLACE with O(1) extra space — no hash set needed at all.
 *
 * GENERALIZATION (LC 80, keep at most TWICE): compare nums[fast]
 * against nums[slow-2] instead of nums[slow-1]. If it's different from
 * the value 2 slots back, it's safe to keep (you can never have 3 in a
 * row that are equal, because the 3rd one would equal slow-2's value
 * and get rejected). This generalizes cleanly to "keep at most k
 * duplicates" by comparing against nums[slow-k].
 * ============================================================
 */
public class P26RemoveDuplicatesFromSortedArray {

    // ── APPROACH 1: Brute Force (extra space) ─────────────────────────
    // Use a LinkedHashSet to dedupe (preserves sorted order since input
    // is sorted), then write the unique values back into nums.
    // Time : O(n)  |  Space: O(n) extra for the set
    public int removeDuplicatesBrute(int[] nums) {
        LinkedHashSet<Integer> unique = new LinkedHashSet<>();
        for (int num : nums) unique.add(num);

        int i = 0;
        for (int val : unique) nums[i++] = val;
        return unique.size();
    }

    // ── APPROACH 2: Optimal — Two Pointers, In-Place ──────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: compare against the last KEPT value (nums[slow-1]); since
    // input is sorted, that's sufficient to detect every duplicate.
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int slow = 1;
        for (int fast = 1; fast < nums.length; fast++) {
            if (nums[fast] != nums[slow - 1]) {
                nums[slow] = nums[fast];
                slow++;
            }
        }
        return slow;
    }

    // ── VARIANT: LC 80 — Allow Each Value At Most Twice ───────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: compare against nums[slow-2] instead of nums[slow-1]. A
    // third occurrence in a row would equal nums[slow-2]'s value and
    // get rejected — generalizes to "keep at most k" via nums[slow-k].
    public int removeDuplicatesAtMostTwice(int[] nums) {
        if (nums.length <= 2) return nums.length;

        int slow = 2;
        for (int fast = 2; fast < nums.length; fast++) {
            if (nums[fast] != nums[slow - 2]) {
                nums[slow] = nums[fast];
                slow++;
            }
        }
        return slow;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P26RemoveDuplicatesFromSortedArray sol = new P26RemoveDuplicatesFromSortedArray();

        int[] a1 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k1 = sol.removeDuplicatesBrute(a1.clone());
        System.out.println(k1); // expected: 5

        int[] a2 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k2 = sol.removeDuplicates(a2);
        System.out.println(k2); // expected: 5
        System.out.println(java.util.Arrays.toString(java.util.Arrays.copyOf(a2, k2)));
        // expected: [0, 1, 2, 3, 4]

        int[] a3 = {1, 1, 1, 2, 2, 3};
        int k3 = sol.removeDuplicatesAtMostTwice(a3);
        System.out.println(k3); // expected: 5
        System.out.println(java.util.Arrays.toString(java.util.Arrays.copyOf(a3, k3)));
        // expected: [1, 1, 2, 2, 3]
    }
}
