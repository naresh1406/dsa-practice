package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #1352 — Product of the Last K Numbers                 [MEDIUM]
 * ============================================================
 * Design an algorithm that accepts a stream of integers and retrieves
 * the product of the last k integers of the stream.
 *
 * Implement ProductOfNumbers:
 *  - add(int num): appends num to the stream.
 *  - getProduct(int k): returns the product of the last k numbers.
 *    It is guaranteed getProduct won't be called with k > size of
 *    the stream since the last add(0) (i.e. no zero in the queried
 *    range, otherwise the answer would just be 0 but LC guarantees
 *    this won't be queried across a 0 boundary... actually LC does
 *    allow it and expects 0 back — handled below).
 *
 * Example:
 *  add(3); add(0); add(2); add(5); add(4)
 *  getProduct(2) -> 20  (5*4)
 *  getProduct(3) -> 40  (2*5*4)
 *  getProduct(4) -> 0   (spans the 0 that was added)
 *
 * Constraints:
 *  0 <= num <= 100, 1 <= k <= 4*10^4, at most 4*10^4 calls total
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: range-product queries are exactly range-sum queries in
 * disguise if you work in "prefix product" space instead of "prefix
 * sum" space — getProduct(k) = prefixProduct[n] / prefixProduct[n-k].
 * That's O(1) per query.
 *
 * THE CATCH: division breaks completely if a zero was ever added,
 * because dividing by/through a zero prefix product is undefined
 * (and every prefix product AFTER a zero is also zero, destroying all
 * information about what came before it).
 *
 * THE FIX: never actually store a zero in the prefix-product list.
 * Instead, when add(0) happens, RESET the prefix list back to just
 * [1] (a fresh start). Now:
 *   - getProduct(k): if k >= current (post-reset) list size, some
 *     zero must lie within the last k numbers, so return 0.
 *   - otherwise, it's a pure O(1) division on the reset-relative
 *     prefix array, since no zero appears in that stretch.
 * ============================================================
 */
public class P1352ProductOfTheLastKNumbers {

    // ── APPROACH 1: Brute Force — store raw stream, multiply on demand ─
    // Time : add O(1), getProduct O(k)  |  Space: O(n)
    public static class ProductOfNumbersBruteForce {
        private final List<Integer> stream = new ArrayList<>();

        public void add(int num) {
            stream.add(num);
        }

        public int getProduct(int k) {
            int n = stream.size();
            long product = 1;
            for (int i = n - k; i < n; i++) {
                product *= stream.get(i);
            }
            return (int) product;
        }
    }

    // ── APPROACH 2 (optimal): Prefix products with zero-reset ──────────
    // Time : add O(1) amortized, getProduct O(1)  |  Space: O(n)
    // TRICK: never store a literal 0 in the prefix array — a zero
    // "restarts" the prefix product list, and getProduct(k) returns 0
    // whenever k reaches back further than the restart point.
    public static class ProductOfNumbersOptimal {
        private final List<Integer> prefixProducts = new ArrayList<>();

        public ProductOfNumbersOptimal() {
            prefixProducts.add(1); // prefixProducts[0] = empty product
        }

        public void add(int num) {
            if (num == 0) {
                prefixProducts.clear();
                prefixProducts.add(1); // restart — no division can cross this zero
            } else {
                int last = prefixProducts.get(prefixProducts.size() - 1);
                prefixProducts.add(last * num);
            }
        }

        public int getProduct(int k) {
            int size = prefixProducts.size() - 1; // numbers added since last reset
            if (k > size) return 0; // the queried range spans a zero
            int total = prefixProducts.get(prefixProducts.size() - 1);
            int beforeWindow = prefixProducts.get(prefixProducts.size() - 1 - k);
            return total / beforeWindow;
        }
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        ProductOfNumbersBruteForce bf = new ProductOfNumbersBruteForce();
        bf.add(3); bf.add(0); bf.add(2); bf.add(5); bf.add(4);
        System.out.println(bf.getProduct(2)); // 20
        System.out.println(bf.getProduct(3)); // 40
        System.out.println(bf.getProduct(4)); // 0

        ProductOfNumbersOptimal opt = new ProductOfNumbersOptimal();
        opt.add(3); opt.add(0); opt.add(2); opt.add(5); opt.add(4);
        System.out.println(opt.getProduct(2)); // 20
        System.out.println(opt.getProduct(3)); // 40
        System.out.println(opt.getProduct(4)); // 0

        ProductOfNumbersOptimal opt2 = new ProductOfNumbersOptimal();
        opt2.add(5); opt2.add(2); opt2.add(3);
        System.out.println(opt2.getProduct(3)); // 30
        System.out.println(opt2.getProduct(2)); // 6
        System.out.println(opt2.getProduct(1)); // 3
    }
}
