package com.dsa.companies.agoda;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================
 *  LC #1209 — Remove All Adjacent Duplicates in String II [MEDIUM]
 * ============================================================
 * Given string s and integer k, repeatedly remove groups of k
 * identical adjacent characters until no more removals are possible.
 * Return the final string.
 *
 * Example:
 *  Input : s="deeedbbcccbdaa", k=3
 *  Output: "aa"
 *
 * Constraints:
 *  1 <= s.length <= 10^5
 *  2 <= k <= 10^4
 *  s consists of lowercase English letters.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Use a stack of [character, count] pairs.
 * When count reaches k, pop (remove those k chars).
 * This handles chain reactions automatically (cascading removal).
 *
 * TRICK: Store (char, count) pairs in a stack — avoids rebuilding
 * the string from scratch after each removal.
 *
 * PATTERN: Stack with frequency tracking for adjacent duplicate removal.
 * ============================================================
 */
public class P1209RemoveAdjacentDuplicatesII {

    // ── APPROACH 1: Brute Force — Repeated Scanning ──────────────────
    // Repeatedly scan and remove groups until no change.
    // Time : O(n²/k)  |  Space: O(n)
    public String removeDuplicatesBrute(String s, int k) {
        StringBuilder sb = new StringBuilder(s);
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = 0; i <= sb.length() - k; ) {
                int j = i;
                while (j < sb.length() && sb.charAt(j) == sb.charAt(i)) j++;
                if (j - i >= k) {
                    sb.delete(i, i + k);
                    changed = true;
                } else {
                    i = j;
                }
            }
        }
        return sb.toString();
    }

    // ── APPROACH 2: Optimal — Stack with (char, count) pairs ─────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: int[][] stack stores [charCode, count]. Pop when count == k.
    public String removeDuplicates(String s, int k) {
        // Stack stores [character (as int), count]
        int[][] stack = new int[s.length()][2];
        int top = -1;

        for (char c : s.toCharArray()) {
            if (top >= 0 && stack[top][0] == c) {
                stack[top][1]++;             // Same char, increment count
                if (stack[top][1] == k) top--; // Reached k → remove
            } else {
                stack[++top][0] = c;         // New character
                stack[top][1] = 1;
            }
        }

        // Rebuild string from stack
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= top; i++) {
            for (int j = 0; j < stack[i][1]; j++) {
                sb.append((char) stack[i][0]);
            }
        }
        return sb.toString();
    }

    // ── APPROACH 3: Two Pointer / Count Array ────────────────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: Use a count[] array parallel to char array.
    public String removeDuplicatesCountArray(String s, int k) {
        char[] arr = s.toCharArray();
        int[] count = new int[arr.length];
        int i = 0; // Write pointer

        for (char c : s.toCharArray()) {
            arr[i] = c;
            count[i] = (i > 0 && arr[i - 1] == c) ? count[i - 1] + 1 : 1;
            if (count[i] == k) i -= k; // Remove k characters
            i++;
        }
        return new String(arr, 0, i);
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1209RemoveAdjacentDuplicatesII sol = new P1209RemoveAdjacentDuplicatesII();
        System.out.println(sol.removeDuplicates("deeedbbcccbdaa", 3)); // "aa"
        System.out.println(sol.removeDuplicates("pbbcggttciiippooaais", 2)); // "ps"
        System.out.println(sol.removeDuplicatesCountArray("deeedbbcccbdaa", 3)); // "aa"
    }
}
