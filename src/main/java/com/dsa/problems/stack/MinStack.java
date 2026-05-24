package com.dsa.problems.stack;

import java.util.Stack;

/**
 * ============================================================
 *  LC #155 — Min Stack                              [MEDIUM]
 * ============================================================
 * Design a stack that supports push, pop, top, and
 * retrieving the MINIMUM element — all in O(1) time.
 *
 * Approach: Two Stacks  →  All ops O(1) time | O(n) space
 *  mainStack  → stores all values normally.
 *  minStack   → stores the current minimum at each level.
 *               Top of minStack always = current min of mainStack.
 * ============================================================
 */
public class MinStack {

    private final Stack<Integer> mainStack;
    private final Stack<Integer> minStack;   // top = current minimum

    public MinStack() {
        mainStack = new Stack<>();
        minStack  = new Stack<>();
    }

    public void push(int val) {
        mainStack.push(val);
        // Push onto minStack: new min = min(val, current min)
        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        } else {
            minStack.push(minStack.peek());  // carry forward current min
        }
    }

    public void pop() {
        mainStack.pop();
        minStack.pop();  // always pop together
    }

    public int top() {
        return mainStack.peek();
    }

    public int getMin() {
        return minStack.peek();  // O(1) guaranteed
    }
}
