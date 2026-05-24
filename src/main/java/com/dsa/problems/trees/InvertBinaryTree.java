package com.dsa.problems.trees;

import com.dsa.datastructures.TreeNode;

/**
 * ============================================================
 *  LC #226 — Invert Binary Tree                     [EASY]
 * ============================================================
 * Given the root of a binary tree, invert it (mirror it),
 * and return the root.
 *
 * Example:
 *   Input :      4              Output:      4
 *               / \                         / \
 *              2   7                       7   2
 *             / \ / \                     / \ / \
 *            1  3 6  9                   9  6 3  1
 *
 * Approach: DFS Recursive  →  O(n) time | O(h) space
 *  Recursively swap left and right children at every node.
 * ============================================================
 */
public class InvertBinaryTree {

    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;

        // Swap left and right children
        TreeNode temp  = root.left;
        root.left      = root.right;
        root.right     = temp;

        // Recursively invert subtrees
        invertTree(root.left);
        invertTree(root.right);

        return root;
    }
}
