package com.dsa.companies.tiktok;

/**
 * ============================================================
 *  LC #706 — Design HashMap                                [EASY]
 * ============================================================
 * Design a HashMap without using any built-in hash table libraries,
 * supporting:
 *   - put(key, value): insert or overwrite
 *   - get(key): return value, or -1 if key doesn't exist
 *   - remove(key): remove the mapping if it exists
 *
 * Constraints:
 *  0 <= key, value <= 10^6, at most 10^4 calls total.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: This problem is really "implement the mechanism a real
 * HashMap uses under the hood." The naive direct-addressing solution
 * (Approach 1) technically satisfies O(1) ops but only because the
 * problem's key range (0..10^6) is small enough to allocate a huge
 * fixed array — it doesn't generalize and wastes ~4MB regardless of
 * how many entries are actually stored.
 *
 * THE REAL TRICK — separate chaining: use a modestly-sized array of
 * BUCKETS (e.g. 1000 or a prime), where bucket index = hash(key) %
 * numBuckets. Each bucket holds a small linked list (or list) of
 * (key,value) pairs that collided into the same index. On collision,
 * just append to that bucket's list instead of needing a bigger
 * array; on lookup, hash to the bucket then linearly scan the (short)
 * chain. As long as the hash function spreads keys evenly, each
 * bucket stays small (O(1) amortized), which is exactly how
 * java.util.HashMap itself works internally (array of buckets +
 * chaining, treeifying long chains as an extra optimization we skip
 * here).
 * ============================================================
 */
public class P706DesignHashMap {

    // ── APPROACH 1: Brute Force — direct addressing with a huge array ─
    // Time : put/get/remove O(1)  |  Space: O(range of possible keys) = O(10^6)
    // Works only because the problem caps keys at 10^6; doesn't scale
    // to arbitrary key spaces (e.g. String keys, 64-bit ints).
    static class MyHashMapBruteForce {
        private final int[] table = new int[1_000_001];

        MyHashMapBruteForce() {
            java.util.Arrays.fill(table, -1);
        }

        void put(int key, int value) {
            table[key] = value;
        }

        int get(int key) {
            return table[key];
        }

        void remove(int key) {
            table[key] = -1;
        }
    }

    // ── APPROACH 2: Optimal — separate chaining over a bucket array ───
    // Time : put/get/remove O(1) amortized (O(n/buckets) per bucket)
    // Space: O(n) where n = number of entries actually stored
    // TRICK: modest fixed bucket count + chaining scales with the
    // number of ENTRIES, not the key RANGE — the general-purpose
    // design real hash maps use.
    static class MyHashMap {
        private static final int BUCKETS = 769; // prime, reduces clustering

        private static class Node {
            int key, value;
            Node next;
            Node(int key, int value) { this.key = key; this.value = value; }
        }

        private final Node[] buckets = new Node[BUCKETS];

        private int hash(int key) {
            return Integer.hashCode(key) % BUCKETS >= 0
                    ? Integer.hashCode(key) % BUCKETS
                    : (Integer.hashCode(key) % BUCKETS) + BUCKETS;
        }

        public void put(int key, int value) {
            int idx = hash(key);
            Node node = buckets[idx];
            while (node != null) {
                if (node.key == key) { node.value = value; return; }
                node = node.next;
            }
            Node fresh = new Node(key, value);
            fresh.next = buckets[idx];
            buckets[idx] = fresh;
        }

        public int get(int key) {
            int idx = hash(key);
            Node node = buckets[idx];
            while (node != null) {
                if (node.key == key) return node.value;
                node = node.next;
            }
            return -1;
        }

        public void remove(int key) {
            int idx = hash(key);
            Node node = buckets[idx], prev = null;
            while (node != null) {
                if (node.key == key) {
                    if (prev == null) buckets[idx] = node.next;
                    else prev.next = node.next;
                    return;
                }
                prev = node;
                node = node.next;
            }
        }
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        MyHashMap map = new MyHashMap();
        map.put(1, 1);
        map.put(2, 2);
        System.out.println(map.get(1));    // 1
        System.out.println(map.get(3));    // -1
        map.put(2, 1);                     // overwrite
        System.out.println(map.get(2));    // 1
        map.remove(2);
        System.out.println(map.get(2));    // -1

        // collision check: keys that hash to the same bucket must coexist
        map.put(0, 100);
        map.put(769, 200); // 769 % 769 == 0, same bucket as key 0
        System.out.println(map.get(0));    // 100
        System.out.println(map.get(769));  // 200

        MyHashMapBruteForce bf = new MyHashMapBruteForce();
        bf.put(5, 50);
        System.out.println(bf.get(5));     // 50
        bf.remove(5);
        System.out.println(bf.get(5));     // -1
    }
}
