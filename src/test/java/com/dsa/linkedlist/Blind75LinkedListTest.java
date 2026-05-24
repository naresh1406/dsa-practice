package com.dsa.linkedlist;

import com.dsa.datastructures.ListNode;
import com.dsa.problems.linkedlist.*;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class Blind75LinkedListTest {

    private int[] toArr(ListNode n) {
        java.util.List<Integer> l = new java.util.ArrayList<>();
        while (n != null) { l.add(n.val); n = n.next; }
        return l.stream().mapToInt(Integer::intValue).toArray();
    }

    // ── Remove Nth From End ──────────────────────────────────────────
    @Test void removeNth()    { assertThat(toArr(new RemoveNthFromEnd().removeNthFromEnd(ListNode.of(1,2,3,4,5),2))).containsExactly(1,2,3,5); }
    @Test void removeNthOne() { assertThat(toArr(new RemoveNthFromEnd().removeNthFromEnd(ListNode.of(1),1))).isEmpty(); }
    @Test void removeNthTwo() { assertThat(toArr(new RemoveNthFromEnd().removeNthFromEnd(ListNode.of(1,2),1))).containsExactly(1); }

    // ── Merge K Sorted Lists ─────────────────────────────────────────
    @Test void mergeK() {
        ListNode[] lists = {ListNode.of(1,4,5), ListNode.of(1,3,4), ListNode.of(2,6)};
        assertThat(toArr(new MergeKSortedLists().mergeKLists(lists))).containsExactly(1,1,2,3,4,4,5,6);
    }
    @Test void mergeKDivide() {
        ListNode[] lists = {ListNode.of(1,4,5), ListNode.of(1,3,4), ListNode.of(2,6)};
        assertThat(toArr(new MergeKSortedLists().mergeKListsDivide(lists))).containsExactly(1,1,2,3,4,4,5,6);
    }

    // ── Reorder List ─────────────────────────────────────────────────
    @Test void reorderList() {
        ListNode head = ListNode.of(1,2,3,4);
        new ReorderList().reorderList(head);
        assertThat(toArr(head)).containsExactly(1,4,2,3);
    }
    @Test void reorderListOdd() {
        ListNode head = ListNode.of(1,2,3,4,5);
        new ReorderList().reorderList(head);
        assertThat(toArr(head)).containsExactly(1,5,2,4,3);
    }
}
