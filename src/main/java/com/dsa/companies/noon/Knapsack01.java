package com.dsa.companies.noon;

import java.util.Arrays;

/**
 * ============================================================
 *  0/1 Knapsack & Variants                                [MEDIUM-HARD]
 * ============================================================
 * Given n items, each with a weight[i] and value[i], and a knapsack
 * with capacity W, choose a subset of items (each item used AT MOST
 * ONCE — that's the "0/1") to maximize total value without exceeding
 * total weight W.
 *
 * Example:
 *  weights=[1,3,4,5], values=[1,4,5,7], W=7
 *  Output: 9  (take items with weight 3+4=7, value 4+5=9)
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: At every item, you face a BINARY decision — skip it,
 * or take it (only if it fits in remaining capacity). That binary
 * choice tree has 2^n leaves -> brute force. But the SUBPROBLEM
 * "best value achievable using items[i..n-1] with capacity w" only
 * depends on (i, w), and there are just n*W distinct pairs — massive
 * overlap between the brute-force recursion's branches. That overlap
 * is what memoization/tabulation exploits.
 *
 * TRICK 1 (Top-down memoization): Cache dp[i][w] = best value using
 * items from index i onward with capacity w. Same recursion as brute
 * force, but each (i,w) pair is computed once. O(n*W) time and space.
 *
 * TRICK 2 (Bottom-up 2D DP): Same recurrence, filled iteratively:
 *   dp[i][w] = max(dp[i-1][w],                         // skip item i
 *                  dp[i-1][w-weight[i]] + value[i])     // take item i (if it fits)
 *
 * TRICK 3 (Space-optimized 1D DP): Since dp[i][*] only ever depends on
 * dp[i-1][*], you don't need the full 2D table — one row suffices IF
 * you iterate capacity w from HIGH to LOW. Iterating downward
 * guarantees that when you read dp[w - weight[i]], it still holds the
 * PREVIOUS row's value (item i not yet applied to it), preserving the
 * "use item i at most once" guarantee. (Iterating low-to-high would
 * let you "reuse" item i — that's exactly the trick for the UNBOUNDED
 * knapsack / Coin Change instead.)
 *
 * VARIANTS THAT REDUCE TO 0/1 KNAPSACK:
 *  - Subset Sum: "can some subset sum to exactly target?" = knapsack
 *    where weight=value=nums[i] and we ask if dp[target] is reachable.
 *  - Partition Equal Subset Sum (LC416): subset sum with
 *    target = totalSum/2 (impossible if totalSum is odd).
 *  - Target Sum (LC494): assign +/- to each number to reach target.
 *    TRICK: if S = sum of all numbers, and P = sum of items assigned
 *    '+', N = sum assigned '-', then P - N = target and P + N = S, so
 *    P = (target + S) / 2 — this reduces directly to "count subsets
 *    summing to P", i.e. a counting variant of subset sum.
 * ============================================================
 */
public class Knapsack01 {

    // ── APPROACH 1: Brute Force Recursion ─────────────────────────────
    // Time : O(2^n)  |  Space: O(n) recursion depth
    public int knapsackBrute(int[] weights, int[] values, int capacity) {
        return brute(weights, values, capacity, 0);
    }

    private int brute(int[] weights, int[] values, int capacity, int i) {
        if (i == weights.length || capacity == 0) return 0;
        int skip = brute(weights, values, capacity, i + 1);
        int take = (weights[i] <= capacity)
                ? values[i] + brute(weights, values, capacity - weights[i], i + 1)
                : 0;
        return Math.max(skip, take);
    }

    // ── APPROACH 2: Top-Down Memoization ──────────────────────────────
    // Time : O(n*W)  |  Space: O(n*W)
    public int knapsackMemo(int[] weights, int[] values, int capacity) {
        Integer[][] memo = new Integer[weights.length][capacity + 1];
        return memoHelper(weights, values, capacity, 0, memo);
    }

    private int memoHelper(int[] weights, int[] values, int capacity, int i, Integer[][] memo) {
        if (i == weights.length || capacity == 0) return 0;
        if (memo[i][capacity] != null) return memo[i][capacity];

        int skip = memoHelper(weights, values, capacity, i + 1, memo);
        int take = (weights[i] <= capacity)
                ? values[i] + memoHelper(weights, values, capacity - weights[i], i + 1, memo)
                : 0;
        return memo[i][capacity] = Math.max(skip, take);
    }

    // ── APPROACH 3: Bottom-Up 2D DP ────────────────────────────────────
    // Time : O(n*W)  |  Space: O(n*W)
    public int knapsackDP2D(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i - 1][w]; // skip item i-1
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - weights[i - 1]] + values[i - 1]);
                }
            }
        }
        return dp[n][capacity];
    }

    // ── APPROACH 4: Space-Optimized 1D DP (Optimal) ────────────────────
    // Time : O(n*W)  |  Space: O(W)
    // TRICK: iterate capacity HIGH -> LOW so each item is applied once.
    public int knapsackDP1D(int[] weights, int[] values, int capacity) {
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < weights.length; i++) {
            for (int w = capacity; w >= weights[i]; w--) {
                dp[w] = Math.max(dp[w], dp[w - weights[i]] + values[i]);
            }
        }
        return dp[capacity];
    }

    // ── VARIANT 1 (LC416): Partition Equal Subset Sum ──────────────────
    // Time : O(n*sum/2)  |  Space: O(sum/2)
    // TRICK: reduces to "can a subset sum to exactly totalSum/2?"
    public boolean canPartition(int[] nums) {
        int totalSum = Arrays.stream(nums).sum();
        if (totalSum % 2 != 0) return false;
        int target = totalSum / 2;

        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int w = target; w >= num; w--) {
                dp[w] = dp[w] || dp[w - num];
            }
        }
        return dp[target];
    }

    // ── VARIANT 2 (LC494): Target Sum ───────────────────────────────────
    // Time : O(n*S)  |  Space: O(S)
    // TRICK: P - N = target, P + N = S  =>  P = (target+S)/2; count
    // subsets summing to P (a counting subset-sum DP).
    public int findTargetSumWays(int[] nums, int target) {
        int sum = Arrays.stream(nums).sum();
        if (Math.abs(target) > sum || (target + sum) % 2 != 0) return 0;
        int P = (target + sum) / 2;

        int[] dp = new int[P + 1];
        dp[0] = 1;
        for (int num : nums) {
            for (int w = P; w >= num; w--) {
                dp[w] += dp[w - num];
            }
        }
        return dp[P];
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        Knapsack01 sol = new Knapsack01();

        int[] weights = {1, 3, 4, 5};
        int[] values = {1, 4, 5, 7};
        int capacity = 7;

        System.out.println(sol.knapsackBrute(weights, values, capacity));   // 9
        System.out.println(sol.knapsackMemo(weights, values, capacity));    // 9
        System.out.println(sol.knapsackDP2D(weights, values, capacity));    // 9
        System.out.println(sol.knapsackDP1D(weights, values, capacity));    // 9

        System.out.println(sol.canPartition(new int[]{1, 5, 11, 5}));       // true ([1,5,5] vs [11])
        System.out.println(sol.canPartition(new int[]{1, 2, 3, 5}));        // false

        System.out.println(sol.findTargetSumWays(new int[]{1, 1, 1, 1, 1}, 3)); // 5
    }
}
