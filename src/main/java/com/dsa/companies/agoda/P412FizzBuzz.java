package com.dsa.companies.agoda;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * ============================================================
 *  LC #412 — Fizz Buzz                                     [EASY]
 * ============================================================
 * Given n, return a string array where:
 *  - answer[i] == "FizzBuzz" if i is divisible by 3 and 5.
 *  - answer[i] == "Fizz" if i is divisible by 3 only.
 *  - answer[i] == "Buzz" if i is divisible by 5 only.
 *  - answer[i] == i as string otherwise.
 * (1-indexed, so i goes from 1 to n)
 *
 * Example:
 *  Input : n=15
 *  Output: ["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz",
 *           "11","Fizz","13","14","FizzBuzz"]
 *
 * Constraints:
 *  1 <= n <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Check divisibility by 15 (FizzBuzz) BEFORE 3 and 5
 * to avoid redundant checks. Or use string concatenation trick.
 *
 * TRICK (Concatenation): Build result string by appending "Fizz" if
 * divisible by 3, then "Buzz" if divisible by 5. If result is empty,
 * use the number. Easily extensible to more rules (e.g., "Jazz" for 7).
 *
 * TRICK 2 (Map-based): Use a LinkedHashMap of {divisor → word} for
 * fully configurable FizzBuzz with any number of rules.
 * ============================================================
 */
public class P412FizzBuzz {

    // ── APPROACH 1: Simple Conditionals ──────────────────────────────
    // Time : O(n)  |  Space: O(n) for output
    public List<String> fizzBuzzSimple(int n) {
        List<String> result = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0)     result.add("FizzBuzz");
            else if (i % 3 == 0) result.add("Fizz");
            else if (i % 5 == 0) result.add("Buzz");
            else                 result.add(String.valueOf(i));
        }
        return result;
    }

    // ── APPROACH 2: Concatenation (Extensible) ────────────────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: Build string by concatenating words. Scales to any ruleset.
    public List<String> fizzBuzz(int n) {
        List<String> result = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            StringBuilder sb = new StringBuilder();
            if (i % 3 == 0) sb.append("Fizz");
            if (i % 5 == 0) sb.append("Buzz");
            if (sb.length() == 0) sb.append(i);
            result.add(sb.toString());
        }
        return result;
    }

    // ── APPROACH 3: Map-Based (Fully Configurable) ────────────────────
    // Time : O(n * m) where m = number of rules  |  Space: O(n)
    // TRICK: LinkedHashMap preserves rule order. Add "Bazz" for 7? One line.
    public List<String> fizzBuzzMap(int n) {
        Map<Integer, String> rules = new LinkedHashMap<>();
        rules.put(3, "Fizz");
        rules.put(5, "Buzz");
        // rules.put(7, "Bazz"); // Easily extensible!

        List<String> result = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<Integer, String> entry : rules.entrySet()) {
                if (i % entry.getKey() == 0) sb.append(entry.getValue());
            }
            if (sb.length() == 0) sb.append(i);
            result.add(sb.toString());
        }
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P412FizzBuzz sol = new P412FizzBuzz();
        System.out.println(sol.fizzBuzz(15));
        // [1,2,Fizz,4,Buzz,Fizz,7,8,Fizz,Buzz,11,Fizz,13,14,FizzBuzz]
        System.out.println(sol.fizzBuzzMap(15));
        // Same output
    }
}
