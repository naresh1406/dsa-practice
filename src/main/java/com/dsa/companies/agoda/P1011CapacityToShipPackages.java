package com.dsa.companies.agoda;

/**
 * ============================================================
 *  LC #1011 — Capacity To Ship Packages Within D Days    [MEDIUM]
 * ============================================================
 * A conveyor belt has packages with weights[i]. Each day we load
 * packages in order until adding the next would exceed the ship's
 * weight capacity. Find the minimum weight capacity to ship all
 * packages within D days.
 *
 * Example:
 *  Input : weights=[1,2,3,4,5,6,7,8,9,10], days=5
 *  Output: 15
 *
 * Constraints:
 *  1 <= days <= weights.length <= 5*10^4
 *  1 <= weights[i] <= 500
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Binary search on the answer (capacity).
 *  - Lower bound: max(weights) — must carry the heaviest package.
 *  - Upper bound: sum(weights) — ship everything in one day.
 *
 * TRICK: "Minimum X such that condition(X) is true" → classic
 * binary search pattern. The feasibility function (can we ship in
 * D days with capacity mid?) is monotone increasing in capacity.
 *
 * PATTERN: Binary search on answer space, not index space.
 * ============================================================
 */
public class P1011CapacityToShipPackages {

    // ── APPROACH 1: Brute Force — Linear Search ───────────────────────
    // Try every capacity from max(weights) to sum(weights).
    // Time : O(n * sum)  |  Space: O(1)
    public int shipWithinDaysBrute(int[] weights, int days) {
        int lo = 0, hi = 0;
        for (int w : weights) {
            lo = Math.max(lo, w);
            hi += w;
        }
        for (int cap = lo; cap <= hi; cap++) {
            if (canShip(weights, days, cap)) return cap;
        }
        return -1;
    }

    // ── APPROACH 2: Optimal — Binary Search ──────────────────────────
    // Time : O(n log(sum))  |  Space: O(1)
    // TRICK: Binary search on capacity in range [max, sum].
    public int shipWithinDays(int[] weights, int days) {
        int lo = 0, hi = 0;
        for (int w : weights) {
            lo = Math.max(lo, w); // Must be at least the heaviest package
            hi += w;              // Worst case: ship all in one day
        }

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canShip(weights, days, mid)) {
                hi = mid;          // mid works, try smaller
            } else {
                lo = mid + 1;      // mid too small, increase
            }
        }
        return lo;
    }

    // Feasibility check: can we ship all packages within 'days' using 'capacity'?
    // Time: O(n)
    private boolean canShip(int[] weights, int days, int capacity) {
        int daysNeeded = 1, currentLoad = 0;
        for (int w : weights) {
            if (currentLoad + w > capacity) {
                daysNeeded++;      // Start a new day
                currentLoad = 0;
            }
            currentLoad += w;
        }
        return daysNeeded <= days;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P1011CapacityToShipPackages sol = new P1011CapacityToShipPackages();
        System.out.println(sol.shipWithinDays(new int[]{1,2,3,4,5,6,7,8,9,10}, 5)); // 15
        System.out.println(sol.shipWithinDays(new int[]{3,2,2,4,1,4}, 3));           // 6
        System.out.println(sol.shipWithinDays(new int[]{1,2,3,1,1}, 4));             // 3
    }
}
