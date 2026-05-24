package com.dsa.problems.trees;

import com.dsa.datastructures.TreeNode;
import java.util.*;

/**
 * ============================================================
 *  LC #230 — Kth Smallest Element in a BST          [MEDIUM]
 * ============================================================
 * Find the kth smallest element in a BST (1-indexed).
 *
 * Example: BST=[3,1,4,null,2], k=1 → 1
 * ============================================================
 */
public class KthSmallestInBST {

    // ── Approach 1: Brute Force — Collect all values ──────────────────
    // Inorder traversal gives sorted order in BST.
    // Time: O(n)  |  Space: O(n)
    public int kthSmallestBrute(TreeNode root, int k) {
        List<Integer> inorder = new ArrayList<>();
        inorderDFS(root, inorder);
        return inorder.get(k - 1);
    }
    private void inorderDFS(TreeNode node, List<Integer> list) {
        if (node == null) return;
        inorderDFS(node.left, list);
        list.add(node.val);
        inorderDFS(node.right, list);
    }

    // ── Approach 2: Optimal — Early-stop Iterative Inorder ───────────
    // Stop as soon as we've visited k nodes.
    // Time: O(H + k)  |  Space: O(H) where H = tree height
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        while (curr != null || !stack.isEmpty()) {
            while (curr != null) { stack.push(curr); curr = curr.left; }
            curr = stack.pop();
            if (--k == 0) return curr.val;
            curr = curr.right;
        }
        return -1;
    }
}
