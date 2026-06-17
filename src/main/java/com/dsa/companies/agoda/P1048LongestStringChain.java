package com.dsa.companies.agoda;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================
 *  LC #1048 — Longest String Chain                        [MEDIUM]
 * ============================================================
 * Given a list of words, find the length of the longest word chain.
 * word1 is a predecessor of word2 if you can insert exactly one letter
 * anywhere in word1 to make word2. Both word1 and word2 must be in the list.
 *
 * Example:
 *  Input : words = ["a","b","ba","bca","bda","bdca"]
 *  Output: 4  (a → ba → bda → bdca)
 *
 * Constraints:
 *  1 <= words.length <= 1000
 *  1 <= words[i].length <= 16
 *  words[i] consists of lowercase English letters only.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Sort words by length. For each word, try removing each
 * character to form a predecessor. dp[word] = longest chain ending at word.
 *
 * dp[word] = max(dp[predecessor] + 1) for all single-char deletions of word.
 *
 * TRICK: Instead of checking if word2 is successor of word1 (insertion),
 * check if word1 (with one deletion) is in the word set → simpler check.
 *
 * TRICK: Sort by word length → always process shorter words first.
 * Use HashMap for O(1) lookup of predecessors.
 *
 * PATTERN: DP on word sequences, sorted by length.
 * ============================================================
 */
public class P1048LongestStringChain {

    // ── APPROACH 1: Brute Force — Check All Pairs ─────────────────────
    // Time : O(n² * L)  |  Space: O(n)
    public int longestStrChainBrute(String[] words) {
        Arrays.sort(words, (a, b) -> a.length() - b.length());
        int n = words.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        int maxChain = 1;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (isPredecessor(words[j], words[i])) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxChain = Math.max(maxChain, dp[i]);
        }
        return maxChain;
    }

    // Check if word1 is a predecessor of word2 (word1 + one letter = word2)
    private boolean isPredecessor(String w1, String w2) {
        if (w2.length() - w1.length() != 1) return false;
        int i = 0, j = 0;
        while (i < w1.length() && j < w2.length()) {
            if (w1.charAt(i) == w2.charAt(j)) i++;
            j++;
        }
        return i == w1.length();
    }

    // ── APPROACH 2: Optimal — DP with HashMap + Deletion Trick ───────
    // Time : O(n * L²) where L = max word length  |  Space: O(n)
    // TRICK: For each word, try all single-char deletions → check in map.
    public int longestStrChain(String[] words) {
        // Sort by word length (shorter words processed first)
        Arrays.sort(words, (a, b) -> a.length() - b.length());

        Map<String, Integer> dp = new HashMap<>(); // word → longest chain length
        int maxChain = 1;

        for (String word : words) {
            int best = 1;
            // Try deleting each character to find a valid predecessor
            for (int i = 0; i < word.length(); i++) {
                String predecessor = word.substring(0, i) + word.substring(i + 1);
                best = Math.max(best, dp.getOrDefault(predecessor, 0) + 1);
            }
            dp.put(word, best);
            maxChain = Math.max(maxChain, best);
        }
        return maxChain;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1048LongestStringChain sol = new P1048LongestStringChain();
        System.out.println(sol.longestStrChain(new String[]{"a","b","ba","bca","bda","bdca"})); // 4
        System.out.println(sol.longestStrChain(new String[]{"xbc","pcxbcf","xb","cxbc","pcxbc"})); // 5
        System.out.println(sol.longestStrChain(new String[]{"abcd","dbqca"})); // 1
    }
}
