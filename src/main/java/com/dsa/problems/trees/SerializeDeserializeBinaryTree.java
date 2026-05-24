package com.dsa.problems.trees;

import com.dsa.datastructures.TreeNode;
import java.util.*;

/**
 * ============================================================
 *  LC #297 — Serialize and Deserialize Binary Tree  [HARD]
 * ============================================================
 * Design an algorithm to serialize and deserialize a binary tree.
 *
 * Example: root=[1,2,3,null,null,4,5]
 *  serialize   → "1,2,null,null,3,4,null,null,5,null,null"
 *  deserialize → original tree
 * ============================================================
 */
public class SerializeDeserializeBinaryTree {

    // ── Approach 1: BFS (Level-order) ────────────────────────────────
    // Serialize level by level. Clear and simple.
    // Time: O(n)  |  Space: O(n)
    public String serializeBFS(TreeNode root) {
        if (root == null) return "";
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        StringBuilder sb = new StringBuilder();
        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            if (node == null) { sb.append("null,"); continue; }
            sb.append(node.val).append(',');
            q.offer(node.left); q.offer(node.right);
        }
        return sb.toString();
    }

    public TreeNode deserializeBFS(String data) {
        if (data.isEmpty()) return null;
        String[] vals = data.split(",");
        TreeNode root = new TreeNode(Integer.parseInt(vals[0]));
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        int i = 1;
        while (!q.isEmpty() && i < vals.length) {
            TreeNode node = q.poll();
            if (!vals[i].equals("null")) { node.left  = new TreeNode(Integer.parseInt(vals[i])); q.offer(node.left);  } i++;
            if (i < vals.length && !vals[i].equals("null")) { node.right = new TreeNode(Integer.parseInt(vals[i])); q.offer(node.right); } i++;
        }
        return root;
    }

    // ── Approach 2: Optimal — DFS (Pre-order) ────────────────────────
    // More concise; use a global index during deserialization.
    // Time: O(n)  |  Space: O(n)
    public String serialize(TreeNode root) {
        if (root == null) return "null,";
        return root.val + "," + serialize(root.left) + serialize(root.right);
    }

    private int idx = 0;
    public TreeNode deserialize(String data) {
        idx = 0;
        return deserHelper(data.split(","));
    }
    private TreeNode deserHelper(String[] vals) {
        if (vals[idx].equals("null")) { idx++; return null; }
        TreeNode node = new TreeNode(Integer.parseInt(vals[idx++]));
        node.left  = deserHelper(vals);
        node.right = deserHelper(vals);
        return node;
    }
}
