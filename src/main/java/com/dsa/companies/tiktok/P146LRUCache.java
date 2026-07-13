package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #146 — LRU Cache                                     [MEDIUM]
 * ============================================================
 * Design a data structure that follows Least Recently Used (LRU)
 * cache eviction policy, supporting:
 *   - LRUCache(int capacity)
 *   - int get(int key)          -> value, or -1 if absent; marks key as
 *                                   most recently used
 *   - void put(int key, int val) -> insert/update; marks as most recently
 *                                   used; evicts the LRU key if over capacity
 * Both operations must run in O(1) average time.
 *
 * Example:
 *  LRUCache cache = new LRUCache(2);
 *  cache.put(1, 1);
 *  cache.put(2, 2);
 *  cache.get(1);       // returns 1, marks 1 as most-recent
 *  cache.put(3, 3);    // evicts key 2 (least recently used)
 *  cache.get(2);       // returns -1 (not found)
 *
 * Constraints:
 *  1 <= capacity <= 3000, 0 <= key, value <= 10^4
 *  At most 2*10^5 calls to get and put.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: We need O(1) lookup by key (HashMap territory) AND O(1)
 * "move this to most-recently-used position" / "evict least-recently-used"
 * (ordering territory). Neither structure alone gives both:
 *   - A HashMap alone has no notion of order.
 *   - An ArrayList/array has O(1) lookup by index but O(n) to move an
 *     element to the front/back (shifting).
 *
 * THE TRICK: combine a HashMap<key, Node> for O(1) lookup with an
 * intrusive DOUBLY LINKED LIST that maintains recency order. Because
 * each Node already knows its own prev/next pointers, "unlink and
 * relink at the front" is O(1) — no shifting required. Two dummy
 * sentinel nodes (head/tail) eliminate all null-checks for edge
 * removal/insertion at the boundaries.
 *
 * DESIGN:
 *   head (sentinel) <-> ... most-recent ... <-> ... least-recent ... <-> tail (sentinel)
 *   get(key):  find node via map -> unlink -> re-insert right after head
 *   put(key,v): if exists, update value + move to front (same as get);
 *               else create node, insert at front, evict tail.prev if
 *               size > capacity (and remove it from the map too).
 * ============================================================
 */
public class P146LRUCache {

    // ── APPROACH 1: Brute Force — ArrayList of [key,value] pairs ──────
    // Time : get O(n), put O(n)  |  Space: O(capacity)
    // Linear scan to find a key; linear removal/insertion to track
    // recency order (shifting elements). Correct but violates the O(1)
    // requirement — included to show the naive approach.
    static class LRUCacheBruteForce {
        private final int capacity;
        private final List<int[]> order = new ArrayList<>(); // [key, value], index 0 = most recent

        LRUCacheBruteForce(int capacity) {
            this.capacity = capacity;
        }

        int get(int key) {
            for (int i = 0; i < order.size(); i++) {
                if (order.get(i)[0] == key) {
                    int[] pair = order.remove(i);
                    order.add(0, pair);
                    return pair[1];
                }
            }
            return -1;
        }

        void put(int key, int value) {
            for (int i = 0; i < order.size(); i++) {
                if (order.get(i)[0] == key) {
                    order.remove(i);
                    break;
                }
            }
            order.add(0, new int[]{key, value});
            if (order.size() > capacity) {
                order.remove(order.size() - 1);
            }
        }
    }

    // ── APPROACH 2: Optimal — HashMap + intrusive doubly linked list ──
    // Time : get O(1), put O(1)  |  Space: O(capacity)
    // TRICK: dummy head/tail sentinels remove all null-checks; map
    // stores key -> Node reference for O(1) access, list tracks recency.
    static class LRUCache {
        private static class Node {
            int key, value;
            Node prev, next;
            Node(int key, int value) { this.key = key; this.value = value; }
        }

        private final int capacity;
        private final Map<Integer, Node> map = new HashMap<>();
        private final Node head = new Node(-1, -1); // sentinel, head.next = most recent
        private final Node tail = new Node(-1, -1); // sentinel, tail.prev = least recent

        public LRUCache(int capacity) {
            this.capacity = capacity;
            head.next = tail;
            tail.prev = head;
        }

        public int get(int key) {
            Node node = map.get(key);
            if (node == null) return -1;
            moveToFront(node);
            return node.value;
        }

        public void put(int key, int value) {
            Node node = map.get(key);
            if (node != null) {
                node.value = value;
                moveToFront(node);
                return;
            }
            Node fresh = new Node(key, value);
            map.put(key, fresh);
            insertAfterHead(fresh);
            if (map.size() > capacity) {
                Node lru = tail.prev;
                unlink(lru);
                map.remove(lru.key);
            }
        }

        private void unlink(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        private void insertAfterHead(Node node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
        }

        private void moveToFront(Node node) {
            unlink(node);
            insertAfterHead(node);
        }
    }

    // ── APPROACH 3: Java's built-in LinkedHashMap (access-order mode) ─
    // Time : get O(1), put O(1)  |  Space: O(capacity)
    // Java's LinkedHashMap already maintains an intrusive doubly linked
    // list internally when constructed with accessOrder=true, and
    // exposes removeEldestEntry() as an eviction hook. This is the
    // "know your standard library" shortcut — same idea as Approach 2
    // but implemented for you.
    static class LRUCacheLinkedHashMap {
        private final LinkedHashMap<Integer, Integer> map;

        LRUCacheLinkedHashMap(int capacity) {
            map = new LinkedHashMap<>(capacity, 0.75f, true) {
                @Override
                protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                    return size() > capacity;
                }
            };
        }

        int get(int key) {
            return map.getOrDefault(key, -1);
        }

        void put(int key, int value) {
            map.put(key, value);
        }
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1));    // 1
        cache.put(3, 3);                     // evicts key 2
        System.out.println(cache.get(2));    // -1
        cache.put(4, 4);                     // evicts key 1
        System.out.println(cache.get(1));    // -1
        System.out.println(cache.get(3));    // 3
        System.out.println(cache.get(4));    // 4

        LRUCacheBruteForce bf = new LRUCacheBruteForce(2);
        bf.put(1, 1);
        bf.put(2, 2);
        System.out.println(bf.get(1));       // 1
        bf.put(3, 3);
        System.out.println(bf.get(2));       // -1

        LRUCacheLinkedHashMap lhm = new LRUCacheLinkedHashMap(2);
        lhm.put(1, 1);
        lhm.put(2, 2);
        System.out.println(lhm.get(1));      // 1
        lhm.put(3, 3);
        System.out.println(lhm.get(2));      // -1
    }
}
