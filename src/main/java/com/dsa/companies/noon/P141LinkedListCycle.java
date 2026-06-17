package com.dsa.companies.noon;

import com.dsa.datastructures.ListNode;

import java.util.HashSet;
import java.util.Set;

/**
 * ============================================================
 *  LC #141 — Linked List Cycle  (+ #142 Cycle Start)      [EASY/MEDIUM]
 * ============================================================
 * Given head of a linked list, determine if the linked list has a
 * cycle. As a follow-up (LC142), if a cycle exists, return the node
 * where the cycle begins.
 *
 * Example:
 *  Input : 3 -> 2 -> 0 -> -4 -> (back to 2)
 *  Output: true ; cycle starts at node with value 2
 *
 * Constraints:
 *  0 <= number of nodes <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: A cycle means SOME node is reachable from itself by
 * following .next repeatedly. The brute-force way to detect that is
 * to remember every node you've visited (HashSet) — if you ever see a
 * repeat, there's a cycle. That costs O(n) extra space.
 *
 * TRICK (Floyd's Tortoise and Hare): Use two pointers moving at
 * different speeds — slow advances 1 step, fast advances 2 steps. If
 * there's no cycle, fast hits null first. If there IS a cycle, fast
 * eventually LAPS slow inside the loop and they meet — because the
 * gap between them shrinks by exactly 1 each iteration once both are
 * inside the cycle, so it must hit 0. This needs O(1) space instead
 * of O(n).
 *
 * FOLLOW-UP TRICK (find the cycle's start node, LC142): Once slow and
 * fast meet inside the cycle, reset a third pointer to head and
 * advance it AND slow one step at a time — they meet exactly at the
 * cycle's entry node. Why this works (the math):
 *   Let L = distance from head to cycle start, C = cycle length,
 *   and let the meeting point be k steps into the cycle from the
 *   start. When slow and fast meet:
 *     slow traveled  = L + k
 *     fast traveled  = L + k + m*C   (m = extra laps fast did)
 *   Since fast moves 2x slow's speed: 2(L+k) = L+k+m*C → L+k = m*C
 *   → L = m*C - k. Starting a pointer from head and one from the
 *   meeting point, both moving 1 step at a time, they reach the cycle
 *   start simultaneously after exactly L steps — because m*C-k steps
 *   from the meeting point lands exactly L steps further "around" at
 *   the start (the cycle wraps every C steps, so the extra m*C laps
 *   are free).
 * ============================================================
 */
public class P141LinkedListCycle {

    // ── APPROACH 1: Brute Force — HashSet of visited nodes ───────────
    // Time : O(n)  |  Space: O(n)
    public boolean hasCycleBrute(ListNode head) {
        Set<ListNode> visited = new HashSet<>();
        ListNode curr = head;
        while (curr != null) {
            if (!visited.add(curr)) return true; // add() returns false if already present
            curr = curr.next;
        }
        return false;
    }

    // ── APPROACH 2: Floyd's Cycle Detection (Optimal) ─────────────────
    // Time : O(n)  |  Space: O(1)
    public boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    // ── FOLLOW-UP (LC142): Find the node where the cycle begins ──────
    // Time : O(n)  |  Space: O(1)
    public ListNode detectCycleStart(ListNode head) {
        ListNode slow = head, fast = head;
        boolean cycleFound = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) { cycleFound = true; break; }
        }
        if (!cycleFound) return null;

        ListNode ptr = head;
        while (ptr != slow) {
            ptr = ptr.next;
            slow = slow.next;
        }
        return ptr;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P141LinkedListCycle sol = new P141LinkedListCycle();

        // build 3 -> 2 -> 0 -> -4 -> back to node(2)
        ListNode head = ListNode.of(3, 2, 0, -4);
        ListNode cycleEntry = head.next; // node with value 2
        ListNode tail = head;
        while (tail.next != null) tail = tail.next;
        tail.next = cycleEntry;

        System.out.println(sol.hasCycle(head));               // true
        System.out.println(sol.hasCycleBrute(head));           // true
        System.out.println(sol.detectCycleStart(head).val);    // 2

        ListNode noCycle = ListNode.of(1, 2, 3, 4);
        System.out.println(sol.hasCycle(noCycle));             // false
        System.out.println(sol.detectCycleStart(noCycle));     // null
    }
}
