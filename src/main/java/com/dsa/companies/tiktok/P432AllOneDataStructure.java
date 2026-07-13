package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #432 — All O`one Data Structure                      [HARD]
 * ============================================================
 * Design a data structure that supports, all in O(1) amortized:
 *   - inc(key): increments the count of key by 1 (inserts with count 1
 *               if key doesn't exist)
 *   - dec(key): decrements the count of key by 1; removes key if count
 *               drops to 0
 *   - getMaxKey(): returns any key with the highest count (empty string
 *               if none)
 *   - getMinKey(): returns any key with the lowest count (empty string
 *               if none)
 *
 * Constraints:
 *  key consists of lowercase English letters, 1 <= key.length <= 10
 *  At most 5*10^4 calls total to inc, dec, getMaxKey, getMinKey.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: A plain HashMap<String,Integer> gives O(1) inc/dec but
 * O(n) getMaxKey/getMinKey since you must scan all counts. To get O(1)
 * everywhere we need the counts themselves kept in SORTED ORDER
 * without paying sort cost on every mutation.
 *
 * THE TRICK — "bucket list": maintain a doubly linked list of BUCKET
 * nodes, each holding (a) a distinct count value and (b) the SET of
 * keys currently at that count. Buckets are kept sorted by count via
 * list order (head = smallest count, tail = largest count). A second
 * HashMap<key, BucketNode> gives O(1) "which bucket is this key in"
 * lookup.
 *
 *   inc(key): find key's current bucket (or none), move key to the
 *             NEXT bucket (count+1), creating it right after the
 *             current bucket if it doesn't exist yet; remove the old
 *             bucket if it's now empty.
 *   dec(key): symmetric — move key to the PREVIOUS bucket (count-1),
 *             creating it right before if needed, and delete the key
 *             entirely if count would become 0.
 *   getMaxKey(): any key from the bucket at the tail (skip empty
 *                sentinel).
 *   getMinKey(): any key from the bucket at the head (skip empty
 *                sentinel).
 *
 * Because a bucket is only ever created/removed adjacent to the
 * key's current position (never requires a search through the whole
 * list), every operation is O(1) amortized.
 * ============================================================
 */
public class P432AllOneDataStructure {

    // ── APPROACH 1: Brute Force — HashMap + O(n) scan for max/min ─────
    // Time : inc/dec O(1), getMaxKey/getMinKey O(n)  |  Space: O(n)
    // Simple and correct, but violates the O(1) requirement for the
    // max/min queries since it must scan every entry.
    static class AllOneBruteForce {
        private final Map<String, Integer> counts = new HashMap<>();

        void inc(String key) {
            counts.merge(key, 1, Integer::sum);
        }

        void dec(String key) {
            int newCount = counts.merge(key, -1, Integer::sum);
            if (newCount == 0) counts.remove(key);
        }

        String getMaxKey() {
            String best = "";
            int bestCount = Integer.MIN_VALUE;
            for (Map.Entry<String, Integer> e : counts.entrySet()) {
                if (e.getValue() > bestCount) { bestCount = e.getValue(); best = e.getKey(); }
            }
            return best;
        }

        String getMinKey() {
            String best = "";
            int bestCount = Integer.MAX_VALUE;
            for (Map.Entry<String, Integer> e : counts.entrySet()) {
                if (e.getValue() < bestCount) { bestCount = e.getValue(); best = e.getKey(); }
            }
            return best;
        }
    }

    // ── APPROACH 2: Optimal — HashMap + doubly linked list of buckets ─
    // Time : inc/dec/getMaxKey/getMinKey all O(1) amortized  |  Space: O(n)
    static class AllOne {
        private static class Bucket {
            int count;
            Set<String> keys = new LinkedHashSet<>();
            Bucket prev, next;
            Bucket(int count) { this.count = count; }
        }

        private final Bucket head = new Bucket(Integer.MIN_VALUE); // sentinel: smallest
        private final Bucket tail = new Bucket(Integer.MAX_VALUE); // sentinel: largest
        private final Map<String, Bucket> keyToBucket = new HashMap<>();

        public AllOne() {
            head.next = tail;
            tail.prev = head;
        }

        public void inc(String key) {
            Bucket cur = keyToBucket.get(key);
            int newCount = (cur == null ? 0 : cur.count) + 1;
            Bucket target = (cur != null && cur.next.count == newCount) ? cur.next : insertAfter(cur == null ? head : cur, newCount);

            target.keys.add(key);
            keyToBucket.put(key, target);

            if (cur != null) {
                cur.keys.remove(key);
                if (cur.keys.isEmpty()) removeBucket(cur);
            }
        }

        public void dec(String key) {
            Bucket cur = keyToBucket.get(key);
            if (cur == null) return; // key doesn't exist

            int newCount = cur.count - 1;
            if (newCount == 0) {
                keyToBucket.remove(key);
            } else {
                Bucket target = (cur.prev.count == newCount) ? cur.prev : insertBefore(cur, newCount);
                target.keys.add(key);
                keyToBucket.put(key, target);
            }

            cur.keys.remove(key);
            if (cur.keys.isEmpty()) removeBucket(cur);
        }

        public String getMaxKey() {
            return tail.prev == head ? "" : tail.prev.keys.iterator().next();
        }

        public String getMinKey() {
            return head.next == tail ? "" : head.next.keys.iterator().next();
        }

        private Bucket insertAfter(Bucket node, int count) {
            Bucket fresh = new Bucket(count);
            fresh.prev = node;
            fresh.next = node.next;
            node.next.prev = fresh;
            node.next = fresh;
            return fresh;
        }

        private Bucket insertBefore(Bucket node, int count) {
            return insertAfter(node.prev, count);
        }

        private void removeBucket(Bucket node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        AllOne allOne = new AllOne();
        allOne.inc("hello");
        allOne.inc("hello");
        System.out.println(allOne.getMaxKey()); // "hello"
        System.out.println(allOne.getMinKey()); // "hello"
        allOne.inc("leet");
        System.out.println(allOne.getMaxKey()); // "hello"
        System.out.println(allOne.getMinKey()); // "leet"
        allOne.dec("hello");
        allOne.dec("hello");
        System.out.println(allOne.getMaxKey()); // "leet" (hello removed)
        System.out.println(allOne.getMinKey()); // "leet"

        AllOneBruteForce bf = new AllOneBruteForce();
        bf.inc("a");
        bf.inc("a");
        bf.inc("b");
        System.out.println(bf.getMaxKey()); // "a"
        System.out.println(bf.getMinKey()); // "b"
    }
}
