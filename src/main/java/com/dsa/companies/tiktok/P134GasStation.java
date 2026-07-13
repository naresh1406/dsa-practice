package com.dsa.companies.tiktok;

/**
 * ============================================================
 *  LC #134 — Gas Station                                   [MEDIUM]
 * ============================================================
 * There are n gas stations along a circular route. gas[i] is the fuel
 * at station i, cost[i] is the fuel needed to travel from station i to
 * station i+1. Starting with an empty tank at some station, return the
 * starting station index that lets you complete the circuit, or -1 if
 * impossible. The answer is guaranteed unique if it exists.
 *
 * Example:
 *  Input : gas = [1,2,3,4,5], cost = [3,4,5,1,2]
 *  Output: 3
 *
 * Constraints:
 *  n == gas.length == cost.length, 1 <= n <= 10^5
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT #1 (feasibility): a valid start exists iff
 * sum(gas) >= sum(cost) — total fuel must at least cover total cost
 * over the whole loop.
 *
 * KEY INSIGHT #2 (greedy jump): if the running tank total goes
 * negative while trying to go from station A to station C (having
 * passed through some station B in between), then NONE of A, B, ...,
 * up to C can be a valid starting point either. Why: if starting at A
 * with an empty tank fails by the time you reach C, starting at any
 * station strictly between A and C would have even LESS accumulated
 * fuel by the time it reaches C (it skips whatever surplus/deficit
 * happened before it), so it fails at least as badly. This lets the
 * greedy scan jump straight past C to C+1 as the next candidate start,
 * visiting each station only once overall.
 * ============================================================
 */
public class P134GasStation {

    // ── APPROACH 1: Brute Force — try every starting station ──────────
    // Time : O(n^2)  |  Space: O(1)
    // Simulate the full loop from each candidate start; first one that
    // never goes negative is the answer.
    public int canCompleteCircuitBruteForce(int[] gas, int[] cost) {
        int n = gas.length;
        for (int start = 0; start < n; start++) {
            int tank = 0;
            boolean ok = true;
            for (int step = 0; step < n; step++) {
                int i = (start + step) % n;
                tank += gas[i] - cost[i];
                if (tank < 0) { ok = false; break; }
            }
            if (ok) return start;
        }
        return -1;
    }

    // ── APPROACH 2: Greedy single pass — optimal ───────────────────────
    // Time : O(n)  |  Space: O(1)
    // TRICK: total deficit check for feasibility, then reset candidate
    // start to i+1 the moment the running tank dips below zero.
    public int canCompleteCircuitOptimal(int[] gas, int[] cost) {
        int totalTank = 0, currTank = 0, start = 0;
        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            totalTank += diff;
            currTank += diff;
            if (currTank < 0) {
                start = i + 1;   // no station from the old start..i can work
                currTank = 0;    // restart the running tank for the new candidate
            }
        }
        return totalTank >= 0 ? start : -1;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P134GasStation sol = new P134GasStation();

        int[] gas1 = {1,2,3,4,5}, cost1 = {3,4,5,1,2};
        System.out.println(sol.canCompleteCircuitBruteForce(gas1, cost1)); // 3
        System.out.println(sol.canCompleteCircuitOptimal(gas1, cost1));    // 3

        int[] gas2 = {2,3,4}, cost2 = {3,4,3};
        System.out.println(sol.canCompleteCircuitBruteForce(gas2, cost2)); // -1
        System.out.println(sol.canCompleteCircuitOptimal(gas2, cost2));    // -1
    }
}
