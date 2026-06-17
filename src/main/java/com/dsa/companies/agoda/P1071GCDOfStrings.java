package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #1071 — Greatest Common Divisor of Strings          [EASY]
 * ============================================================
 * For two strings s and t, t divides s if s = t + t + t + ... + t.
 * Given two strings str1 and str2, return the largest string x such
 * that x divides both str1 and str2.
 *
 * Example:
 *  Input : str1="ABCABC", str2="ABC"
 *  Output: "ABC"
 *
 *  Input : str1="ABABAB", str2="ABAB"
 *  Output: "AB"
 *
 * Constraints:
 *  1 <= str1.length, str2.length <= 1000
 *  str1 and str2 consist of uppercase English letters.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: The GCD string must have length = gcd(len1, len2).
 * PROOF: If str1 = t^a and str2 = t^b, then t has length gcd(len1, len2).
 *
 * TRICK: Check if str1 + str2 == str2 + str1. If not, no GCD string exists
 * (the strings must be built from the same repeating unit for concatenation
 * to be commutative). If yes, answer = str1.substring(0, gcd(len1, len2)).
 *
 * VERIFICATION: This property holds because if a common divisor t exists,
 * both strings are powers of t, making concatenation commutative.
 * ============================================================
 */
public class P1071GCDOfStrings {

    // ── APPROACH 1: Brute Force — Try All Possible Divisors ───────────
    // Time : O((m+n) * min(m,n))  |  Space: O(min(m,n))
    public String gcdOfStringsBrute(String str1, String str2) {
        int len1 = str1.length(), len2 = str2.length();
        String result = "";
        // Try all lengths from 1 to min(len1, len2)
        for (int len = 1; len <= Math.min(len1, len2); len++) {
            if (len1 % len == 0 && len2 % len == 0) {
                String candidate = str1.substring(0, len);
                if (divides(candidate, str1) && divides(candidate, str2)) {
                    result = candidate; // Keep updating with largest valid
                }
            }
        }
        return result;
    }

    private boolean divides(String t, String s) {
        if (s.length() % t.length() != 0) return false;
        int k = s.length() / t.length();
        return t.repeat(k).equals(s);
    }

    // ── APPROACH 2: Optimal — GCD of Lengths + Concatenation Check ───
    // Time : O(m+n)  |  Space: O(m+n)
    // TRICK: str1+str2 == str2+str1 ↔ GCD string exists.
    public String gcdOfStrings(String str1, String str2) {
        // If they share a common divisor, concatenation must be commutative
        if (!(str1 + str2).equals(str2 + str1)) return "";
        // GCD string has length = gcd of both lengths
        int gcdLen = gcd(str1.length(), str2.length());
        return str1.substring(0, gcdLen);
    }

    // Euclidean algorithm for integer GCD
    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1071GCDOfStrings sol = new P1071GCDOfStrings();
        System.out.println(sol.gcdOfStrings("ABCABC", "ABC"));    // "ABC"
        System.out.println(sol.gcdOfStrings("ABABAB", "ABAB"));   // "AB"
        System.out.println(sol.gcdOfStrings("LEET", "CODE"));     // ""
        System.out.println(sol.gcdOfStrings("ABCDEF", "ABC"));    // ""
    }
}
