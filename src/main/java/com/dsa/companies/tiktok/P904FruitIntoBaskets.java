package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #904 — Fruit Into Baskets                             [MEDIUM]
 * ============================================================
 * You are visiting a row of fruit trees represented by `fruits[i]`
 * (the type of fruit at tree i). You have exactly 2 baskets, each can
 * hold only ONE type of fruit (unlimited quantity of that type). You
 * must pick fruit from consecutive trees starting anywhere and moving
 * right, stopping at the first tree whose fruit type doesn't fit in
 * either basket. Return the max number of fruits you can pick.
 *
 * Example:
 *  Input : fruits = [1,2,1]
 *  Output: 3   (pick all — only 2 distinct types)
 *
 * Constraints:
 *  1 <= fruits.length <= 10^5
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: strip away the fruit-basket flavor text and this is
 * exactly "longest substring/subarray with AT MOST K distinct
 * elements", with K fixed at 2 (two baskets == two allowed distinct
 * fruit types). Recognizing that reduction is the entire trick —
 * once you see it, it's the standard shrinking sliding window.
 * ============================================================
 */
public class P904FruitIntoBaskets {

    // ── APPROACH 1: Brute Force — every subarray, count distinct ───────
    // Time : O(n^2)  |  Space: O(n) for the per-subarray distinct-count set
    public int totalFruitBruteForce(int[] fruits) {
        int n = fruits.length, best = 0;
        for (int i = 0; i < n; i++) {
            Set<Integer> types = new HashSet<>();
            for (int j = i; j < n; j++) {
                types.add(fruits[j]);
                if (types.size() > 2) break;
                best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }

    // ── APPROACH 2 (optimal): Sliding window, at most 2 distinct ───────
    // Time : O(n)  |  Space: O(1) (map holds at most 3 keys at any time)
    // TRICK: maintain a window with a frequency map of fruit type ->
    // last-seen count; whenever the map grows past 2 distinct keys,
    // shrink from the left until it's back to <= 2. Track the max
    // window length seen.
    public int totalFruitOptimal(int[] fruits) {
        Map<Integer, Integer> basketCount = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < fruits.length; right++) {
            basketCount.merge(fruits[right], 1, Integer::sum);
            while (basketCount.size() > 2) {
                int leftType = fruits[left];
                basketCount.merge(leftType, -1, Integer::sum);
                if (basketCount.get(leftType) == 0) basketCount.remove(leftType);
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P904FruitIntoBaskets sol = new P904FruitIntoBaskets();
        System.out.println(sol.totalFruitBruteForce(new int[]{1, 2, 1}));          // 3
        System.out.println(sol.totalFruitOptimal(new int[]{1, 2, 1}));             // 3

        System.out.println(sol.totalFruitBruteForce(new int[]{0, 1, 2, 2}));       // 3
        System.out.println(sol.totalFruitOptimal(new int[]{0, 1, 2, 2}));          // 3

        System.out.println(sol.totalFruitBruteForce(new int[]{1, 2, 3, 2, 2}));    // 4
        System.out.println(sol.totalFruitOptimal(new int[]{1, 2, 3, 2, 2}));       // 4

        int[] big = {3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4};
        System.out.println(sol.totalFruitBruteForce(big)); // 5
        System.out.println(sol.totalFruitOptimal(big));    // 5
    }
}
