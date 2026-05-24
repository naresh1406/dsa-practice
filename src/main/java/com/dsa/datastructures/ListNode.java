package com.dsa.datastructures;

/**
 * Singly Linked List Node — used across all linked list problems.
 *
 * Example:  1 → 2 → 3 → null
 *   ListNode head = new ListNode(1);
 *   head.next     = new ListNode(2);
 *   head.next.next= new ListNode(3);
 */
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode() {}
    public ListNode(int val) { this.val = val; }
    public ListNode(int val, ListNode next) { this.val = val; this.next = next; }

    /** Build a linked list from an array. e.g. of([1,2,3]) → 1→2→3 */
    public static ListNode of(int... values) {
        if (values == null || values.length == 0) return null;
        ListNode dummy = new ListNode(0);
        ListNode curr  = dummy;
        for (int v : values) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    /** Convert linked list to readable string: [1 → 2 → 3] */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        ListNode curr = this;
        while (curr != null) {
            sb.append(curr.val);
            if (curr.next != null) sb.append(" → ");
            curr = curr.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
