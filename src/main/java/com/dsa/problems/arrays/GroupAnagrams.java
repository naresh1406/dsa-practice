package com.dsa.problems.arrays;

import java.util.*;

/**
 * ============================================================
 *  LC #49 — Group Anagrams                          [MEDIUM]
 * ============================================================
 * Group strings that are anagrams of each other.
 *
 * Example: ["eat","tea","tan","ate","nat","bat"]
 *  → [["bat"],["nat","tan"],["ate","eat","tea"]]
 * ============================================================
 */
public class GroupAnagrams {

    // ── Approach 1: Brute Force ──────────────────────────────────────
    // Sort each pair and compare — O(n²·k log k)
    // Time: O(n²·k log k)  |  Space: O(n)
    public List<List<String>> groupAnagramsBrute(String[] strs) {
        boolean[] visited = new boolean[strs.length];
        List<List<String>> result = new ArrayList<>();
        for (int i = 0; i < strs.length; i++) {
            if (visited[i]) continue;
            List<String> group = new ArrayList<>();
            group.add(strs[i]);
            char[] si = strs[i].toCharArray(); Arrays.sort(si);
            for (int j = i + 1; j < strs.length; j++) {
                if (visited[j]) continue;
                char[] sj = strs[j].toCharArray(); Arrays.sort(sj);
                if (Arrays.equals(si, sj)) { group.add(strs[j]); visited[j] = true; }
            }
            result.add(group);
        }
        return result;
    }

    // ── Approach 2: Better — Sort each word as key ───────────────────
    // Time: O(n·k log k)  |  Space: O(n·k)
    public List<List<String>> groupAnagramsSort(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] ca = s.toCharArray(); Arrays.sort(ca);
            map.computeIfAbsent(new String(ca), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }

    // ── Approach 3: Optimal — Frequency array as key ─────────────────
    // Use int[26] count as key — no sorting needed.
    // Time: O(n·k)  |  Space: O(n·k)
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            int[] count = new int[26];
            for (char c : s.toCharArray()) count[c - 'a']++;
            // Build a string key from frequency array e.g. "#1#0#...#2#..."
            StringBuilder sb = new StringBuilder();
            for (int c : count) sb.append('#').append(c);
            map.computeIfAbsent(sb.toString(), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
