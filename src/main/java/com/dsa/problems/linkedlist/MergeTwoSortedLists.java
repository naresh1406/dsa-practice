package com.dsa.problems.linkedlist;

import com.dsa.datastructures.ListNode;

/**
 * ============================================================
 *  LC #21 — Merge Two Sorted Lists                  [EASY]
 * ============================================================
 * Merge two sorted linked lists and return the merged list
 * (sorted, using the nodes from both lists).
 *
 * Example:
 *  Input : 1→2→4  and  1→3→4
 *  Output: 1→1→2→3→4→4
 *
 * Approach: Iterative with Dummy Node  →  O(n+m) time | O(1) space
 *  Use a dummy head to simplify edge cases.
 *  Compare heads of both lists, attach the smaller one.
 * ============================================================
 */
public class MergeTwoSortedLists {

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);  // dummy head
        ListNode curr  = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                curr.next = list1;
                list1 = list1.next;
            } else {
                curr.next = list2;
                list2 = list2.next;
            }
            curr = curr.next;
        }

        // Attach the remaining nodes (one list may still have nodes)
        curr.next = (list1 != null) ? list1 : list2;

        return dummy.next;
    }
}
