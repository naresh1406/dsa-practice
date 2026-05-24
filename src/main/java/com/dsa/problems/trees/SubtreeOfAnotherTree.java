package com.dsa.problems.trees;

import com.dsa.datastructures.TreeNode;

/**
 * ============================================================
 *  LC #572 — Subtree of Another Tree                [EASY]
 * ============================================================
 * Given roots of two trees root and subRoot, return true if
 * subRoot is a subtree of root.
 *
 * Example: root=[3,4,5,1,2], subRoot=[4,1,2] → true
 * ============================================================
 */
public class SubtreeOfAnotherTree {

    // ── Approach 1: Brute Force — Check every node ───────────────────
    // For every node in root, check if the subtree rooted there equals subRoot.
    // Time: O(m*n)  |  Space: O(h)
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) return false;
        if (isSameTree(root, subRoot)) return true;
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null || p.val != q.val) return false;
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    // ── Approach 2: Serialize + String matching ───────────────────────
    // Serialize both trees; check if subRoot's string is a substring.
    // Use '#' delimiters to avoid partial matches.
    // Time: O(m+n)  |  Space: O(m+n)
    public boolean isSubtreeSerial(TreeNode root, TreeNode subRoot) {
        String rootStr    = serialize(root);
        String subRootStr = serialize(subRoot);
        return rootStr.contains(subRootStr);
    }
    private String serialize(TreeNode node) {
        if (node == null) return "#null";
        return "#" + node.val + serialize(node.left) + serialize(node.right);
    }
}
