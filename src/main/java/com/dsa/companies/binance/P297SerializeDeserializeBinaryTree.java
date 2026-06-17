package com.dsa.companies.binance;

import com.dsa.datastructures.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * ============================================================
 *  LC #297 — Serialize and Deserialize Binary Tree        [HARD]
 * ============================================================
 * Design an algorithm to serialize a binary tree to a string and
 * deserialize that string back into the original tree structure.
 *
 * Example:
 *  Input : root = [1,2,3,null,null,4,5]
 *  Output: same tree reconstructed after serialize() -> deserialize()
 *
 * Constraints:
 *  0 <= number of nodes <= 10^4
 *  -1000 <= Node.val <= 1000
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: A binary tree's shape is fully recoverable from a
 * preorder traversal ONLY IF you also record where the nulls are.
 * Without null markers, [1,2,3] is ambiguous (could be many shapes).
 * With null markers, preorder "1,2,#,#,3,#,#" is unambiguous: read
 * root, recurse left (consumes its whole subtree from the stream),
 * recurse right (consumes the rest).
 *
 * TRICK: Use a shared, mutable cursor (a Deque/Queue of tokens) so
 * deserialize's left-recursion naturally "eats" exactly the tokens
 * belonging to the left subtree before the right recursion starts.
 *
 * ALTERNATIVE: BFS level-order with explicit nulls per slot works
 * just as well and avoids recursion depth concerns on skewed trees.
 *
 * FOLLOW-UP (N-ary tree): see serializeNary/deserializeNary below.
 * Binary tree nulls work because every node has exactly 2 fixed
 * slots (left, right) — "absent" is encodable per-slot. An N-ary
 * node has a *variable* number of children, so there's no fixed
 * slot to mark null. You must instead explicitly encode "how many
 * children follow" (or an explicit end-of-children sentinel) so
 * the decoder knows when to stop consuming children for this node.
 * ============================================================
 */
public class P297SerializeDeserializeBinaryTree {

    // ── APPROACH 1: Preorder DFS with null markers ────────────────────
    // Time : O(n) serialize + O(n) deserialize  |  Space: O(n)
    // TRICK: preorder root-left-right + "#" sentinel for null children
    //        lets deserialize rebuild using a queue of tokens, where
    //        recursion order matches the encoding order exactly.
    public String serializePreorder(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        serializePreorderHelper(root, sb);
        return sb.toString();
    }

