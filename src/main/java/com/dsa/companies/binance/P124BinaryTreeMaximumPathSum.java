package com.dsa.companies.binance;

import com.dsa.datastructures.TreeNode;

/**
 * ============================================================
 *  LC #124 — Binary Tree Maximum Path Sum                 [HARD]
 * ============================================================
 * Given the root of a binary tree, return the maximum path sum of
 * any path. A path is any sequence of nodes connected by edges,
 * where each node appears at most once, and it does NOT need to
 * pass through the root.
 *
 * Example:
 *  Input : root = [-10,9,20,null,null,15,7]
 *  Output: 42   (path: 15 -> 20 -> 7)
 *
 * Constraints:
 *  1 <= nodes <= 3*10^4
 *  -1000 <= Node.val <= 1000
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: A path that "bends" at a node uses BOTH children's
 * downward contributions, but a path can only continue upward to the
 * node's parent through ONE side (you can't go down-left, through the
 * node, AND down-right, and then continue to the grandparent — that
 * would revisit the node's edge twice / not be a simple downward path
 * anymore). So there must be a strict separation between:
 *   - what a node RETURNS to its parent (the best single downward
 *     chain through this node: node.val + max(0, bestLeft, bestRight))
 *   - what a node CONTRIBUTES to the global answer while it's being
 *     visited (the best "bent" path through this node, allowed to use
 *     BOTH children: node.val + max(0,bestLeft) + max(0,bestRight))
 *
 * The max(0, ...) terms let us simply drop a negative subtree instead
 * of being forced to include it — that's how negative values are
 * handled without special-casing.
 *
 * TRICK: do this with ONE post-order DFS that returns the "return"
 * value while updating a global max with the "contribution" value at
 * every node. Computing both values is O(1) extra work per node since
 * the recursive calls already gave you bestLeft/bestRight once.
 * ============================================================
 */
public class P124BinaryTreeMaximumPathSum {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Time : O(n^2)  |  Space: O(h)
    // TRICK: for every node, independently recompute "max downward sum"
    //        for its left and right subtrees from scratch, combine them
    //        as node.val + max(0,left) + max(0,right), and keep a global
    //        max. The repeated recomputation of downward sums for every
    //        node in the tree (not just the current one) is what makes
    //        this O(n^2) on a skewed tree.
    private int globalMaxBrute;

    public int maxPathSumBrute(TreeNode root) {
        globalMaxBrute = Integer.MIN_VALUE;
        visitEveryNode(root);
        return globalMaxBrute;
    }

    private void visitEveryNode(TreeNode node) {
        if (node == null) return;
        int leftDown = maxDownwardSum(node.left);
        int rightDown = maxDownwardSum(node.right);
        globalMaxBrute = Math.max(globalMaxBrute, node.val + Math.max(0, leftDown) + Math.max(0, rightDown));
        visitEveryNode(node.left);
        visitEveryNode(node.right);
    }

    // recomputed independently for every ancestor that calls it -> O(n) per call, O(n^2) total
    private int maxDownwardSum(TreeNode node) {
        if (node == null) return 0;
        int left = Math.max(0, maxDownwardSum(node.left));
        int right = Math.max(0, maxDownwardSum(node.right));
        return node.val + Math.max(left, right);
    }

    // ── APPROACH 2: Optimal — single post-order DFS ────────────────────
    // Time : O(n)  |  Space: O(h)
    // TRICK: the RETURN value (single chain, for the parent to use) and
    //        the GLOBAL MAX update (allowed to bend through both
    //        children) use different formulas — that's the entire crux.
    //        Each node is visited exactly once.
    private int globalMax;

    public int maxPathSum(TreeNode root) {
        globalMax = Integer.MIN_VALUE;
        maxDownward(root);
        return globalMax;
    }

    private int maxDownward(TreeNode node) {
        if (node == null) return 0;

        int left = Math.max(0, maxDownward(node.left));   // drop negative subtrees
        int right = Math.max(0, maxDownward(node.right));

        // contribution if the path BENDS at this node (uses both sides) -- only for the global answer
        globalMax = Math.max(globalMax, node.val + left + right);

        // what we RETURN upward must be a single chain -- only one side
        return node.val + Math.max(left, right);
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P124BinaryTreeMaximumPathSum sol = new P124BinaryTreeMaximumPathSum();

        TreeNode root1 = TreeNode.of(1, 2, 3);
        System.out.println(sol.maxPathSumBrute(root1)); // 6 (2 -> 1 -> 3)
        System.out.println(sol.maxPathSum(root1));      // 6

        TreeNode root2 = TreeNode.of(-10, 9, 20, null, null, 15, 7);
        System.out.println(sol.maxPathSumBrute(root2)); // 42 (15 -> 20 -> 7)
        System.out.println(sol.maxPathSum(root2));      // 42

        TreeNode root3 = TreeNode.of(-3);
        System.out.println(sol.maxPathSumBrute(root3)); // -3 (single node, forced to include it)
        System.out.println(sol.maxPathSum(root3));      // -3

        TreeNode root4 = TreeNode.of(2, -1);
        System.out.println(sol.maxPathSumBrute(root4)); // 2 (drop the negative child)
        System.out.println(sol.maxPathSum(root4));      // 2
    }
}
