package com.dsa.companies.noon;

import com.dsa.datastructures.ListNode;

/**
 * ============================================================
 *  LC #206 — Reverse Linked List                          [EASY]
 * ============================================================
 * Given the head of a singly linked list, reverse the list and
 * return the new head.
 *
 * Example:
 *  Input : 1 -> 2 -> 3 -> 4 -> 5
 *  Output: 5 -> 4 -> 3 -> 2 -> 1
 *
 * Constraints:
 *  0 <= number of nodes <= 5000
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Reversing a singly linked list just means flipping the
 * direction of every `.next` pointer. The classic mistake is losing
 * track of the "rest of the list" after you rewire a pointer — always
 * SAVE next BEFORE you overwrite it.
 *
 * TRICK (Iterative): Keep three rolling pointers — prev (already
 * reversed portion, starts null), curr (node being rewired), and a
 * temp to stash curr.next before we destroy it by pointing curr.next
 * back at prev. Walk forward one node at a time. O(n) time, O(1)
 * space.
 *
 * TRICK (Recursive): Reverse everything AFTER curr first (recursion
 * handles the "rest of the list" as a black box that comes back
 * already reversed with its own new head), then fix the ONE link
 * between curr and curr.next: curr.next.next = curr, curr.next = null.
 * The base case (null or single node) is its own reversal. O(n) time,
 * O(n) space for the call stack.
 *
 * FOLLOW-UP: "Reverse in groups of k" (LC25) reuses this EXACT
 * iterative reversal as a subroutine — reverse k nodes at a time,
 * then recursively/iteratively connect the reversed group's tail to
 * the head of the next reversed group.
 * ============================================================
 */
public class P206ReverseLinkedList {

    // ── APPROACH 1: Iterative (Optimal — O(1) space) ──────────────────
    // Time : O(n)  |  Space: O(1)
    public ListNode reverseListIterative(ListNode head) {
        ListNode prev = null, curr = head;
        while (curr != null) {
            ListNode next = curr.next; // save before overwriting
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev; // prev is the new head
    }

    // ── APPROACH 2: Recursive ─────────────────────────────────────────
    // Time : O(n)  |  Space: O(n) call stack
    // TRICK: Trust recursion to reverse the tail; only rewire one edge.
    public ListNode reverseListRecursive(ListNode head) {
        if (head == null || head.next == null) return head; // base case
        ListNode newHead = reverseListRecursive(head.next);
        head.next.next = head; // point the old next back at head
        head.next = null;      // head is now the tail of the reversed list
        return newHead;
    }

    // ── FOLLOW-UP (LC25): Reverse Nodes in k-Group ────────────────────
    // Time : O(n)  |  Space: O(1) iterative
    // TRICK: Reuse the iterative reversal on each k-sized chunk; if a
    // trailing chunk has fewer than k nodes, leave it untouched.
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode node = head;
        int count = 0;
        while (node != null && count < k) { node = node.next; count++; }
        if (count < k) return head; // fewer than k nodes left — leave as-is

        ListNode prev = reverseKGroup(node, k); // reverse the rest first
        ListNode curr = head;
        for (int i = 0; i < k; i++) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P206ReverseLinkedList sol = new P206ReverseLinkedList();

        System.out.println(sol.reverseListIterative(ListNode.of(1, 2, 3, 4, 5))); // [5 -> 4 -> 3 -> 2 -> 1]
        System.out.println(sol.reverseListRecursive(ListNode.of(1, 2, 3, 4, 5))); // [5 -> 4 -> 3 -> 2 -> 1]
        System.out.println(sol.reverseListIterative(ListNode.of(1, 2)));          // [2 -> 1]
        System.out.println(sol.reverseListIterative(ListNode.of()));              // null (empty list)

        System.out.println(sol.reverseKGroup(ListNode.of(1, 2, 3, 4, 5), 2));     // [2 -> 1 -> 4 -> 3 -> 5]
        System.out.println(sol.reverseKGroup(ListNode.of(1, 2, 3, 4, 5), 3));     // [3 -> 2 -> 1 -> 4 -> 5]
    }
}
