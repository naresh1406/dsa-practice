package com.dsa.problems.trees;

import com.dsa.datastructures.TreeNode;

/**
 * ============================================================
 *  LC #235 — Lowest Common Ancestor of a BST        [MEDIUM]
 * ============================================================
 * Find the LCA of two nodes p and q in a BST.
 * LCA = lowest node that has both p and q as descendants.
 *
 * Example: BST=[6,2,8,0,4,7,9,null,null,3,5], p=2, q=8 → 6
 * ============================================================
 */
public class LowestCommonAncestorBST {

    // ── Approach 1: Recursive ────────────────────────────────────────
    // Use BST property: if both p,q < node → LCA is in left subtree.
    //                  if both p,q > node → LCA is in right subtree.
    //                  else → current node is the LCA.
    // Time: O(h)  |  Space: O(h) stack
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (p.val < root.val && q.val < root.val) return lowestCommonAncestor(root.left,  p, q);
        if (p.val > root.val && q.val > root.val) return lowestCommonAncestor(root.right, p, q);
        return root; // split point = LCA
    }

    // ── Approach 2: Iterative ─────────────────────────────────────────
    // Time: O(h)  |  Space: O(1)
    public TreeNode lowestCommonAncestorIter(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode node = root;
        while (node != null) {
            if (p.val < node.val && q.val < node.val)       node = node.left;
            else if (p.val > node.val && q.val > node.val)  node = node.right;
            else return node;
        }
        return null;
    }
}
