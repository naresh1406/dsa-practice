package com.dsa.companies.tiktok;

/**
 * ============================================================
 *  LC #43 — Multiply Strings                              [MEDIUM]
 * ============================================================
 * Given two non-negative integers num1 and num2 represented as
 * strings, return the product, also as a string. You must not use
 * BigInteger or convert the inputs directly to integer types
 * (they can be arbitrarily large).
 *
 * Example:
 *  Input : num1 = "123", num2 = "456"
 *  Output: "56088"
 *
 * Constraints:
 *  1 <= num1.length, num2.length <= 200
 *  num1 and num2 consist of digits only, no leading zero (unless
 *  the number itself is "0")
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * WHY NOT JUST PARSE TO long/BigInteger: with up to 200 digits per
 * operand, the product can have up to 400 digits — this overflows
 * every primitive numeric type, and the problem explicitly disallows
 * using BigInteger (it exists precisely to test manual big-number
 * arithmetic).
 *
 * KEY INSIGHT (position mapping): when multiplying digit num1[i]
 * (0-indexed from the LEFT, i.e. most-significant-first) by digit
 * num2[j], the resulting partial product ALWAYS lands at positions
 * i+j and i+j+1 in the final result array (which has exactly
 * n1+n2 digit slots). Specifically:
 *   product = num1[i] * num2[j]
 *   result[i+j]   += product / 10   (carries into the more-significant slot)
 *   result[i+j+1] += product % 10   (lands in the less-significant slot)
 * This lets you accumulate ALL partial products directly into one
 * fixed-size int array with a single pass over every (i,j) pair,
 * instead of building n2 separate shifted partial-product strings
 * and repeatedly string-adding them together.
 * ============================================================
 */
public class P43MultiplyStrings {

    // ── APPROACH 1: Brute Force — schoolbook multiplication via ────────
    //                repeated string addition of shifted partial products
    // Time : O(n*m + m*(n+m))  (m partial products, each added via O(n+m)
    //        string addition)  |  Space: O(n+m) per partial product
    // Multiply num1 by each digit of num2 (right to left), producing a
    // shifted partial product string, then add all partial products
    // together using manual string addition (like adding numbers on paper).
    public String multiplyBruteForce(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";

        String result = "0";
        int shift = 0;
        for (int j = num2.length() - 1; j >= 0; j--) {
            int digit = num2.charAt(j) - '0';
            String partial = multiplyByDigit(num1, digit);
            partial += "0".repeat(shift); // shift left by `shift` zeros
            result = addStrings(result, partial);
            shift++;
        }
        return result;
    }

    private String multiplyByDigit(String num, int digit) {
        if (digit == 0) return "0";
        StringBuilder sb = new StringBuilder();
        int carry = 0;
        for (int i = num.length() - 1; i >= 0; i--) {
            int prod = (num.charAt(i) - '0') * digit + carry;
            sb.append(prod % 10);
            carry = prod / 10;
        }
        if (carry > 0) sb.append(carry);
        return sb.reverse().toString();
    }

    private String addStrings(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1, j = b.length() - 1, carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';
            sb.append(sum % 10);
            carry = sum / 10;
        }
        return sb.reverse().toString();
    }

    // ── APPROACH 2: Optimal — direct position-mapped digit array ───────
    // Time : O(n*m)  |  Space: O(n+m)
    // TRICK: num1[i] * num2[j] always contributes to result[i+j] (carry
    // slot) and result[i+j+1] (units slot) of a fixed-size n+m array —
    // no intermediate strings, no repeated string addition.
    public String multiplyOptimal(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";

        int n1 = num1.length(), n2 = num2.length();
        int[] result = new int[n1 + n2];

        for (int i = n1 - 1; i >= 0; i--) {
            int d1 = num1.charAt(i) - '0';
            for (int j = n2 - 1; j >= 0; j--) {
                int d2 = num2.charAt(j) - '0';
                int mulResultIdx = i + j + 1;
                int carryIdx = i + j;

                int sum = d1 * d2 + result[mulResultIdx];
                result[mulResultIdx] = sum % 10;
                result[carryIdx] += sum / 10;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int digit : result) {
            if (!(sb.length() == 0 && digit == 0)) sb.append(digit); // skip leading zeros
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P43MultiplyStrings sol = new P43MultiplyStrings();

        String[][] tests = {
                {"123", "456"},
                {"2", "3"},
                {"0", "52"},
                {"999", "999"},
                {"123456789", "987654321"},
        };
        String[] expected = {"56088", "6", "0", "998001", "121932631112635269"};

        for (int i = 0; i < tests.length; i++) {
            String a = tests[i][0], b = tests[i][1];
            String bf = sol.multiplyBruteForce(a, b);
            String opt = sol.multiplyOptimal(a, b);
            System.out.printf("%s * %s -> expected=%s bruteForce=%s optimal=%s%n", a, b, expected[i], bf, opt);
        }
    }
}
