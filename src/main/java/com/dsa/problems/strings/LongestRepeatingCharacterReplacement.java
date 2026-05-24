package com.dsa.problems.strings;

/**
 * ============================================================
 *  LC #424 — Longest Repeating Character Replacement [MEDIUM]
 * ============================================================
 * You can replace at most k characters in a string.
 * Find the longest substring containing the same letter after replacements.
 *
 * Example: "AABABBA", k=1 → 4 ("AABA" or "ABBA")
 * ============================================================
 */
public class LongestRepeatingCharacterReplacement {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Try every substring; count replacements needed = len - maxFreq.
    // Time: O(n²)  |  Space: O(1)
    public int characterReplacementBrute(String s, int k) {
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            int[] freq = new int[26]; int maxFreq = 0;
            for (int j = i; j < s.length(); j++) {
                freq[s.charAt(j) - 'A']++;
                maxFreq = Math.max(maxFreq, freq[s.charAt(j) - 'A']);
                int len = j - i + 1;
                if (len - maxFreq <= k) max = Math.max(max, len);
            }
        }
        return max;
    }

    // ── Approach 2: Optimal — Sliding Window ─────────────────────────
    // Window is valid when: (windowLen - maxFreqChar) <= k
    // Track maxFreq as a monotonically increasing value — we never shrink below best.
    // Time: O(n)  |  Space: O(1)
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int left = 0, maxFreq = 0, result = 0;
        for (int right = 0; right < s.length(); right++) {
            count[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, count[s.charAt(right) - 'A']);
            int windowLen = right - left + 1;
            if (windowLen - maxFreq > k) {        // too many replacements needed
                count[s.charAt(left) - 'A']--;    // shrink window from left
                left++;
            }
            result = Math.max(result, right - left + 1);
        }
        return result;
    }
}
