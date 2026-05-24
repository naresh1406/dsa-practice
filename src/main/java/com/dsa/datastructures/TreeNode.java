package com.dsa.datastructures;

import java.util.*;

/**
 * Binary Tree Node — used across all tree/graph problems.
 *
 *       1
 *      / \
 *     2   3
 *
 *  TreeNode root = new TreeNode(1);
 *  root.left  = new TreeNode(2);
 *  root.right = new TreeNode(3);
 */
public class TreeNode {
    public int val;
    public TreeNode left, right;

    public TreeNode() {}
    public TreeNode(int val) { this.val = val; }
    public TreeNode(int val, TreeNode left, TreeNode right) {
        this.val   = val;
        this.left  = left;
        this.right = right;
    }

    /**
     * Build a tree from level-order array (LeetCode style).
     * null means no node at that position.
     *
     * e.g. of(new Integer[]{1, 2, 3, null, null, 4, 5})
     *       1
     *      / \
     *     2   3
     *        / \
     *       4   5
     */
    public static TreeNode of(Integer... values) {
        if (values == null || values.length == 0 || values[0] == null) return null;

        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;

        while (!queue.isEmpty() && i < values.length) {
            TreeNode curr = queue.poll();
            if (i < values.length && values[i] != null) {
                curr.left = new TreeNode(values[i]);
                queue.offer(curr.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                curr.right = new TreeNode(values[i]);
                queue.offer(curr.right);
            }
            i++;
        }
        return root;
    }

    /** Level-order string representation */
    @Override
    public String toString() {
        if (this.val == 0 && left == null && right == null) return "[]";
        StringBuilder sb = new StringBuilder("[");
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(this);
        while (!queue.isEmpty()) {
            TreeNode curr = queue.poll();
            if (curr == null) { sb.append("null"); }
            else {
                sb.append(curr.val);
                queue.offer(curr.left);
                queue.offer(curr.right);
            }
            if (!queue.isEmpty()) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
