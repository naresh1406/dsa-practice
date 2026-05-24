package com.dsa.problems.strings;

import java.util.*;

/**
 * ============================================================
 *  LC #271 — Encode and Decode Strings             [MEDIUM]
 * ============================================================
 * Design an algorithm to encode a list of strings to a single
 * string and decode it back.
 *
 * Example: ["lint","code","love","you"] → encode → decode → same list
 * ============================================================
 */
public class EncodeDecodeStrings {

    // ── Approach 1: Delimiter-based (naive) ──────────────────────────
    // Problem: fails if strings contain the delimiter.

    // ── Approach 2: Escape characters ────────────────────────────────
    // Problem: complex escaping logic.

    // ── Approach 3: Optimal — Length prefix encoding ─────────────────
    // Format each word as: "<length>#<word>"
    // e.g. ["lint","code"] → "4#lint4#code"
    // The '#' after the length acts as a separator that's always parseable.
    // Time: O(n) encode & decode  |  Space: O(n)

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) sb.append(s.length()).append('#').append(s);
        return sb.toString();
    }

    public List<String> decode(String s) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < s.length()) {
            int j = s.indexOf('#', i);          // find the '#' separator
            int len = Integer.parseInt(s.substring(i, j));
            result.add(s.substring(j + 1, j + 1 + len));
            i = j + 1 + len;
        }
        return result;
    }
}
