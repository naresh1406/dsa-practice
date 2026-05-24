package com.dsa.problems.linkedlist;

import com.dsa.datastructures.ListNode;

/**
 * ============================================================
 *  LC #206 — Reverse Linked List                    [EASY]
 * ============================================================
 * Reverse a singly linked list.
 *
 * Example:
 *  Input : 1 → 2 → 3 → 4 → 5
 *  Output: 5 → 4 → 3 → 2 → 1
 *
 * Approach 1: Iterative  →  O(n) time | O(1) space
 *  Use three pointers: prev, curr, next.
 *  Flip curr.next = prev, then advance all three.
 *
 * Approach 2: Recursive  →  O(n) time | O(n) stack space
 * ============================================================
 */
public class ReverseLinkedList {

    // ── Iterative ────────────────────────────────────────────────────
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next; // save next
            curr.next = prev;          // reverse the pointer
            prev = curr;               // advance prev
            curr = next;               // advance curr
        }
        return prev;  // prev is the new head
    }

    // ── Recursive ────────────────────────────────────────────────────
    public ListNode reverseListRecursive(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode newHead = reverseListRecursive(head.next);
        head.next.next = head;  // reverse the link
        head.next = null;       // cut old forward link
        return newHead;
    }
}
