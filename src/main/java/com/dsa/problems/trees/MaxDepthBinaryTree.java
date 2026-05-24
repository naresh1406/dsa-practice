package com.dsa.problems.trees;

import com.dsa.datastructures.TreeNode;
import java.util.LinkedList;
import java.util.Queue;

/**
 * ============================================================
 *  LC #104 — Maximum Depth of Binary Tree           [EASY]
 * ============================================================
 * Given the root of a binary tree, return its maximum depth
 * (number of nodes along the longest root-to-leaf path).
 *
 * Example:
 *       3
 *      / \
 *     9  20
 *        / \
 *       15   7
 *  Output: 3
 *
 * Approach 1: DFS Recursive  →  O(n) time | O(h) space
 * Approach 2: BFS Iterative  →  O(n) time | O(n) space
 * ============================================================
 */
public class MaxDepthBinaryTree {

    // ── DFS (Recursive) ──────────────────────────────────────────────
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        int leftDepth  = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);
        return 1 + Math.max(leftDepth, rightDepth);
    }

    // ── BFS (Iterative Level-Order) ───────────────────────────────────
    public int maxDepthBFS(TreeNode root) {
        if (root == null) return 0;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int depth = 0;

        while (!queue.isEmpty()) {
            depth++;
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                if (node.left  != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }
        return depth;
    }
}
