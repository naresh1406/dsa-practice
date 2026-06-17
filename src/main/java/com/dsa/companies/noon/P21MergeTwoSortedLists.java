package com.dsa.companies.noon;

import com.dsa.datastructures.ListNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ============================================================
 *  LC #21 — Merge Two Sorted Lists                        [EASY]
 * ============================================================
 * Merge two sorted linked lists list1 and list2 into one sorted list
 * by splicing together their nodes.
 *
 * Example:
 *  Input : list1=1->2->4, list2=1->3->4
 *  Output: 1->1->2->3->4->4
 *
 * Constraints:
 *  0 <= number of nodes in each list <= 50
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: Both lists are ALREADY sorted, so merging is the exact
 * same idea as the merge step of merge sort — you never need to look
 * beyond the current heads of both lists to know which one comes
 * next; whichever head is smaller is globally next in the result.
 *
 * TRICK: Use a DUMMY head node so you never special-case "is this the
 * first node of the result?" — just always append to dummy.next chain
 * and return dummy.next at the end. Walk both lists with two
 * pointers, repeatedly splicing the smaller current node onto the
 * result and advancing only that list's pointer. When one list runs
 * out, splice the entire remainder of the other list on at once (no
 * need to walk it node by node — it's already sorted and already in
 * the right relative order).
 *
 * WHY NOT JUST COLLECT-AND-SORT? It works (and is simpler to write
 * under pressure) but throws away the fact that both inputs are
 * pre-sorted, paying O(n log n) for something that's really O(n).
 * Recognizing "inputs are pre-sorted -> don't re-sort" is the
 * generalizable interview signal here (same idea reused in Merge K
 * Sorted Lists, and external/streaming merge sort).
 * ============================================================
 */
public class P21MergeTwoSortedLists {

    // ── APPROACH 1: Brute Force — Collect values & re-sort ────────────
    // Time : O(n log n)  |  Space: O(n)
    // TRICK (anti-trick): ignores the pre-sorted property entirely.
    public ListNode mergeTwoListsBrute(ListNode list1, ListNode list2) {
        List<Integer> values = new ArrayList<>();
        for (ListNode n = list1; n != null; n = n.next) values.add(n.val);
        for (ListNode n = list2; n != null; n = n.next) values.add(n.val);
        Collections.sort(values);

        ListNode dummy = new ListNode(0), curr = dummy;
        for (int v : values) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    // ── APPROACH 2: Iterative Merge (Optimal) ─────────────────────────
    // Time : O(n+m)  |  Space: O(1) extra (reuses existing nodes)
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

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
        curr.next = (list1 != null) ? list1 : list2; // splice the remainder in one shot

        return dummy.next;
    }

    // ── APPROACH 3: Recursive ─────────────────────────────────────────
    // Time : O(n+m)  |  Space: O(n+m) call stack
    // TRICK: The merged result's head is always the smaller of the two
    // current heads, with its .next set to "merge of everything else".
    public ListNode mergeTwoListsRecursive(ListNode list1, ListNode list2) {
        if (list1 == null) return list2;
        if (list2 == null) return list1;

        if (list1.val <= list2.val) {
            list1.next = mergeTwoListsRecursive(list1.next, list2);
            return list1;
        } else {
            list2.next = mergeTwoListsRecursive(list1, list2.next);
            return list2;
        }
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P21MergeTwoSortedLists sol = new P21MergeTwoSortedLists();

        System.out.println(sol.mergeTwoLists(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4)));          // [1 -> 1 -> 2 -> 3 -> 4 -> 4]
        System.out.println(sol.mergeTwoListsRecursive(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4)));  // [1 -> 1 -> 2 -> 3 -> 4 -> 4]
        System.out.println(sol.mergeTwoListsBrute(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4)));      // [1 -> 1 -> 2 -> 3 -> 4 -> 4]

        System.out.println(sol.mergeTwoLists(ListNode.of(), ListNode.of()));     // null (both empty)
        System.out.println(sol.mergeTwoLists(ListNode.of(), ListNode.of(0)));    // [0]
    }
}
