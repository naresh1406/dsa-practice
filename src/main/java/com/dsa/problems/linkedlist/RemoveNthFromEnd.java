package com.dsa.problems.linkedlist;

import com.dsa.datastructures.ListNode;

/**
 * ============================================================
 *  LC #19 — Remove Nth Node From End of List        [MEDIUM]
 * ============================================================
 * Remove the nth node from the end of a linked list.
 *
 * Example: [1,2,3,4,5], n=2 → [1,2,3,5]
 * ============================================================
 */
public class RemoveNthFromEnd {

    // ── Approach 1: Brute Force — Two Passes ─────────────────────────
    // Pass 1: count the length L.
    // Pass 2: go to node at position (L - n), remove the next node.
    // Time: O(n)  |  Space: O(1)
    public ListNode removeNthFromEndTwoPasses(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        int length = 0;
        ListNode curr = head;
        while (curr != null) { length++; curr = curr.next; }
        curr = dummy;
        for (int i = 0; i < length - n; i++) curr = curr.next;
        curr.next = curr.next.next;
        return dummy.next;
    }

    // ── Approach 2: Optimal — One Pass with Two Pointers ─────────────
    // fast pointer is n steps ahead of slow.
    // When fast reaches the end, slow is just before the node to remove.
    // Time: O(n)  |  Space: O(1)
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode fast = dummy, slow = dummy;

        // Advance fast by n+1 steps
        for (int i = 0; i <= n; i++) fast = fast.next;

        // Move both until fast hits the end
        while (fast != null) { fast = fast.next; slow = slow.next; }

        // slow is just before the node to remove
        slow.next = slow.next.next;
        return dummy.next;
    }
}
