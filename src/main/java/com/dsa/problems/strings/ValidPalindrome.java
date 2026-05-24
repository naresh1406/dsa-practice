package com.dsa.problems.strings;

/**
 * ============================================================
 *  LC #125 — Valid Palindrome                       [EASY]
 * ============================================================
 * After keeping only alphanumeric chars (lowercased), check palindrome.
 *
 * Example: "A man, a plan, a canal: Panama" → true
 * ============================================================
 */
public class ValidPalindrome {

    // ── Approach 1: Brute Force — Build cleaned string ───────────────
    // Filter chars into new string, then compare to its reverse.
    // Time: O(n)  |  Space: O(n)
    public boolean isPalindromeBrute(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray())
            if (Character.isLetterOrDigit(c)) sb.append(Character.toLowerCase(c));
        String clean = sb.toString();
        return clean.equals(new StringBuilder(clean).reverse().toString());
    }

    // ── Approach 2: Optimal — Two Pointers in-place ──────────────────
    // Skip non-alphanumeric chars with two pointers.
    // Time: O(n)  |  Space: O(1)
    public boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left)))  left++;
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right)))
                return false;
            left++; right--;
        }
        return true;
    }
}
