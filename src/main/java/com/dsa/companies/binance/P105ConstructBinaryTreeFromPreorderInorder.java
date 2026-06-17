package com.dsa.companies.binance;

import com.dsa.datastructures.TreeNode;

import java.util.HashMap;
import java.util.Map;

/**
 * ============================================================
 *  LC #105 — Construct Binary Tree from Preorder           [MEDIUM]
 *            and Inorder Traversal
 * ============================================================
 * Given two integer arrays preorder and inorder where preorder is the
 * preorder traversal of a binary tree and inorder is the inorder
 * traversal of the SAME tree, construct and return the binary tree.
 *
 * Example:
 *  Input : preorder=[3,9,20,15,7], inorder=[9,3,15,20,7]
 *  Output: [3,9,20,null,null,15,7]
 *
 * Constraints:
 *  1 <= nodes <= 3000
 *  All values are unique.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: preorder[0] is ALWAYS the root of whatever subtree
 * you're currently building (root, then left subtree, then right
 * subtree). If you find that same value's position in the inorder
 * slice, everything to its LEFT in inorder is the left subtree and
 * everything to its RIGHT is the right subtree (since inorder is
 * left-root-right). So: pick root from preorder, split inorder
 * around it, recurse on both halves -- using sizes to also split the
 * preorder array correctly.
 *
 * TRICK (the only real optimization here): finding "the root's index
 * in inorder" by linear scan, repeated at every recursive call, is
 * the O(n^2) bottleneck. Precompute value -> index for inorder ONCE
 * in a HashMap so every lookup is O(1). Additionally, avoid slicing
 * sub-arrays (which itself costs O(n) per call); instead track a
 * single shared preorder index (since preorder is always consumed in
 * left-to-right order: root, then entire left subtree, then entire
 * right subtree) and pass (inorder) bounds [left, right] by index
 * instead of by copying arrays.
 * ============================================================
 */
public class P105ConstructBinaryTreeFromPreorderInorder {

    // ── APPROACH 1: Brute Force ───────────────────────────────────────
    // Time : O(n^2)  |  Space: O(n) (sub-array copies + recursion stack)
    // TRICK: preorder[0] is the root; linearly scan inorder for its
    //        index every single call, then physically copy left/right
    //        sub-arrays for both preorder and inorder before recursing.
    public TreeNode buildTreeBrute(int[] preorder, int[] inorder) {
        if (preorder.length == 0) return null;

        int rootVal = preorder[0];
        TreeNode root = new TreeNode(rootVal);

        int rootIdx = 0;
        for (int i = 0; i < inorder.length; i++) {
            if (inorder[i] == rootVal) { rootIdx = i; break; }
        }

        int[] leftInorder = slice(inorder, 0, rootIdx);
        int[] rightInorder = slice(inorder, rootIdx + 1, inorder.length);
        int[] leftPreorder = slice(preorder, 1, 1 + rootIdx);
        int[] rightPreorder = slice(preorder, 1 + rootIdx, preorder.length);

        root.left = buildTreeBrute(leftPreorder, leftInorder);
        root.right = buildTreeBrute(rightPreorder, rightInorder);
        return root;
    }

    private int[] slice(int[] arr, int from, int to) {
        int[] result = new int[to - from];
        System.arraycopy(arr, from, result, 0, to - from);
        return result;
    }

    // ── APPROACH 2: Optimal — HashMap index lookup + shared cursor ────
    // Time : O(n)  |  Space: O(n) for the map + O(h) recursion stack
    // TRICK: HashMap gives O(1) root lookups in inorder. A single
    //        instance-field preorder index advances monotonically
    //        because preorder visits root, full-left-subtree, then
    //        full-right-subtree -- exactly the order we recurse in.
    //        Bounds into inorder are tracked by index, never copied.
    private Map<Integer, Integer> inorderIndex;
    private int preorderCursor;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        inorderIndex = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderIndex.put(inorder[i], i);
        }
        preorderCursor = 0;
        return buildTreeHelper(preorder, 0, inorder.length - 1);
    }

    private TreeNode buildTreeHelper(int[] preorder, int inLeft, int inRight) {
        if (inLeft > inRight) return null;

        int rootVal = preorder[preorderCursor++];
        TreeNode root = new TreeNode(rootVal);

        int rootIdx = inorderIndex.get(rootVal);
        root.left = buildTreeHelper(preorder, inLeft, rootIdx - 1);
        root.right = buildTreeHelper(preorder, rootIdx + 1, inRight);
        return root;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P105ConstructBinaryTreeFromPreorderInorder sol = new P105ConstructBinaryTreeFromPreorderInorder();

        int[] preorder1 = {3, 9, 20, 15, 7};
        int[] inorder1 = {9, 3, 15, 20, 7};
        System.out.println(sol.buildTreeBrute(preorder1, inorder1)); // [3, 9, 20, null, null, 15, 7]
        System.out.println(sol.buildTree(preorder1, inorder1));      // [3, 9, 20, null, null, 15, 7]

        int[] preorder2 = {-1};
        int[] inorder2 = {-1};
        System.out.println(sol.buildTreeBrute(preorder2, inorder2)); // [-1]
        System.out.println(sol.buildTree(preorder2, inorder2));      // [-1]

        int[] preorder3 = {1, 2, 3, 4};
        int[] inorder3 = {4, 3, 2, 1};
        System.out.println(sol.buildTreeBrute(preorder3, inorder3)); // left-skewed: [1, 2, null, 3, null, 4]
        System.out.println(sol.buildTree(preorder3, inorder3));      // same
    }
}
