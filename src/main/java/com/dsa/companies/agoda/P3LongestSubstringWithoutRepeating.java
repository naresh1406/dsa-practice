package com.dsa.companies.agoda;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * ============================================================
 *  LC #3 — Longest Substring Without Repeating Characters  [MEDIUM]
 * ============================================================
 * Given a string s, find the length of the longest substring without
 * any repeating characters.
 *
 * Example:
 *  Input : s = "abcabcbb"
 *  Output: 3  (substring "abc")
 *
 * Constraints:
 *  0 <= s.length <= 5*10^4
 *  s consists of English letters, digits, symbols and spaces.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Sliding Window — maintain a window [left, right] with
 * no duplicates. Expand right; when duplicate found, shrink left.
 *
 * TRICK 1 (HashSet): Use a set to check membership. When duplicate
 * found at right, remove from left until the duplicate is removed.
 *
 * TRICK 2 (HashMap with index): Store last seen index of each char.
 * Jump left directly to max(left, lastSeen[char] + 1). Avoids
 * repeated removal — O(n) single pass.
 *
 * TRICK 3: For ASCII, use int[128] array instead of HashMap for O(1)
 * cache-friendly lookups.
 * ============================================================
 */
public class P3LongestSubstringWithoutRepeating {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Check all substrings for uniqueness.
    // Time : O(n³)  |  Space: O(min(n, 128))
    public int lengthOfLongestSubstringBrute(String s) {
        int n = s.length(), maxLen = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                if (allUnique(s, i, j)) {
                    maxLen = Math.max(maxLen, j - i);
                }
            }
        }
        return maxLen;
    }

    private boolean allUnique(String s, int start, int end) {
        Set<Character> set = new HashSet<>();
        for (int i = start; i < end; i++) {
            if (!set.add(s.charAt(i))) return false;
        }
        return true;
    }

    // ── APPROACH 2: Sliding Window with HashSet ───────────────────────
    // Time : O(2n) = O(n)  |  Space: O(min(n, 128))
    public int lengthOfLongestSubstringSet(String s) {
        Set<Character> window = new HashSet<>();
        int left = 0, maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            while (window.contains(s.charAt(right))) {
                window.remove(s.charAt(left++));
            }
            window.add(s.charAt(right));
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    // ── APPROACH 3: Optimal — Sliding Window with HashMap (index jump) ─
    // Time : O(n)  |  Space: O(min(n, 128))
    // TRICK: Jump left pointer directly past the last duplicate.
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int maxLen = 0, left = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (lastSeen.containsKey(c) && lastSeen.get(c) >= left) {
                left = lastSeen.get(c) + 1; // Jump past the last occurrence
            }
            lastSeen.put(c, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    // ── APPROACH 4: Optimal — int[] for ASCII ────────────────────────
    // Time : O(n)  |  Space: O(1) — fixed 128-int array
    public int lengthOfLongestSubstringArray(String s) {
        int[] index = new int[128]; // last seen index + 1
        int maxLen = 0, left = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            left = Math.max(left, index[c]); // Move left past previous occurrence
            maxLen = Math.max(maxLen, right - left + 1);
            index[c] = right + 1;            // Store next position to start from
        }
        return maxLen;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P3LongestSubstringWithoutRepeating sol = new P3LongestSubstringWithoutRepeating();
        System.out.println(sol.lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(sol.lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(sol.lengthOfLongestSubstring("pwwkew"));   // 3
        System.out.println(sol.lengthOfLongestSubstring(""));         // 0
    }
}
