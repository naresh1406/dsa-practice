package com.dsa.companies.binance;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * ============================================================
 *  LC #340 — Longest Substring with At Most K Distinct Chars [MEDIUM]
 * ============================================================
 * Given a string s and an integer k, return the length of the longest
 * substring of s that contains at most k distinct characters.
 * (Equivalently: "longest subarray with at most K distinct elements".)
 *
 * Example:
 *  Input : s="eceba", k=2
 *  Output: 3   ("ece")
 *
 * Constraints:
 *  1 <= s.length <= 5*10^4
 *  0 <= k <= 50
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: "At most K distinct" is monotonic in window size — if a
 * window is invalid (too many distinct chars), making it SMALLER can
 * only help, never hurt. That monotonicity is exactly what makes the
 * classic expand-right / shrink-left sliding window applicable.
 *
 * TRICK: keep a frequency map of chars currently inside the window.
 *   - Expand right: increment freq[s[right]].
 *   - While map.size() > k: shrink left, decrementing freq[s[left]] and
 *     removing the key entirely once its count hits 0 (this is what
 *     keeps map.size() an accurate "distinct chars in window" counter).
 *   - After the window is valid again, record window length.
 * Each char enters and leaves the window at most once → O(n) total.
 *
 * COMMON FOLLOW-UP: "track character frequencies" — generalize the same
 * frequency-map sliding window to ANY element type (ints, objects), not
 * just chars. The pattern is identical; only the key type of the map
 * changes. See longestSubarrayAtMostKDistinct() below for the int[]
 * version. For ASCII-only strings, the HashMap can be swapped for a
 * fixed int[128] array to avoid boxing/hashing overhead.
 * ============================================================
 */
public class P340LongestSubstringWithKDistinct {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Check every substring, count distinct chars with a HashSet.
    // Time : O(n^2) (n^3 if you re-scan distinct count per substring naively)
    // Space: O(n)
    public int longestSubstringBrute(String s, int k) {
        int n = s.length();
        int best = 0;
        for (int i = 0; i < n; i++) {
            Set<Character> seen = new HashSet<>();
            for (int j = i; j < n; j++) {
                seen.add(s.charAt(j));
                if (seen.size() <= k) {
                    best = Math.max(best, j - i + 1);
                } else {
                    break; // adding more chars from i can't reduce distinct count
                }
            }
        }
        return best;
    }

    // ── APPROACH 2: Optimal — Sliding Window + Frequency Map ──────────
    // Time : O(n)  |  Space: O(k)
    public int longestSubstring(String s, int k) {
        if (k == 0) return 0;
        Map<Character, Integer> freq = new HashMap<>();
        int left = 0, best = 0;

        for (int right = 0; right < s.length(); right++) {
            freq.merge(s.charAt(right), 1, Integer::sum);

            while (freq.size() > k) {
                char leftChar = s.charAt(left);
                freq.put(leftChar, freq.get(leftChar) - 1);
                if (freq.get(leftChar) == 0) freq.remove(leftChar);
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    // ── FOLLOW-UP: Generalized to int[] (track frequencies of any type) ─
    // Time : O(n)  |  Space: O(k)
    // Same sliding window; HashMap<Integer,Integer> instead of Character.
    public int longestSubarrayAtMostKDistinct(int[] nums, int k) {
        if (k == 0) return 0;
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0, best = 0;

        for (int right = 0; right < nums.length; right++) {
            freq.merge(nums[right], 1, Integer::sum);

            while (freq.size() > k) {
                int leftVal = nums[left];
                freq.put(leftVal, freq.get(leftVal) - 1);
                if (freq.get(leftVal) == 0) freq.remove(leftVal);
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P340LongestSubstringWithKDistinct sol = new P340LongestSubstringWithKDistinct();

        System.out.println(sol.longestSubstringBrute("eceba", 2)); // expected: 3 ("ece")
        System.out.println(sol.longestSubstring("eceba", 2));      // expected: 3
        System.out.println(sol.longestSubstring("aa", 1));         // expected: 2
        System.out.println(sol.longestSubstring("a", 0));          // expected: 0

        System.out.println(sol.longestSubarrayAtMostKDistinct(new int[]{1, 2, 1, 2, 3}, 2)); // expected: 4
        System.out.println(sol.longestSubarrayAtMostKDistinct(new int[]{1, 2, 3}, 1));        // expected: 1
    }
}
