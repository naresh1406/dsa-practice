package com.dsa.companies.noon;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * ============================================================
 *  LC #232 — Implement Queue using Stacks                [EASY]
 * ============================================================
 * Implement a FIFO queue using only stack operations (push, pop,
 * peek, isEmpty).
 *
 * Example:
 *  push(1); push(2); peek() -> 1; pop() -> 1; isEmpty() -> false
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: A single stack reverses order (LIFO); you need that
 * reversal applied TWICE to get back to FIFO order. The only design
 * decision is WHEN you pay for the reversal — on every enqueue, or
 * lazily on dequeue.
 *
 * TRICK 1 (expensive enqueue): On every push, move everything out of
 * the main stack into an auxiliary stack, push the new element onto
 * the now-empty main stack (so it ends up at the BOTTOM, i.e. it'll
 * be the LAST one popped — which is correct, since it's the most
 * recently added), then move everything back from auxiliary to main.
 * This keeps the main stack always in queue order, front at the top.
 * push = O(n), pop/peek = O(1).
 *
 * TRICK 2 (amortized O(1) — Optimal): Use stack `in` for all pushes,
 * and stack `out` for all pops, paying the reversal cost ONLY when
 * `out` runs dry. When that happens, dump ALL of `in` into `out` in
 * one shot — this naturally reverses order, so `out`'s top is now the
 * OLDEST element (FIFO front). Each element gets pushed onto `in`
 * once and moved to `out` at most once across its entire lifetime, so
 * even though a single dequeue call can be O(n) in the worst case,
 * the AMORTIZED cost per operation averaged over any sequence of
 * calls is O(1) (classic amortized-analysis argument, same idea as
 * dynamic array resizing).
 * ============================================================
 */
public class QueueUsingTwoStacks {

    // ── APPROACH 1: Expensive Enqueue ─────────────────────────────────
    // push : O(n)  |  pop/peek : O(1)
    static class QueueExpensiveEnqueue {
        private final Deque<Integer> main = new ArrayDeque<>();
        private final Deque<Integer> aux = new ArrayDeque<>();

        public void push(int x) {
            while (!main.isEmpty()) aux.push(main.pop());
            main.push(x);
            while (!aux.isEmpty()) main.push(aux.pop());
        }

        public int pop() { return main.pop(); }
        public int peek() { return main.peek(); }
        public boolean isEmpty() { return main.isEmpty(); }
    }

    // ── APPROACH 2: Amortized O(1) — Optimal ──────────────────────────
    // push : O(1)  |  pop/peek : O(1) amortized (O(n) worst case, rare)
    static class QueueAmortized {
        private final Deque<Integer> in = new ArrayDeque<>();
        private final Deque<Integer> out = new ArrayDeque<>();

        public void push(int x) {
            in.push(x);
        }

        public int pop() {
            transferIfNeeded();
            return out.pop();
        }

        public int peek() {
            transferIfNeeded();
            return out.peek();
        }

        public boolean isEmpty() {
            return in.isEmpty() && out.isEmpty();
        }

        private void transferIfNeeded() {
            if (out.isEmpty()) {
                while (!in.isEmpty()) out.push(in.pop());
            }
        }
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        QueueExpensiveEnqueue q1 = new QueueExpensiveEnqueue();
        q1.push(1); q1.push(2); q1.push(3);
        System.out.println(q1.peek()); // 1
        System.out.println(q1.pop());  // 1
        System.out.println(q1.pop());  // 2
        q1.push(4);
        System.out.println(q1.pop());  // 3
        System.out.println(q1.pop());  // 4

        QueueAmortized q2 = new QueueAmortized();
        q2.push(1); q2.push(2);
        System.out.println(q2.peek()); // 1
        System.out.println(q2.pop());  // 1
        System.out.println(q2.isEmpty()); // false
        q2.push(3);
        System.out.println(q2.pop());  // 2
        System.out.println(q2.pop());  // 3
        System.out.println(q2.isEmpty()); // true
    }
}
