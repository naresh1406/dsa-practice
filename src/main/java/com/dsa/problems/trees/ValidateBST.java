package com.dsa.problems.trees;

import com.dsa.datastructures.TreeNode;

/**
 * ============================================================
 *  LC #98 — Validate Binary Search Tree             [MEDIUM]
 * ============================================================
 * Given the root of a binary tree, determine if it is a valid BST.
 *
 * BST rules:
 *  - Left subtree values < node value
 *  - Right subtree values > node value
 *  - Both subtrees must also be valid BSTs
 *
 * Example:
 *       5
 *      / \
 *     1   4     → false  (4's right child 3 is NOT > 5)
 *        / \
 *       3   6
 *
 * Approach: DFS with min/max bounds  →  O(n) time | O(h) space
 *  Pass valid range [min, max] down the tree.
 *  Every node must satisfy: min < node.val < max
 * ============================================================
 */
public class ValidateBST {

    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long min, long max) {
        if (node == null) return true;

        if (node.val <= min || node.val >= max) return false;

        return validate(node.left,  min,       node.val)   // left must be < node.val
            && validate(node.right, node.val,  max);        // right must be > node.val
    }
}
