package com.dsa.problems.trees;

import com.dsa.datastructures.TreeNode;
import java.util.*;

/**
 * ============================================================
 *  LC #100 — Same Tree                              [EASY]
 * ============================================================
 * Given roots of two binary trees, check if they are the same.
 *
 * Example: [1,2,3] and [1,2,3] → true  |  [1,2] and [1,null,2] → false
 * ============================================================
 */
public class SameTree {

    // ── Approach 1: Recursive DFS ────────────────────────────────────
    // Compare node values and recurse on children.
    // Time: O(n)  |  Space: O(h) stack
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;
        if (p.val != q.val) return false;
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    // ── Approach 2: Iterative BFS ─────────────────────────────────────
    // Use a queue to compare nodes level by level.
    // Time: O(n)  |  Space: O(n)
    public boolean isSameTreeBFS(TreeNode p, TreeNode q) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(p); queue.offer(q);
        while (!queue.isEmpty()) {
            TreeNode a = queue.poll(), b = queue.poll();
            if (a == null && b == null) continue;
            if (a == null || b == null || a.val != b.val) return false;
            queue.offer(a.left);  queue.offer(b.left);
            queue.offer(a.right); queue.offer(b.right);
        }
        return true;
    }
}
