package com.dsa.linkedlist;

import com.dsa.datastructures.ListNode;
import com.dsa.problems.linkedlist.ReverseLinkedList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class ReverseLinkedListTest {

    private ReverseLinkedList solution;

    @BeforeEach void setUp() { solution = new ReverseLinkedList(); }

    private int[] toArray(ListNode node) {
        java.util.List<Integer> list = new java.util.ArrayList<>();
        while (node != null) { list.add(node.val); node = node.next; }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    @Test
    void reverseFiveNodes() {
        assertThat(toArray(solution.reverseList(ListNode.of(1,2,3,4,5))))
            .containsExactly(5,4,3,2,1);
    }

    @Test
    void reverseTwoNodes() {
        assertThat(toArray(solution.reverseList(ListNode.of(1,2))))
            .containsExactly(2,1);
    }

    @Test
    void singleNode() {
        assertThat(toArray(solution.reverseList(ListNode.of(1))))
            .containsExactly(1);
    }

    @Test
    void nullList() {
        assertThat(solution.reverseList(null)).isNull();
    }

    @Test
    void recursiveVersion() {
        assertThat(toArray(solution.reverseListRecursive(ListNode.of(1,2,3,4,5))))
            .containsExactly(5,4,3,2,1);
    }
}
