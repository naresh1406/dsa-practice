package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #2734 — Lexicographically Smallest String After Substring Operation [MEDIUM]
 * ============================================================
 * Given a string s of lowercase English letters, perform the following
 * operation EXACTLY ONCE: choose any non-empty substring and replace
 * each character with its predecessor ('b' → 'a', 'z' → 'y', etc.).
 * Return the lexicographically smallest string after the operation.
 *
 * Example:
 *  Input : s = "cbabc"
 *  Output: "baabc"
 *  Explanation: Apply to substring "cb" → "ba", result "baabc"
 *
 * Constraints:
 *  1 <= s.length <= 3*10^5
 *  s consists of lowercase English letters.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: To get the smallest result, we want to decrement
 * as many non-'a' characters as possible, starting from the leftmost one.
 *
 * TRICK: Greedy scan:
 *  1. Skip leading 'a' characters (decrementing 'a' wraps to 'z' — bad!).
 *  2. Decrement all consecutive non-'a' characters.
 *  3. Stop before 'a' (don't decrement 'a' characters mid-string).
 *
 * EDGE CASE: If the entire string is 'a's, we must perform the operation
 * anyway. Apply to the last character: 'a' → 'z' (forced worst case).
 * Wait — the constraint says exactly one operation on a NON-EMPTY substring.
 * If all 'a': operate on last char → "...z" but that's worse. Actually,
 * let's reconsider: if all 'a's, we have to change something → best to
 * change just the last 'a' to 'z'... Actually, if all a's, we must choose
 * some substring; any change makes it worse. But the key insight from the
 * greedy is: find the first non-'a', decrement until hitting 'a' or end.
 *
 * NOTE: If there are no 'a' characters, decrement all characters (full string).
 * ============================================================
 */
public class P2734LexicographicallySmallestString {

    // ── APPROACH 1: Brute Force — Try All Substrings ──────────────────
    // Time : O(n²)  |  Space: O(n)
    public String smallestStringBrute(String s) {
        String result = s;
        char[] arr = s.toCharArray();
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                // Apply operation to s[i..j]
                char[] temp = arr.clone();
                for (int k = i; k <= j; k++) {
                    temp[k] = (char) (temp[k] == 'a' ? 'z' : temp[k] - 1);
                }
                String candidate = new String(temp);
                if (candidate.compareTo(result) < 0) result = candidate;
            }
        }
        return result;
    }

    // ── APPROACH 2: Optimal — Greedy O(n) ────────────────────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: Skip leading 'a's, decrement consecutive non-'a' characters,
    //        stop when hitting next 'a'. This minimizes the string greedily.
    public String smallestString(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        int i = 0;

        // Skip all leading 'a' characters (decrementing 'a' → 'z' is bad)
        while (i < n && arr[i] == 'a') i++;

        // Edge case: entire string is 'a's → must change last char
        // (operation is mandatory; change 'a'→'z' for last char only — forced)
        if (i == n) {
            arr[n - 1] = 'z';
            return new String(arr);
        }

        // Decrement all consecutive non-'a' characters starting from i
        while (i < n && arr[i] != 'a') {
            arr[i]--;
            i++;
        }

        return new String(arr);
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P2734LexicographicallySmallestString sol = new P2734LexicographicallySmallestString();
        System.out.println(sol.smallestString("cbabc"));  // "baabc"
        System.out.println(sol.smallestString("acbbc"));  // "abaac"
        System.out.println(sol.smallestString("leetcode")); // "kddsbncd" → first non-a
        System.out.println(sol.smallestString("aaa"));    // "aaz" (forced)
        System.out.println(sol.smallestString("aa"));     // "az"
    }
}
