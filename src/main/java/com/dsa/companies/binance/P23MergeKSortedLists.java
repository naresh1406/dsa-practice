package com.dsa.companies.binance;

import com.dsa.datastructures.ListNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/**
 * ============================================================
 *  LC #23 — Merge K Sorted Lists                            [HARD]
 * ============================================================
 * You are given an array of k linked-lists lists, each linked-list is
 * sorted in ascending order. Merge all the linked-lists into one sorted
 * linked-list and return it.
 *
 * Example:
 *  Input : lists = [[1,4,5],[1,3,4],[2,6]]
 *  Output: [1,1,2,3,4,4,5,6]
 *
 * Constraints:
 *  k == lists.length
 *  0 <= k <= 10^4
 *  0 <= lists[i].length <= 500
 *  -10^4 <= lists[i][j] <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: merging 2 sorted lists is the easy O(n) primitive everyone
 * knows from merge sort. The whole problem is really "how do we reuse
 * that primitive efficiently across k lists?"
 *
 * NAIVE: merge list 1 into the result, then list 2, then list 3, ... —
 * each merge touches the whole result-so-far, giving O(N*k) overall
 * (N = total nodes). That's the trap to avoid.
 *
 * TRICK #1 (heap): instead of merging lists one at a time, merge them
 * NODE BY NODE. Keep the current head of every list in a min-heap; the
 * heap root is always the smallest unconsumed node across ALL lists.
 * Pop it, append to the result, push its `.next`. O(N log k).
 *
 * TRICK #2 (divide & conquer, the truly optimal shape): pair lists up
 * and merge each pair (this is just the 2-list merge), halving the
 * number of lists each round — exactly like the merge step of merge
 * sort, but merging whole lists instead of array halves. log k rounds,
 * each doing O(N) work total ⇒ O(N log k), with no heap bookkeeping
 * overhead at all.
 * ============================================================
 */
public class P23MergeKSortedLists {

    // ── APPROACH 1: Brute Force — collect, sort, rebuild ───────────────
    // Time : O(N log N)  |  Space: O(N)
    // Ignore that the lists are already sorted; just gather every value
    // and sort from scratch.
    public ListNode mergeKListsBruteForce(ListNode[] lists) {
        List<Integer> values = new ArrayList<>();
        for (ListNode node : lists) {
            while (node != null) {
                values.add(node.val);
                node = node.next;
            }
        }
        Collections.sort(values);

        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : values) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    // ── APPROACH 2: Priority Queue — merge node-by-node ────────────────
    // Time : O(N log k)  |  Space: O(k) for the heap
    // TRICK: heap holds at most one node per list at a time — the
    // smallest "still in play" candidate from each list.
    public ListNode mergeKListsHeap(ListNode[] lists) {
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode node : lists) {
            if (node != null) minHeap.offer(node);
        }

        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        while (!minHeap.isEmpty()) {
            ListNode smallest = minHeap.poll();
            curr.next = smallest;
            curr = curr.next;
            if (smallest.next != null) minHeap.offer(smallest.next);
        }
        return dummy.next;
    }

    // ── APPROACH 3: Optimal — Divide & Conquer pairwise merge ──────────
    // Time : O(N log k)  |  Space: O(1) extra (besides recursion/array)
    // TRICK: same shape as merge sort — halve the number of lists each
    // round by merging adjacent pairs, until one list remains.
    public ListNode mergeKListsDivideConquer(ListNode[] lists) {
        if (lists.length == 0) return null;
        List<ListNode> round = new ArrayList<>(List.of(lists));

        while (round.size() > 1) {
            List<ListNode> next = new ArrayList<>();
            for (int i = 0; i < round.size(); i += 2) {
                ListNode a = round.get(i);
                ListNode b = (i + 1 < round.size()) ? round.get(i + 1) : null;
                next.add(mergeTwoLists(a, b));
            }
            round = next;
        }
        return round.get(0);
    }

    private ListNode mergeTwoLists(ListNode a, ListNode b) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        while (a != null && b != null) {
            if (a.val <= b.val) {
                curr.next = a;
                a = a.next;
            } else {
                curr.next = b;
                b = b.next;
            }
            curr = curr.next;
        }
        curr.next = (a != null) ? a : b;
        return dummy.next;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P23MergeKSortedLists sol = new P23MergeKSortedLists();

        ListNode[] lists1 = {ListNode.of(1, 4, 5), ListNode.of(1, 3, 4), ListNode.of(2, 6)};
        System.out.println(sol.mergeKListsBruteForce(lists1)); // [1 → 1 → 2 → 3 → 4 → 4 → 5 → 6]

        ListNode[] lists2 = {ListNode.of(1, 4, 5), ListNode.of(1, 3, 4), ListNode.of(2, 6)};
        System.out.println(sol.mergeKListsHeap(lists2)); // [1 → 1 → 2 → 3 → 4 → 4 → 5 → 6]

        ListNode[] lists3 = {ListNode.of(1, 4, 5), ListNode.of(1, 3, 4), ListNode.of(2, 6)};
        System.out.println(sol.mergeKListsDivideConquer(lists3)); // [1 → 1 → 2 → 3 → 4 → 4 → 5 → 6]

        ListNode[] empty = {};
        System.out.println(sol.mergeKListsDivideConquer(empty)); // null

        ListNode[] withNulls = {null, ListNode.of(1)};
        System.out.println(sol.mergeKListsHeap(withNulls)); // [1]
    }
}
