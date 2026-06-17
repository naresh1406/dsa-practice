package com.dsa.companies.noon;

import com.dsa.datastructures.ListNode;

/**
 * ============================================================
 *  LC #876 — Middle of the Linked List                    [EASY]
 * ============================================================
 * Given the head of a singly linked list, return the middle node. If
 * there are two middle nodes (even length), return the SECOND one.
 *
 * Example:
 *  Input : 1 -> 2 -> 3 -> 4 -> 5
 *  Output: node with val 3
 *  Input : 1 -> 2 -> 3 -> 4 -> 5 -> 6
 *  Output: node with val 4 (the second of the two middles)
 *
 * Constraints:
 *  1 <= number of nodes <= 100
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: You can't random-access a linked list to jump to
 * index n/2 the way you would an array, so a naive solution needs TWO
 * passes — one to count nodes, one to walk to the middle. The trick
 * collapses that into a SINGLE pass.
 *
 * TRICK (Slow/Fast Two Pointers): Advance slow by 1 node and fast by
 * 2 nodes per step, starting both at head. By the time fast reaches
 * the end (null, or one before null), slow has covered exactly half
 * the distance — i.e., it's sitting at the middle. This is the same
 * "different speeds" idea as Floyd's cycle detection, just used here
 * to find a midpoint instead of a meeting point. O(n) time, O(1)
 * space, ONE pass.
 *
 * WHY fast = fast.next.next NATURALLY GIVES THE SECOND MIDDLE: for an
 * even-length list, fast lands exactly on null after slow has taken
 * n/2 steps — which is the second middle node (LeetCode's required
 * tie-break), not the first. Tracing a 6-node example confirms it.
 * ============================================================
 */
public class P876MiddleOfTheLinkedList {

    // ── APPROACH 1: Brute Force — Two passes ──────────────────────────
    // Time : O(n) (2 passes)  |  Space: O(1)
    public ListNode middleNodeBrute(ListNode head) {
        int count = 0;
        for (ListNode n = head; n != null; n = n.next) count++;

        ListNode curr = head;
        for (int i = 0; i < count / 2; i++) curr = curr.next;
        return curr;
    }

    // ── APPROACH 2: Slow/Fast Two Pointers (Optimal — one pass) ───────
    // Time : O(n)  |  Space: O(1)
    public ListNode middleNode(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P876MiddleOfTheLinkedList sol = new P876MiddleOfTheLinkedList();

        System.out.println(sol.middleNode(ListNode.of(1, 2, 3, 4, 5)).val);       // 3
        System.out.println(sol.middleNode(ListNode.of(1, 2, 3, 4, 5, 6)).val);    // 4 (second middle)
        System.out.println(sol.middleNodeBrute(ListNode.of(1, 2, 3, 4, 5)).val);  // 3
        System.out.println(sol.middleNode(ListNode.of(1)).val);                   // 1
    }
}
