package com.dsa.problems.dp;

import java.util.*;

/**
 * ============================================================
 *  LC #139 — Word Break                             [MEDIUM]
 * ============================================================
 * Can string s be segmented into words from the dictionary?
 *
 * Example: s="leetcode", wordDict=["leet","code"] → true
 *          s="catsandog", wordDict=["cats","dog","sand","and","cat"] → false
 * ============================================================
 */
public class WordBreak {

    // ── Approach 1: Brute Force — Recursion ──────────────────────────
    // Try every prefix; if it's a word, recurse on the suffix.
    // Time: O(2^n)  |  Space: O(n)
    public boolean wordBreakBrute(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        return helper(s, dict, 0);
    }
    private boolean helper(String s, Set<String> dict, int start) {
        if (start == s.length()) return true;
        for (int end = start + 1; end <= s.length(); end++)
            if (dict.contains(s.substring(start, end)) && helper(s, dict, end))
                return true;
        return false;
    }

    // ── Approach 2: Better — Memoization ─────────────────────────────
    // Time: O(n²)  |  Space: O(n)
    public boolean wordBreakMemo(String s, List<String> wordDict) {
        return memoHelper(s, new HashSet<>(wordDict), 0, new Boolean[s.length()]);
    }
    private boolean memoHelper(String s, Set<String> dict, int start, Boolean[] memo) {
        if (start == s.length()) return true;
        if (memo[start] != null) return memo[start];
        for (int end = start + 1; end <= s.length(); end++)
            if (dict.contains(s.substring(start, end)) && memoHelper(s, dict, end, memo))
                return memo[start] = true;
        return memo[start] = false;
    }

    // ── Approach 3: Optimal — Bottom-Up DP ───────────────────────────
    // dp[i] = can s[0..i-1] be segmented?
    // dp[0] = true (empty string).
    // Time: O(n²)  |  Space: O(n)
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++)
            for (int j = 0; j < i; j++)
                if (dp[j] && dict.contains(s.substring(j, i))) { dp[i] = true; break; }
        return dp[s.length()];
    }
}
