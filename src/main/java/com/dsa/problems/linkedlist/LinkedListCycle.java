package com.dsa.problems.linkedlist;

import com.dsa.datastructures.ListNode;

/**
 * ============================================================
 *  LC #141 — Linked List Cycle                      [EASY]
 * ============================================================
 * Given head, determine if the linked list has a cycle.
 *
 * Approach: Floyd's Cycle Detection (Fast & Slow Pointers)
 *           →  O(n) time | O(1) space
 *
 *  slow moves 1 step, fast moves 2 steps.
 *  If there's a cycle, fast will eventually lap slow → they meet.
 *  If no cycle, fast reaches null.
 * ============================================================
 */
public class LinkedListCycle {

    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;        // 1 step
            fast = fast.next.next;   // 2 steps
            if (slow == fast) return true;  // cycle detected!
        }
        return false;
    }
}
