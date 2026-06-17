package com.dsa.companies.agoda;

import java.util.*;

/**
 * ============================================================
 *  LC #726 — Number of Atoms                              [HARD]
 * ============================================================
 * Given a string formula representing a chemical formula, return the
 * count of each atom. The output is formatted as a string with atoms
 * in sorted order followed by their count (count of 1 is omitted).
 *
 * Example:
 *  Input : "K4(ON(SO3)2)2"
 *  Output: "K4N2O14S4"
 *
 * Constraints:
 *  1 <= formula.length <= 1000
 *  formula consists of English letters, digits, '(', ')'.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Use a STACK of maps. When we see '(', push a new map.
 * When we see ')', pop the map, multiply counts by the number after ')',
 * and merge into the map below.
 *
 * TRICK: Parse characters one by one:
 *  - Uppercase letter → start of element name
 *  - Lowercase letter → continuation of element name
 *  - Digit → count for element or multiplier for ')'
 *  - '(' → push new map
 *  - ')' → pop, multiply, merge
 *
 * PATTERN: Stack-based expression parsing.
 * ============================================================
 */
public class P726NumberOfAtoms {

    // ── APPROACH 1: Brute Force / Recursive ──────────────────────────
    // Recursively parse sub-formulas.
    // Time : O(n²)  |  Space: O(n)  (string operations are expensive)
    public String countOfAtomsBrute(String formula) {
        int[] idx = {0};
        Map<String, Integer> map = parseHelper(formula, idx);
        StringBuilder sb = new StringBuilder();
        List<String> keys = new ArrayList<>(map.keySet());
        Collections.sort(keys);
        for (String key : keys) {
            sb.append(key);
            if (map.get(key) > 1) sb.append(map.get(key));
        }
        return sb.toString();
    }

    private Map<String, Integer> parseHelper(String formula, int[] idx) {
        Map<String, Integer> map = new TreeMap<>();
        while (idx[0] < formula.length() && formula.charAt(idx[0]) != ')') {
            if (formula.charAt(idx[0]) == '(') {
                idx[0]++; // skip '('
                Map<String, Integer> inner = parseHelper(formula, idx);
                idx[0]++; // skip ')'
                int num = 0;
                while (idx[0] < formula.length() && Character.isDigit(formula.charAt(idx[0]))) {
                    num = num * 10 + (formula.charAt(idx[0]++) - '0');
                }
                if (num == 0) num = 1;
                for (Map.Entry<String, Integer> e : inner.entrySet()) {
                    map.merge(e.getKey(), e.getValue() * num, Integer::sum);
                }
            } else if (Character.isUpperCase(formula.charAt(idx[0]))) {
                StringBuilder elem = new StringBuilder();
                elem.append(formula.charAt(idx[0]++));
                while (idx[0] < formula.length() && Character.isLowerCase(formula.charAt(idx[0]))) {
                    elem.append(formula.charAt(idx[0]++));
                }
                int num = 0;
                while (idx[0] < formula.length() && Character.isDigit(formula.charAt(idx[0]))) {
                    num = num * 10 + (formula.charAt(idx[0]++) - '0');
                }
                if (num == 0) num = 1;
                map.merge(elem.toString(), num, Integer::sum);
            }
        }
        return map;
    }

    // ── APPROACH 2: Optimal — Stack-Based Iterative ──────────────────
    // Time : O(n log n)  |  Space: O(n)
    // TRICK: Stack of maps. '(' pushes new map, ')' pops and multiplies.
    public String countOfAtoms(String formula) {
        Deque<Map<String, Integer>> stack = new ArrayDeque<>();
        stack.push(new TreeMap<>());
        int i = 0, n = formula.length();

        while (i < n) {
            char c = formula.charAt(i);
            if (c == '(') {
                stack.push(new TreeMap<>());
                i++;
            } else if (c == ')') {
                i++;
                // Read the multiplier
                int num = 0;
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    num = num * 10 + (formula.charAt(i++) - '0');
                }
                if (num == 0) num = 1;
                // Pop and merge into parent map
                Map<String, Integer> top = stack.pop();
                for (Map.Entry<String, Integer> e : top.entrySet()) {
                    stack.peek().merge(e.getKey(), e.getValue() * num, Integer::sum);
                }
            } else if (Character.isUpperCase(c)) {
                // Parse element name
                StringBuilder elem = new StringBuilder();
                elem.append(formula.charAt(i++));
                while (i < n && Character.isLowerCase(formula.charAt(i))) {
                    elem.append(formula.charAt(i++));
                }
                // Parse count
                int num = 0;
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    num = num * 10 + (formula.charAt(i++) - '0');
                }
                if (num == 0) num = 1;
                stack.peek().merge(elem.toString(), num, Integer::sum);
            }
        }

        // Build result string
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> e : stack.peek().entrySet()) {
            sb.append(e.getKey());
            if (e.getValue() > 1) sb.append(e.getValue());
        }
        return sb.toString();
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P726NumberOfAtoms sol = new P726NumberOfAtoms();
        System.out.println(sol.countOfAtoms("H2O"));           // H2O
        System.out.println(sol.countOfAtoms("Mg(OH)2"));       // H2MgO2
        System.out.println(sol.countOfAtoms("K4(ON(SO3)2)2")); // K4N2O14S4
    }
}
