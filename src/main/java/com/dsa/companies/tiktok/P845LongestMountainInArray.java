package com.dsa.companies.tiktok;

/**
 * ============================================================
 *  LC #845 — Longest Mountain in Array                     [MEDIUM]
 * ============================================================
 * A "mountain" is a subarray of length >= 3 where values strictly
 * increase to a single peak, then strictly decrease. Return the
 * length of the longest mountain in the array, or 0 if none exists.
 *
 * Example:
 *  Input : arr = [2,1,4,7,3,2,5]
 *  Output: 5   ([1,4,7,3,2])
 *
 * Constraints:
 *  1 <= arr.length <= 10^4, 0 <= arr[i] <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: A mountain is defined entirely by its PEAK — an index
 * i with arr[i-1] < arr[i] > arr[i+1]. Once you find a peak, the
 * mountain's true left/right boundaries are found by walking outward
 * while the sequence keeps strictly increasing (left) / strictly
 * decreasing (right). Every index belongs to AT MOST one mountain, so
 * a single linear scan that locates peaks and expands around them,
 * while never re-visiting indices already consumed, is O(n) total.
 *
 * THE JUMP TRICK (what makes it O(n) instead of O(n^2)): once a
 * mountain [left, right] is fully measured, resume scanning from
 * `right` (the end of the descending slope) instead of `left+1`.
 * Indices strictly inside an already-measured mountain cannot be the
 * START of a new, longer, non-overlapping mountain — the only useful
 * restart point is where the current descending run stops, because a
 * new ascending run (and thus a new peak) can only begin there.
 * ============================================================
 */
public class P845LongestMountainInArray {

    // ── APPROACH 1: Brute Force — expand around every candidate peak ──
    // Time : O(n^2) worst case  |  Space: O(1)
    // For every index, check if it's a peak, then expand left/right one
    // step at a time re-walking overlapping territory for nearby peaks.
    public int longestMountainBruteForce(int[] arr) {
        int n = arr.length;
        int best = 0;
        for (int i = 1; i < n - 1; i++) {
            if (arr[i - 1] < arr[i] && arr[i] > arr[i + 1]) {
                int left = i, right = i;
                while (left > 0 && arr[left - 1] < arr[left]) left--;
                while (right < n - 1 && arr[right] > arr[right + 1]) right++;
                best = Math.max(best, right - left + 1);
            }
        }
        return best;
    }

    // ── APPROACH 2: Optimal — single pass, jump past consumed mountain ─
    // Time : O(n)  |  Space: O(1)
    // TRICK: after measuring a mountain ending at `right`, resume the
    // outer scan at `right` (not i+1) since nothing inside [left,right]
    // can start a fresh, longer, disjoint mountain.
    public int longestMountain(int[] arr) {
        int n = arr.length;
        int best = 0;
        int i = 1;
        while (i < n - 1) {
            if (arr[i - 1] < arr[i] && arr[i] > arr[i + 1]) {
                int left = i, right = i;
                while (left > 0 && arr[left - 1] < arr[left]) left--;
                while (right < n - 1 && arr[right] > arr[right + 1]) right++;
                best = Math.max(best, right - left + 1);
                i = right; // jump past the whole mountain's descending slope
            } else {
                i++;
            }
        }
        return best;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P845LongestMountainInArray sol = new P845LongestMountainInArray();

        System.out.println(sol.longestMountainBruteForce(new int[]{2, 1, 4, 7, 3, 2, 5})); // 5
        System.out.println(sol.longestMountain(new int[]{2, 1, 4, 7, 3, 2, 5}));            // 5

        System.out.println(sol.longestMountainBruteForce(new int[]{2, 2, 2})); // 0 (no strict peak)
        System.out.println(sol.longestMountain(new int[]{2, 2, 2}));            // 0

        System.out.println(sol.longestMountainBruteForce(new int[]{0, 1, 2, 3, 2, 1, 0})); // 7
        System.out.println(sol.longestMountain(new int[]{0, 1, 2, 3, 2, 1, 0}));            // 7

        // two mountains back to back - must not double count / must jump correctly
        System.out.println(sol.longestMountainBruteForce(new int[]{1, 3, 1, 2, 4, 1})); // 4 (mountain [1,2,4,1] beats [1,3,1])
        System.out.println(sol.longestMountain(new int[]{1, 3, 1, 2, 4, 1}));            // 4
    }
}
