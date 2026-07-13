package com.dsa.companies.tiktok;

import com.dsa.datastructures.TreeNode;

/**
 * ============================================================
 *  LC #124 — Binary Tree Maximum Path Sum                  [HARD]
 * ============================================================
 * Given the root of a binary tree, return the maximum path sum of any
 * non-empty path. A path is a sequence of nodes connected by parent-
 * child edges where no node appears more than once; it does NOT need
 * to pass through the root, and does NOT need to end at a leaf.
 *
 * Example:
 *  Input : root = [-10,9,20,null,null,15,7]
 *  Output: 42   (path: 15 -> 20 -> 7)
 *
 * Constraints:
 *  1 <= nodes <= 3*10^4, -1000 <= Node.val <= 1000
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: There are two DIFFERENT quantities to compute at every
 * node, and conflating them is the classic bug on this problem:
 *   1. What this node RETURNS to its parent — the best sum of a single
 *      downward chain through this node (node.val plus the BETTER of
 *      its two children's downward chains, never both, since a chain
 *      that continues to the parent can only leave the node on ONE
 *      side).
 *   2. What this node CONTRIBUTES toward the global answer WHILE being
 *      visited — the best path that "bends" at this node, which IS
 *      allowed to use both children simultaneously (node.val + left +
 *      right), because that path terminates here and never continues
 *      upward.
 * Negative subtrees are handled uniformly by clamping each child's
 * contribution at 0 (max(0, childSum)) — a negative branch is simply
 * never worth including, so we "drop" it instead of special-casing it.
 *
 * TRICK: a single post-order DFS computes both quantities per node in
 * O(1) extra work (reusing the already-computed left/right subtree
 * results), updating a global max as a side effect while returning
 * only the single-chain value upward.
 * ============================================================
 */
public class P124BinaryTreeMaximumPathSum {

    // ── APPROACH 1: Brute Force — recompute downward sums per node ────
    // Time : O(n^2) worst case (skewed tree)  |  Space: O(h)
    // For every node treat it as the path's "peak": independently
    // recompute the max downward sum of its left and right subtrees
    // from scratch and combine. Recomputing per-node downward sums
    // for every ancestor that visits them is what makes this O(n^2).
    private int globalMaxBrute;

    public int maxPathSumBruteForce(TreeNode root) {
        globalMaxBrute = Integer.MIN_VALUE;
        visitEveryNode(root);
        return globalMaxBrute;
    }

    private void visitEveryNode(TreeNode node) {
        if (node == null) return;
        int leftDown = maxDownwardSumFromScratch(node.left);
        int rightDown = maxDownwardSumFromScratch(node.right);
        globalMaxBrute = Math.max(globalMaxBrute, node.val + Math.max(0, leftDown) + Math.max(0, rightDown));
        visitEveryNode(node.left);
        visitEveryNode(node.right);
    }

    private int maxDownwardSumFromScratch(TreeNode node) {
        if (node == null) return 0;
        int left = Math.max(0, maxDownwardSumFromScratch(node.left));
        int right = Math.max(0, maxDownwardSumFromScratch(node.right));
        return node.val + Math.max(left, right);
    }

    // ── APPROACH 2: Optimal — single post-order DFS ────────────────────
    // Time : O(n)  |  Space: O(h)
    // TRICK: separate the RETURN value (single chain, for the parent)
    // from the GLOBAL MAX update (allowed to bend through both
    // children) — each node visited exactly once.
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

        // path that BENDS at this node -- both sides allowed, only affects global answer
        globalMax = Math.max(globalMax, node.val + left + right);

        // must return a SINGLE chain to the parent -- only one side
        return node.val + Math.max(left, right);
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P124BinaryTreeMaximumPathSum sol = new P124BinaryTreeMaximumPathSum();

        TreeNode root1 = TreeNode.of(1, 2, 3);
        System.out.println(sol.maxPathSumBruteForce(root1)); // 6 (2 -> 1 -> 3)
        System.out.println(sol.maxPathSum(root1));            // 6

        TreeNode root2 = TreeNode.of(-10, 9, 20, null, null, 15, 7);
        System.out.println(sol.maxPathSumBruteForce(root2)); // 42 (15 -> 20 -> 7)
        System.out.println(sol.maxPathSum(root2));            // 42

        TreeNode root3 = TreeNode.of(-3);
        System.out.println(sol.maxPathSumBruteForce(root3)); // -3 (single node, must include it)
        System.out.println(sol.maxPathSum(root3));            // -3

        TreeNode root4 = TreeNode.of(2, -1);
        System.out.println(sol.maxPathSumBruteForce(root4)); // 2 (drop the negative child)
        System.out.println(sol.maxPathSum(root4));            // 2
    }
}
