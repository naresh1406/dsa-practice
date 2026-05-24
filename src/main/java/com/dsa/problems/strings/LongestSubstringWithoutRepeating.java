package com.dsa.problems.strings;

import java.util.HashMap;
import java.util.HashSet;

/**
 * ============================================================
 *  LC #3 — Longest Substring Without Repeating Chars [MEDIUM]
 * ============================================================
 * Find the length of the longest substring without repeating characters.
 *
 * Example: "abcabcbb" → 3 ("abc")  |  "bbbbb" → 1  |  "pwwkew" → 3
 * ============================================================
 */
public class LongestSubstringWithoutRepeating {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Check every substring — is it duplicate-free?
    // Time: O(n³)  |  Space: O(min(n,m))
    public int lengthBrute(String s) {
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            HashSet<Character> seen = new HashSet<>();
            for (int j = i; j < s.length(); j++) {
                if (seen.contains(s.charAt(j))) break;
                seen.add(s.charAt(j));
                max = Math.max(max, j - i + 1);
            }
        }
        return max;
    }

    // ── Approach 2: Better — Sliding Window + HashSet ────────────────
    // Shrink from left until the window has no duplicate.
    // Time: O(2n) = O(n)  |  Space: O(min(n,m))
    public int lengthBetter(String s) {
        HashSet<Character> set = new HashSet<>();
        int left = 0, max = 0;
        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right)))
                set.remove(s.charAt(left++));
            set.add(s.charAt(right));
            max = Math.max(max, right - left + 1);
        }
        return max;
    }

    // ── Approach 3: Optimal — Sliding Window + HashMap ───────────────
    // Jump left pointer directly past the duplicate (no inner while loop).
    // Time: O(n)  |  Space: O(min(n,m))
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> lastSeen = new HashMap<>();
        int left = 0, max = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (lastSeen.containsKey(c) && lastSeen.get(c) >= left)
                left = lastSeen.get(c) + 1;
            lastSeen.put(c, right);
            max = Math.max(max, right - left + 1);
        }
        return max;
    }
}
