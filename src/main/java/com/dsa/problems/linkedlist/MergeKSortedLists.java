package com.dsa.problems.linkedlist;

import com.dsa.datastructures.ListNode;
import java.util.PriorityQueue;

/**
 * ============================================================
 *  LC #23 — Merge k Sorted Lists                   [HARD]
 * ============================================================
 * Merge k sorted linked lists and return one sorted list.
 *
 * Example: [[1,4,5],[1,3,4],[2,6]] → [1,1,2,3,4,4,5,6]
 * ============================================================
 */
public class MergeKSortedLists {

    // ── Approach 1: Brute Force — Collect + Sort ─────────────────────
    // Collect all values, sort, rebuild list.
    // Time: O(N log N) where N = total nodes  |  Space: O(N)
    public ListNode mergeKListsBrute(ListNode[] lists) {
        java.util.List<Integer> vals = new java.util.ArrayList<>();
        for (ListNode l : lists) while (l != null) { vals.add(l.val); l = l.next; }
        java.util.Collections.sort(vals);
        ListNode dummy = new ListNode(0), curr = dummy;
        for (int v : vals) { curr.next = new ListNode(v); curr = curr.next; }
        return dummy.next;
    }

    // ── Approach 2: Better — Merge one-by-one ────────────────────────
    // Merge lists[0] with lists[1], result with lists[2], etc.
    // Time: O(k*N)  |  Space: O(1)
    public ListNode mergeKListsOneByOne(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;
        ListNode result = lists[0];
        for (int i = 1; i < lists.length; i++) result = mergeTwoLists(result, lists[i]);
        return result;
    }

    // ── Approach 3: Better — Divide & Conquer ────────────────────────
    // Pair up lists, merge pairs; repeat. Like merge sort.
    // Time: O(N log k)  |  Space: O(log k) stack
    public ListNode mergeKListsDivide(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;
        return mergeRange(lists, 0, lists.length - 1);
    }
    private ListNode mergeRange(ListNode[] lists, int lo, int hi) {
        if (lo == hi) return lists[lo];
        int mid = (lo + hi) / 2;
        return mergeTwoLists(mergeRange(lists, lo, mid), mergeRange(lists, mid + 1, hi));
    }

    // ── Approach 4: Optimal — Min-Heap ───────────────────────────────
    // Always pick the smallest head among all k lists using a min-heap.
    // Time: O(N log k)  |  Space: O(k)
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode l : lists) if (l != null) pq.offer(l);
        ListNode dummy = new ListNode(0), curr = dummy;
        while (!pq.isEmpty()) {
            ListNode node = pq.poll();
            curr.next = node; curr = curr.next;
            if (node.next != null) pq.offer(node.next);
        }
        return dummy.next;
    }

    private ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0), curr = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) { curr.next = l1; l1 = l1.next; }
            else { curr.next = l2; l2 = l2.next; }
            curr = curr.next;
        }
        curr.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }
}
