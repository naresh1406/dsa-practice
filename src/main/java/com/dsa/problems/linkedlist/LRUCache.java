package com.dsa.problems.linkedlist;

import java.util.HashMap;

/**
 * ============================================================
 *  LC #146 — LRU Cache                              [MEDIUM]
 * ============================================================
 * Design a data structure that follows LRU Cache constraints.
 *
 *  get(key)       → Return value if exists, else -1.
 *                   Marks key as most recently used.
 *  put(key, val)  → Insert/update key. If over capacity,
 *                   evict the least recently used key.
 *
 * Both operations must be O(1) average time.
 *
 * Approach: HashMap + Doubly Linked List
 *  HashMap    → O(1) access to any node by key
 *  DLL        → O(1) insert/delete/move-to-front
 *
 *  Layout:
 *  HEAD ↔ [Most Recent] ↔ ... ↔ [Least Recent] ↔ TAIL
 *  (dummy)                                        (dummy)
 * ============================================================
 */
public class LRUCache {

    // ── Node for doubly linked list ──────────────────────────────────
    private static class Node {
        int key, val;
        Node prev, next;
        Node(int key, int val) { this.key = key; this.val = val; }
    }

    private final int capacity;
    private final HashMap<Integer, Node> map;  // key → Node
    private final Node head, tail;             // dummy anchors

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();

        head = new Node(0, 0);  // most-recent anchor
        tail = new Node(0, 0);  // least-recent anchor
        head.next = tail;
        tail.prev = head;
    }

    // ── Remove a node from the list ──────────────────────────────────
    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // ── Insert node right after HEAD (= most recent position) ────────
    private void insertFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public int get(int key) {
        if (!map.containsKey(key)) return -1;

        Node node = map.get(key);
        remove(node);
        insertFront(node);     // mark as most recently used
        return node.val;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.val = value;
            remove(node);
            insertFront(node);
        } else {
            Node node = new Node(key, value);
            map.put(key, node);
            insertFront(node);

            if (map.size() > capacity) {
                Node lru = tail.prev;   // node just before TAIL = least recently used
                remove(lru);
                map.remove(lru.key);
            }
        }
    }
}