    private void serializePreorderHelper(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("#,");
            return;
        }
        sb.append(node.val).append(',');
        serializePreorderHelper(node.left, sb);
        serializePreorderHelper(node.right, sb);
    }

    public TreeNode deserializePreorder(String data) {
        Queue<String> tokens = new LinkedList<>(Arrays.asList(data.split(",")));
        return deserializePreorderHelper(tokens);
    }

    private TreeNode deserializePreorderHelper(Queue<String> tokens) {
        String token = tokens.poll();
        if (token == null || token.equals("#")) return null;
        TreeNode node = new TreeNode(Integer.parseInt(token));
        node.left = deserializePreorderHelper(tokens);
        node.right = deserializePreorderHelper(tokens);
        return node;
    }

    // ── APPROACH 2: BFS level-order with per-slot null markers ────────
    // Time : O(n) serialize + O(n) deserialize  |  Space: O(n)
    // TRICK: process nodes in a queue; for every node dequeued, ALWAYS
    //        emit both children slots (value or "#"), and ONLY enqueue
    //        children that are non-null for further expansion.
    public String serializeLevelOrder(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        if (root == null) return sb.toString();

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        sb.append(root.val).append(',');

        while (!queue.isEmpty()) {
            TreeNode curr = queue.poll();
            if (curr.left != null) {
                sb.append(curr.left.val).append(',');
                queue.offer(curr.left);
            } else {
                sb.append("#,");
            }
            if (curr.right != null) {
                sb.append(curr.right.val).append(',');
                queue.offer(curr.right);
            } else {
                sb.append("#,");
            }
        }
        return sb.toString();
    }

    public TreeNode deserializeLevelOrder(String data) {
        if (data.isEmpty()) return null;
        String[] tokens = data.split(",");
        TreeNode root = new TreeNode(Integer.parseInt(tokens[0]));
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;
        while (!queue.isEmpty() && i < tokens.length) {
            TreeNode curr = queue.poll();
            if (!tokens[i].equals("#")) {
                curr.left = new TreeNode(Integer.parseInt(tokens[i]));
                queue.offer(curr.left);
            }
            i++;
            if (i < tokens.length && !tokens[i].equals("#")) {
                curr.right = new TreeNode(Integer.parseInt(tokens[i]));
                queue.offer(curr.right);
            }
            i++;
        }
        return root;
    }

    // ── FOLLOW-UP: N-ary tree serialize/deserialize ───────────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: encode "val,childCount" per node, then recurse childCount
    //        times. childCount tells the decoder exactly when to stop
    //        consuming children for the current node — the role nulls
    //        played for binary trees is played by an explicit count here.
    private static class NaryNode {
        int val;
        List<NaryNode> children;
        NaryNode(int val) { this.val = val; this.children = new ArrayList<>(); }
    }

    public String serializeNary(NaryNode root) {
        StringBuilder sb = new StringBuilder();
        serializeNaryHelper(root, sb);
        return sb.toString();
    }

    private void serializeNaryHelper(NaryNode node, StringBuilder sb) {
        if (node == null) return;
        sb.append(node.val).append(',').append(node.children.size()).append(',');
        for (NaryNode child : node.children) {
            serializeNaryHelper(child, sb);
        }
    }

    public NaryNode deserializeNary(String data) {
        if (data.isEmpty()) return null;
        Queue<String> tokens = new LinkedList<>(Arrays.asList(data.split(",")));
        return deserializeNaryHelper(tokens);
    }

    private NaryNode deserializeNaryHelper(Queue<String> tokens) {
        int val = Integer.parseInt(tokens.poll());
        int childCount = Integer.parseInt(tokens.poll());
        NaryNode node = new NaryNode(val);
        for (int i = 0; i < childCount; i++) {
            node.children.add(deserializeNaryHelper(tokens));
        }
        return node;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P297SerializeDeserializeBinaryTree sol = new P297SerializeDeserializeBinaryTree();

        TreeNode root = TreeNode.of(1, 2, 3, null, null, 4, 5);

        String preData = sol.serializePreorder(root);
        System.out.println(preData);                                  // 1,2,#,#,3,4,#,#,5,#,#,
        System.out.println(sol.deserializePreorder(preData));         // [1, 2, 3, null, null, 4, 5]

        String levelData = sol.serializeLevelOrder(root);
        System.out.println(levelData);                                 // 1,2,3,#,#,4,5,
        System.out.println(sol.deserializeLevelOrder(levelData));      // [1, 2, 3, null, null, 4, 5]

        TreeNode emptyRoot = null;
        System.out.println(sol.deserializePreorder(sol.serializePreorder(emptyRoot))); // null

        // N-ary tree: 1 -> (2, 3, 4), 3 -> (5, 6)
        NaryNode n1 = new NaryNode(1);
        NaryNode n2 = new NaryNode(2);
        NaryNode n3 = new NaryNode(3);
        NaryNode n4 = new NaryNode(4);
        NaryNode n5 = new NaryNode(5);
        NaryNode n6 = new NaryNode(6);
        n1.children = Arrays.asList(n2, n3, n4);
        n3.children = Arrays.asList(n5, n6);

        String naryData = sol.serializeNary(n1);
        System.out.println(naryData);                                  // 1,3,2,0,3,2,5,0,6,0,4,0,
        NaryNode rebuilt = sol.deserializeNary(naryData);
        System.out.println(rebuilt.val + " children=" + rebuilt.children.size()); // 1 children=3
        System.out.println(rebuilt.children.get(1).children.size());  // 2 (node 3 has children 5,6)
    }
}
