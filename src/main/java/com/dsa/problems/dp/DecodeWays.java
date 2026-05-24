package com.dsa.problems.dp;

import java.util.HashMap;

/**
 * ============================================================
 *  LC #91 — Decode Ways                             [MEDIUM]
 * ============================================================
 * 'A'=1, 'B'=2, ..., 'Z'=26. Count decoding ways of a digit string.
 *
 * Example: "12" → 2 ("AB" or "L")  |  "226" → 3  |  "06" → 0
 * ============================================================
 */
public class DecodeWays {

    // ── Approach 1: Brute Force — Recursion ──────────────────────────
    // At each position take 1 or 2 digits and recurse.
    // Time: O(2^n)  |  Space: O(n)
    public int numDecodingsBrute(String s) {
        return decode(s, 0);
    }
    private int decode(String s, int i) {
        if (i == s.length()) return 1;
        if (s.charAt(i) == '0') return 0;
        int ways = decode(s, i + 1); // take one digit
        if (i + 1 < s.length()) {
            int two = Integer.parseInt(s.substring(i, i + 2));
            if (two <= 26) ways += decode(s, i + 2); // take two digits
        }
        return ways;
    }

    // ── Approach 2: Better — Memoization ─────────────────────────────
    // Time: O(n)  |  Space: O(n)
    public int numDecodingsMemo(String s) {
        return decodeMemo(s, 0, new HashMap<>());
    }
    private int decodeMemo(String s, int i, HashMap<Integer,Integer> memo) {
        if (i == s.length()) return 1;
        if (s.charAt(i) == '0') return 0;
        if (memo.containsKey(i)) return memo.get(i);
        int ways = decodeMemo(s, i + 1, memo);
        if (i + 1 < s.length() && Integer.parseInt(s.substring(i, i + 2)) <= 26)
            ways += decodeMemo(s, i + 2, memo);
        memo.put(i, ways);
        return ways;
    }

    // ── Approach 3: Optimal — Bottom-Up DP (O(1) space) ──────────────
    // dp[i] = number of ways to decode s[i..n-1].
    // Time: O(n)  |  Space: O(1)
    public int numDecodings(String s) {
        int n = s.length(), dp1 = 1, dp2 = 0;
        // dp1 = dp[i+1], dp2 = dp[i+2]
        for (int i = n - 1; i >= 0; i--) {
            int curr = s.charAt(i) == '0' ? 0 : dp1;
            if (i + 1 < n) {
                int two = Integer.parseInt(s.substring(i, i + 2));
                if (two >= 10 && two <= 26) curr += dp2; // 10-26 only (no leading zeros)
            }
            dp2 = dp1; dp1 = curr;
        }
        return dp1;
    }
}
