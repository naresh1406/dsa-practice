package com.dsa.companies.noon;

/**
 * ============================================================
 *  LC #5 — Longest Palindromic Substring                 [MEDIUM]
 * ============================================================
 * Given a string s, return the longest substring of s that is a
 * palindrome.
 *
 * Example:
 *  Input : s="babad"
 *  Output: "bab" (or "aba" — both valid)
 *
 * Constraints:
 *  1 <= s.length <= 1000
 *  s consists of digits and English letters
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: A palindrome is defined by its CENTER. A string of
 * length n has 2n-1 possible centers (n single-character centers for
 * odd-length palindromes, n-1 between-character centers for
 * even-length ones). Instead of checking all O(n^2) substrings, we
 * can check all O(n) centers and "expand outward" — this is the
 * single trick that turns O(n^3) brute force into O(n^2) optimal
 * (without resorting to Manacher's).
 *
 * TRICK 1 (DP): isPalindrome[i][j] = (s[i]==s[j]) AND isPalindrome[i+1][j-1].
 * Fill by increasing substring length so the smaller subproblem is
 * always ready. O(n^2) time AND space.
 *
 * TRICK 2 (Expand Around Center): For every center (i,i) and (i,i+1),
 * expand left/right while characters match. O(n^2) time, O(1) extra
 * space — strictly better than the DP table since we never store the
 * whole table, just the current best window.
 *
 * TRICK 3 (Manacher's Algorithm, bonus): Reuses previously computed
 * palindrome radii via a mirror trick around the center of the
 * current rightmost palindrome to skip redundant comparisons,
 * achieving O(n). Rarely required in interviews but worth knowing the
 * NAME and the headline idea: "don't re-expand from scratch when a
 * mirrored center already tells you a lower bound on the radius."
 * ============================================================
 */
public class P5LongestPalindromicSubstring {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Time : O(n^3)  |  Space: O(1)
    public String longestPalindromeBrute(String s) {
        String best = "";
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                String sub = s.substring(i, j + 1);
                if (isPalindrome(sub) && sub.length() > best.length()) best = sub;
            }
        }
        return best;
    }

    private boolean isPalindrome(String str) {
        int lo = 0, hi = str.length() - 1;
        while (lo < hi) if (str.charAt(lo++) != str.charAt(hi--)) return false;
        return true;
    }

    // ── APPROACH 2: Dynamic Programming ───────────────────────────────
    // Time : O(n^2)  |  Space: O(n^2)
    // TRICK: Build palindromes bottom-up from length 1 -> length n,
    // reusing the answer for the inner substring.
    public String longestPalindromeDP(String s) {
        int n = s.length();
        if (n == 0) return "";
        boolean[][] dp = new boolean[n][n];
        int start = 0, maxLen = 1;

        for (int i = 0; i < n; i++) dp[i][i] = true;

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                boolean innerOk = (len == 2) || dp[i + 1][j - 1];
                if (s.charAt(i) == s.charAt(j) && innerOk) {
                    dp[i][j] = true;
                    if (len > maxLen) { start = i; maxLen = len; }
                }
            }
        }
        return s.substring(start, start + maxLen);
    }

    // ── APPROACH 3: Expand Around Center (Optimal, no extra table) ────
    // Time : O(n^2)  |  Space: O(1)
    // TRICK: Every palindrome has a center; try all 2n-1 centers and
    // grow outward while it still matches.
    public String longestPalindrome(String s) {
        if (s == null || s.isEmpty()) return "";
        int start = 0, end = 0;
        for (int center = 0; center < s.length(); center++) {
            int[] odd = expand(s, center, center);       // single-char center
            int[] even = expand(s, center, center + 1);  // between-char center
            if (odd[1] - odd[0] > end - start) { start = odd[0]; end = odd[1]; }
            if (even[1] - even[0] > end - start) { start = even[0]; end = even[1]; }
        }
        return s.substring(start, end + 1);
    }

    // returns [leftBound, rightBound] of the widest palindrome centered at (left,right)
    private int[] expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return new int[]{left + 1, right - 1};
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P5LongestPalindromicSubstring sol = new P5LongestPalindromicSubstring();

        System.out.println(sol.longestPalindrome("babad"));     // "bab" or "aba"
        System.out.println(sol.longestPalindromeDP("babad"));   // "bab" or "aba"
        System.out.println(sol.longestPalindromeBrute("babad")); // "bab" or "aba"

        System.out.println(sol.longestPalindrome("cbbd"));      // "bb"
        System.out.println(sol.longestPalindrome("a"));         // "a"
        System.out.println(sol.longestPalindrome("ac"));        // "a" or "c"
    }
}
