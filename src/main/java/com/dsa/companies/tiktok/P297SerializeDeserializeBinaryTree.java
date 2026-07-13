package com.dsa.companies.tiktok;

import java.util.*;

/**
 * ============================================================
 *  LC #297 — Serialize and Deserialize Binary Tree         [HARD]
 * ============================================================
 * Design an algorithm to serialize a binary tree to a string and
 * deserialize that string back to the original tree structure (no
 * assumption of BST — arbitrary binary tree, values can repeat).
 *
 * Example:
 *  Input : root = [1,2,3,null,null,4,5]
 *  serialize(root) -> some string encoding
 *  deserialize(serialize(root)) -> tree structurally identical to root
 *
 * Constraints:
 *  0 <= number of nodes <= 10^4, -1000 <= Node.val <= 1000
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: A traversal alone (e.g. plain inorder) is NOT enough
 * to reconstruct an arbitrary binary tree, because without null
 * markers you can't tell where a subtree ends or which child a value
 * belongs to. The trick is to encode NULL CHILDREN explicitly as
 * sentinel tokens (e.g. "#") — this turns the serialization into a
 * complete, unambiguous description of the tree's shape, not just its
 * values.
 *
 * Once null markers are included, PREORDER (root, left, right) is the
 * cleanest choice for reconstruction: the first token is always the
 * root, and recursively consuming tokens from a shared index/queue
 * naturally rebuilds left before right, exactly mirroring how the
 * tokens were written. BFS (level order) with null markers works too,
 * but preorder recursion is simpler to write and reason about.
 * ============================================================
 */
public class P297SerializeDeserializeBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ── APPROACH 1: BFS level-order with null markers ──────────────────
    // Time : serialize/deserialize O(n)  |  Space: O(n)
    // Encodes every level, including explicit "#" for null children, so
    // the queue-driven reconstruction can mirror the exact same
    // level-by-level expansion.
    static class CodecBFS {
        public String serialize(TreeNode root) {
            if (root == null) return "";
            StringBuilder sb = new StringBuilder();
            Queue<TreeNode> queue = new LinkedList<>();
            queue.offer(root);
            while (!queue.isEmpty()) {
                TreeNode node = queue.poll();
                if (node == null) {
                    sb.append("#,");
                } else {
                    sb.append(node.val).append(',');
                    queue.offer(node.left);
                    queue.offer(node.right);
                }
            }
            return sb.toString();
        }

        public TreeNode deserialize(String data) {
            if (data.isEmpty()) return null;
            String[] tokens = data.split(",");
            TreeNode root = new TreeNode(Integer.parseInt(tokens[0]));
            Queue<TreeNode> queue = new LinkedList<>();
            queue.offer(root);
            int i = 1;
            while (!queue.isEmpty() && i < tokens.length) {
                TreeNode node = queue.poll();
                if (!tokens[i].equals("#")) {
                    node.left = new TreeNode(Integer.parseInt(tokens[i]));
                    queue.offer(node.left);
                }
                i++;
                if (i < tokens.length && !tokens[i].equals("#")) {
                    node.right = new TreeNode(Integer.parseInt(tokens[i]));
                    queue.offer(node.right);
                }
                i++;
            }
            return root;
        }
    }

    // ── APPROACH 2: Optimal — DFS preorder with null markers ──────────
    // Time : serialize/deserialize O(n)  |  Space: O(n) (+ O(h) recursion)
    // TRICK: preorder (root, left, right) + explicit "#" for nulls means
    // the FIRST unconsumed token during deserialization is always the
    // next node to build; recursive consumption naturally reconstructs
    // left before right, mirroring the write order exactly.
    static class CodecDFS {
        public String serialize(TreeNode root) {
            StringBuilder sb = new StringBuilder();
            serializeHelper(root, sb);
            return sb.toString();
        }

        private void serializeHelper(TreeNode node, StringBuilder sb) {
            if (node == null) {
                sb.append("#,");
                return;
            }
            sb.append(node.val).append(',');
            serializeHelper(node.left, sb);
            serializeHelper(node.right, sb);
        }

        public TreeNode deserialize(String data) {
            Deque<String> tokens = new ArrayDeque<>(Arrays.asList(data.split(",")));
            return deserializeHelper(tokens);
        }

        private TreeNode deserializeHelper(Deque<String> tokens) {
            String token = tokens.poll();
            if (token == null || token.equals("#")) return null;
            TreeNode node = new TreeNode(Integer.parseInt(token));
            node.left = deserializeHelper(tokens);
            node.right = deserializeHelper(tokens);
            return node;
        }
    }

    // ── TEST ──────────────────────────────────────────────────────────
    private static TreeNode buildSample() {
        //        1
        //       / \
        //      2   3
        //         / \
        //        4   5
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(5);
        return root;
    }

    private static boolean sameTree(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.val == b.val && sameTree(a.left, b.left) && sameTree(a.right, b.right);
    }

    public static void main(String[] args) {
        TreeNode original = buildSample();

        CodecBFS bfs = new CodecBFS();
        String bfsData = bfs.serialize(original);
        TreeNode bfsTree = bfs.deserialize(bfsData);
        System.out.println("BFS round-trip matches: " + sameTree(original, bfsTree)); // true

        CodecDFS dfs = new CodecDFS();
        String dfsData = dfs.serialize(original);
        TreeNode dfsTree = dfs.deserialize(dfsData);
        System.out.println("DFS round-trip matches: " + sameTree(original, dfsTree)); // true

        // empty tree
        System.out.println("Empty round-trip matches: " + sameTree(null, dfs.deserialize(dfs.serialize(null)))); // true
    }
}
