package com.dsa.problems.linkedlist;

import com.dsa.datastructures.ListNode;
import java.util.*;

/**
 * ============================================================
 *  LC #143 — Reorder List                           [MEDIUM]
 * ============================================================
 * Reorder L0→L1→…→Ln-1→Ln to L0→Ln→L1→Ln-1→L2→Ln-2→…
 * Do it in-place.
 *
 * Example: [1,2,3,4] → [1,4,2,3]  |  [1,2,3,4,5] → [1,5,2,4,3]
 * ============================================================
 */
public class ReorderList {

    // ── Approach 1: Brute Force — Use ArrayList ───────────────────────
    // Collect all nodes into a list, then relink using two pointers.
    // Time: O(n)  |  Space: O(n)
    public void reorderListBrute(ListNode head) {
        if (head == null) return;
        List<ListNode> nodes = new ArrayList<>();
        for (ListNode cur = head; cur != null; cur = cur.next) nodes.add(cur);
        int l = 0, r = nodes.size() - 1;
        while (l < r) {
            nodes.get(l).next = nodes.get(r);
            l++;
            if (l == r) break;
            nodes.get(r).next = nodes.get(l);
            r--;
        }
        nodes.get(l).next = null;
    }

    // ── Approach 2: Optimal — Find Mid + Reverse Second Half + Merge ──
    // 1. Find the middle (slow/fast pointers)
    // 2. Reverse the second half
    // 3. Interleave first and reversed second halves
    // Time: O(n)  |  Space: O(1)
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) return;

        // Step 1: Find middle
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next; fast = fast.next.next;
        }

        // Step 2: Reverse second half
        ListNode prev = null, curr = slow.next;
        slow.next = null; // cut the list
        while (curr != null) { ListNode next = curr.next; curr.next = prev; prev = curr; curr = next; }

        // Step 3: Merge two halves
        ListNode first = head, second = prev;
        while (second != null) {
            ListNode tmp1 = first.next, tmp2 = second.next;
            first.next  = second;
            second.next = tmp1;
            first  = tmp1;
            second = tmp2;
        }
    }
}
