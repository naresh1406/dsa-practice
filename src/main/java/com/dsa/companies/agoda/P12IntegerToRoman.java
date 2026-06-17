package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #12 — Integer to Roman                              [MEDIUM]
 * ============================================================
 * Given an integer, convert it to a Roman numeral.
 * Roman numeral rules (subtractive notation):
 *  I=1, V=5, X=10, L=50, C=100, D=500, M=1000
 *  IV=4, IX=9, XL=40, XC=90, CD=400, CM=900
 *
 * Example:
 *  Input : num = 3749
 *  Output: "MMMDCCXLIX"
 *
 * Constraints:
 *  1 <= num <= 3999
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Greedy — use the largest possible symbol at each step.
 * Predefine all 13 value-symbol pairs including the 6 subtractive cases.
 *
 * TRICK: Store ALL 13 pairs (including IV, IX, XL, XC, CD, CM) in
 * descending order. Greedily subtract max fitting value and append symbol.
 *
 * TRICK 2 (Digit-by-digit): Use lookup tables for each digit position
 * (ones, tens, hundreds, thousands) — 4 arrays of 10 strings each.
 * ============================================================
 */
public class P12IntegerToRoman {

    // ── APPROACH 1: Greedy with Value-Symbol Table ────────────────────
    // Time : O(1) — bounded by the number of symbols (max ~15 chars)
    // Space: O(1)
    private static final int[] VALUES    = {1000,900,500,400,100,90,50,40,10,9,5,4,1};
    private static final String[] SYMBOLS = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};

    public String intToRoman(int num) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < VALUES.length && num > 0; i++) {
            while (num >= VALUES[i]) {
                sb.append(SYMBOLS[i]);
                num -= VALUES[i];
            }
        }
        return sb.toString();
    }

    // ── APPROACH 2: Digit-by-Digit Lookup ────────────────────────────
    // Time : O(1)  |  Space: O(1)
    // TRICK: Each digit position has its own set of symbols.
    public String intToRomanDigit(int num) {
        String[] thousands = {"", "M", "MM", "MMM"};
        String[] hundreds  = {"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"};
        String[] tens      = {"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"};
        String[] ones      = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};

        return thousands[num / 1000] +
               hundreds[(num % 1000) / 100] +
               tens[(num % 100) / 10] +
               ones[num % 10];
    }

    // ── APPROACH 3: Brute Force — Repeated Subtraction ───────────────
    // Time : O(num)  |  Space: O(1) — very slow for large num
    public String intToRomanBrute(int num) {
        StringBuilder sb = new StringBuilder();
        while (num >= 1000) { sb.append('M'); num -= 1000; }
        while (num >= 900)  { sb.append("CM"); num -= 900; }
        while (num >= 500)  { sb.append('D'); num -= 500; }
        while (num >= 400)  { sb.append("CD"); num -= 400; }
        while (num >= 100)  { sb.append('C'); num -= 100; }
        while (num >= 90)   { sb.append("XC"); num -= 90; }
        while (num >= 50)   { sb.append('L'); num -= 50; }
        while (num >= 40)   { sb.append("XL"); num -= 40; }
        while (num >= 10)   { sb.append('X'); num -= 10; }
        while (num >= 9)    { sb.append("IX"); num -= 9; }
        while (num >= 5)    { sb.append('V'); num -= 5; }
        while (num >= 4)    { sb.append("IV"); num -= 4; }
        while (num >= 1)    { sb.append('I'); num -= 1; }
        return sb.toString();
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P12IntegerToRoman sol = new P12IntegerToRoman();
        System.out.println(sol.intToRoman(3749));  // "MMMDCCXLIX"
        System.out.println(sol.intToRoman(58));    // "LVIII"
        System.out.println(sol.intToRoman(1994));  // "MCMXCIV"
        System.out.println(sol.intToRomanDigit(3749)); // "MMMDCCXLIX"
    }
}
