package com.dsa.companies.agoda;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * ============================================================
 *  LC #380 — Insert Delete GetRandom O(1)                 [MEDIUM]
 * ============================================================
 * Implement a data structure that supports:
 *  - insert(val): Insert val if not present. Return true if inserted.
 *  - remove(val): Remove val if present. Return true if removed.
 *  - getRandom(): Return a random element. Each must have equal probability.
 *
 * All operations must be O(1) average time.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Combine HashMap + ArrayList:
 *  - HashMap: val → index in ArrayList (O(1) lookup/delete)
 *  - ArrayList: values in insertion order (O(1) random access)
 *
 * TRICK FOR REMOVE (the hard part):
 * Swap the element to remove with the LAST element, then pop the last.
 * This keeps the array compact and avoids shifting elements.
 * Update HashMap for the swapped element's new index.
 *
 * TRICK: getRandom uses Random.nextInt(list.size()) on the ArrayList.
 * ============================================================
 */
public class P380InsertDeleteGetRandom {

    private final Map<Integer, Integer> indexMap; // val → index in list
    private final List<Integer> values;           // actual values
    private final Random random;

    public P380InsertDeleteGetRandom() {
        indexMap = new HashMap<>();
        values = new ArrayList<>();
        random = new Random();
    }

    // Insert val. Return true if val was not already present.
    // Time : O(1) average
    public boolean insert(int val) {
        if (indexMap.containsKey(val)) return false;
        indexMap.put(val, values.size());
        values.add(val);
        return true;
    }

    // Remove val. Return true if val was present.
    // Time : O(1) average
    // TRICK: Swap with last element, then remove last → O(1).
    public boolean remove(int val) {
        if (!indexMap.containsKey(val)) return false;

        int idx = indexMap.get(val);
        int lastVal = values.get(values.size() - 1);

        // Move last element to fill the gap
        values.set(idx, lastVal);
        indexMap.put(lastVal, idx);

        // Remove the last position
        values.remove(values.size() - 1);
        indexMap.remove(val);
        return true;
    }

    // Return a random element. Each element must have equal probability.
    // Time : O(1)
    public int getRandom() {
        return values.get(random.nextInt(values.size()));
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P380InsertDeleteGetRandom sol = new P380InsertDeleteGetRandom();
        System.out.println(sol.insert(1)); // true
        System.out.println(sol.remove(2)); // false (not found)
        System.out.println(sol.insert(2)); // true
        System.out.println(sol.getRandom()); // 1 or 2
        System.out.println(sol.remove(1)); // true
        System.out.println(sol.insert(2)); // false (already present)
        System.out.println(sol.getRandom()); // 2
    }
}
