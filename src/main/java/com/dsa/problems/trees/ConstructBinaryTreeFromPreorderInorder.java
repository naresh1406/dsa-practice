package com.dsa.problems.trees;

import com.dsa.datastructures.TreeNode;
import java.util.HashMap;

/**
 * ============================================================
 *  LC #105 — Construct Binary Tree from Preorder & Inorder [MEDIUM]
 * ============================================================
 * Build the tree from preorder and inorder traversal arrays.
 *
 * Preorder: [3,9,20,15,7]
 * Inorder:  [9,3,15,20,7]
 * → Tree: [3,9,20,null,null,15,7]
 * ============================================================
 */
public class ConstructBinaryTreeFromPreorderInorder {

    // ── Approach 1: Brute Force — Linear search in inorder ───────────
    // Recursively find root in inorder by scanning.
    // Time: O(n²)  |  Space: O(n) stack
    private int preIdx = 0;
    public TreeNode buildTreeBrute(int[] preorder, int[] inorder) {
        return build(preorder, inorder, 0, inorder.length - 1);
    }
    private TreeNode build(int[] pre, int[] in, int inLeft, int inRight) {
        if (inLeft > inRight) return null;
        int rootVal = pre[preIdx++];
        TreeNode root = new TreeNode(rootVal);
        int inIdx = inLeft;
        while (in[inIdx] != rootVal) inIdx++;
        root.left  = build(pre, in, inLeft,    inIdx - 1);
        root.right = build(pre, in, inIdx + 1, inRight);
        return root;
    }

    // ── Approach 2: Optimal — HashMap for O(1) inorder lookup ────────
    // Time: O(n)  |  Space: O(n)
    private int preIndex = 0;
    private HashMap<Integer, Integer> inMap = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for (int i = 0; i < inorder.length; i++) inMap.put(inorder[i], i);
        return buildOpt(preorder, 0, inorder.length - 1);
    }
    private TreeNode buildOpt(int[] pre, int inLeft, int inRight) {
        if (inLeft > inRight) return null;
        int rootVal = pre[preIndex++];
        TreeNode root = new TreeNode(rootVal);
        int inIdx = inMap.get(rootVal);
        root.left  = buildOpt(pre, inLeft,    inIdx - 1);
        root.right = buildOpt(pre, inIdx + 1, inRight);
        return root;
    }
}
