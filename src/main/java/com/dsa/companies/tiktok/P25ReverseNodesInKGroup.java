package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #25 — Reverse Nodes in k-Group                        [HARD]
 * ============================================================
 * Given a linked list, reverse the nodes k at a time and return the
 * modified list. k is a positive integer and is <= list length. If
 * the number of nodes is not a multiple of k, the leftover nodes at
 * the end are left as-is (not reversed).
 * You may not alter the node VALUES, only the links (i.e. O(1) extra
 * space beyond pointers is expected for the optimal solution).
 *
 * Example:
 *  Input : head = 1->2->3->4->5, k = 2
 *  Output: 2->1->4->3->5
 *
 * Constraints:
 *  1 <= list length <= 5000, 0 <= Node.val <= 1000, 1 <= k <= list length
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: "Reverse the whole list" is a single well-known
 * pointer-flipping loop. This problem just applies that idea
 * repeatedly to fixed-size CHUNKS, with two extra bits of bookkeeping:
 *   1. Before reversing a chunk, you must verify it actually HAS k
 *      nodes remaining — otherwise (per the problem) leave the
 *      remainder untouched.
 *   2. After reversing a chunk, the node that WAS the group's head is
 *      now its tail, and it must be relinked to the (recursively
 *      reversed) next group. So you need a pointer to the node BEFORE
 *      the group ("groupPrev") to attach the new group head, and the
 *      old group head (now tail) to attach the next group's result.
 *
 * THE TRICK for O(1) space (vs. the brute-force extra array): use a
 * dummy head node so the very first group's prev pointer isn't a
 * special case, then iteratively: (a) check k nodes exist from here,
 * (b) reverse them in place using the standard 3-pointer prev/curr/next
 * walk, (c) stitch groupPrev -> new head, old head -> next group's
 * start, (d) advance groupPrev to the old head (now tail) for the next
 * iteration.
 * ============================================================
 */
public class P25ReverseNodesInKGroup {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    // ── APPROACH 1: Brute Force — dump to array, reverse chunks, rebuild
    // Time : O(n)  |  Space: O(n) extra array
    // Conceptually simple: extract all values, reverse each k-sized
    // chunk in the array, then rebuild the linked list from scratch.
    // Violates the "O(1) extra space" spirit of the problem but is easy
    // to reason about and verify correctness against.
    public ListNode reverseKGroupBruteForce(ListNode head, int k) {
        List<Integer> values = new ArrayList<>();
        for (ListNode cur = head; cur != null; cur = cur.next) values.add(cur.val);

        int n = values.size();
        for (int start = 0; start + k <= n; start += k) {
            Collections.reverse(values.subList(start, start + k));
        }

        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    // ── APPROACH 2: Optimal — iterative in-place reversal, O(1) space ─
    // Time : O(n)  |  Space: O(1) (pointers only)
    // TRICK: dummy head avoids special-casing the first group; a
    // "groupPrev" pointer stitches each reversed group to the next.
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode groupPrev = dummy;

        while (true) {
            ListNode kth = getKthNode(groupPrev, k);
            if (kth == null) break; // fewer than k nodes remain — leave as-is

            ListNode groupNext = kth.next;

            // reverse the group [groupPrev.next .. kth]
            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;
            while (curr != groupNext) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            ListNode oldGroupHead = groupPrev.next; // now the tail of the reversed group
            groupPrev.next = kth;                   // kth is now the group's new head
            groupPrev = oldGroupHead;                // advance for the next group
        }

        return dummy.next;
    }

    private ListNode getKthNode(ListNode start, int k) {
        ListNode cur = start;
        for (int i = 0; i < k && cur != null; i++) cur = cur.next;
        return cur;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    private static ListNode build(int... values) {
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static String toStr(ListNode head) {
        StringBuilder sb = new StringBuilder();
        for (ListNode cur = head; cur != null; cur = cur.next) {
            sb.append(cur.val);
            if (cur.next != null) sb.append("->");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        P25ReverseNodesInKGroup sol = new P25ReverseNodesInKGroup();

        System.out.println(toStr(sol.reverseKGroup(build(1, 2, 3, 4, 5), 2)));         // 2->1->4->3->5
        System.out.println(toStr(sol.reverseKGroup(build(1, 2, 3, 4, 5), 3)));         // 3->2->1->4->5
        System.out.println(toStr(sol.reverseKGroup(build(1, 2, 3, 4, 5), 1)));         // 1->2->3->4->5
        System.out.println(toStr(sol.reverseKGroup(build(1, 2, 3, 4, 5), 5)));         // 5->4->3->2->1

        System.out.println(toStr(sol.reverseKGroupBruteForce(build(1, 2, 3, 4, 5), 2))); // 2->1->4->3->5
        System.out.println(toStr(sol.reverseKGroupBruteForce(build(1, 2, 3, 4, 5), 3))); // 3->2->1->4->5
    }
}
