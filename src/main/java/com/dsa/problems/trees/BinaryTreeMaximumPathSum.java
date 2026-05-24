package com.dsa.problems.trees;

import com.dsa.datastructures.TreeNode;

/**
 * ============================================================
 *  LC #124 — Binary Tree Maximum Path Sum           [HARD]
 * ============================================================
 * A path goes from any node to any node (not necessarily through root).
 * Return the maximum path sum.
 *
 * Example: [-10,9,20,null,null,15,7] → 42  (15→20→7)
 * ============================================================
 */
public class BinaryTreeMaximumPathSum {

    private int maxSum;

    // ── Approach 1: Brute Force — All root-to-any paths per node ──────
    // For each node, compute max path going through it. O(n²) overall.
    // (Omitted for brevity; see Approach 2 which is already optimal.)

    // ── Approach 2: Optimal — Post-order DFS ─────────────────────────
    // For each node, the path through it = node.val + max(leftGain,0) + max(rightGain,0).
    // The gain returned upward = node.val + max(leftGain, rightGain, 0).
    // Time: O(n)  |  Space: O(h)
    public int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE;
        gainFrom(root);
        return maxSum;
    }

    private int gainFrom(TreeNode node) {
        if (node == null) return 0;
        int leftGain  = Math.max(gainFrom(node.left),  0); // ignore negative subtrees
        int rightGain = Math.max(gainFrom(node.right), 0);
        // Path through this node (can't go up both sides to parent)
        maxSum = Math.max(maxSum, node.val + leftGain + rightGain);
        // Return the best single-arm gain to the parent
        return node.val + Math.max(leftGain, rightGain);
    }
}
