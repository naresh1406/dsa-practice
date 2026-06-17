package com.dsa.companies.agoda;

import java.util.PriorityQueue;

/**
 * ============================================================
 *  LC #767 — Reorganize String                            [MEDIUM]
 * ============================================================
 * Given a string s, rearrange the characters so that no two adjacent
 * characters are the same. Return any valid rearrangement, or "" if impossible.
 *
 * Example:
 *  Input : s = "aab"
 *  Output: "aba"
 *
 * Constraints:
 *  1 <= s.length <= 500
 *  s consists of lowercase English letters.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * IMPOSSIBILITY CHECK: If max frequency > ceil(n/2), return "".
 * (One character would dominate even if placed at every other position.)
 *
 * KEY INSIGHT (Greedy + MaxHeap): Always place the most frequent remaining
 * character. Use a max-heap. After placing a character, it must "rest"
 * (can't be placed again until another character is placed between).
 *
 * KEY INSIGHT (Interleaving): Place all characters at even indices first,
 * then odd indices, prioritizing the most frequent character.
 * This avoids heap overhead.
 *
 * TRICK (Interleaving O(n)): Count frequencies. Find the most frequent char.
 * Place it at positions 0, 2, 4, ... then continue with remaining chars.
 * ============================================================
 */
public class P767ReorganizeString {

    // ── APPROACH 1: Greedy with Max-Heap ─────────────────────────────
    // Time : O(n log 26) = O(n)  |  Space: O(26) = O(1)
    public String reorganizeStringHeap(String s) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) freq[c - 'a']++;

        // Max-heap: [freq, char]
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) pq.offer(new int[]{freq[i], i});
        }

        StringBuilder sb = new StringBuilder();
        while (pq.size() >= 2) {
            int[] first = pq.poll();
            int[] second = pq.poll();
            sb.append((char) ('a' + first[1]));
            sb.append((char) ('a' + second[1]));
            if (--first[0] > 0) pq.offer(first);
            if (--second[0] > 0) pq.offer(second);
        }
        if (!pq.isEmpty()) {
            if (pq.peek()[0] > 1) return ""; // More than 1 remaining — impossible
            sb.append((char) ('a' + pq.peek()[1]));
        }
        return sb.toString();
    }

    // ── APPROACH 2: Optimal — Interleaving (No Heap) ─────────────────
    // Time : O(n)  |  Space: O(26) = O(1)
    // TRICK: Find max freq char, place at even indices. Fill rest sequentially.
    public String reorganizeString(String s) {
        int n = s.length();
        int[] freq = new int[26];
        int maxFreq = 0, maxChar = 0;

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
            if (freq[c - 'a'] > maxFreq) {
                maxFreq = freq[c - 'a'];
                maxChar = c - 'a';
            }
        }

        // Impossibility: most frequent char can't fit without adjacency
        if (maxFreq > (n + 1) / 2) return "";

        char[] result = new char[n];
        int idx = 0;

        // Place maxChar at all even positions first
        while (freq[maxChar] > 0) {
            result[idx] = (char) ('a' + maxChar);
            idx += 2;
            freq[maxChar]--;
        }

        // Place remaining characters
        for (int i = 0; i < 26; i++) {
            while (freq[i] > 0) {
                if (idx >= n) idx = 1; // Wrap to odd positions
                result[idx] = (char) ('a' + i);
                idx += 2;
                freq[i]--;
            }
        }
        return new String(result);
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P767ReorganizeString sol = new P767ReorganizeString();
        System.out.println(sol.reorganizeString("aab"));   // "aba"
        System.out.println(sol.reorganizeString("aaab"));  // ""
        System.out.println(sol.reorganizeString("aabb"));  // "abab" or "baba"
        System.out.println(sol.reorganizeString("vvvlo")); // "vlvov" or similar
    }
}
