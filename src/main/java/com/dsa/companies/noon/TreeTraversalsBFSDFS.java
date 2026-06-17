package com.dsa.companies.noon;

import com.dsa.datastructures.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * ============================================================
 *  Tree / Graph Traversals — BFS & DFS                    [CORE PATTERN]
 * ============================================================
 * Every tree (and graph) problem ultimately reduces to "visit nodes
 * in some order and accumulate something." There are exactly two
 * fundamental orders, and almost every traversal-based problem is one
 * of these two with a small twist:
 *
 *  - BFS (Breadth-First Search): visit level by level, using a QUEUE
 *    (FIFO). Natural for "shortest path in unweighted graph", "level
 *    order", "minimum steps".
 *  - DFS (Depth-First Search): go as deep as possible before
 *    backtracking, using a STACK (explicit, or the call stack via
 *    recursion). Natural for "explore all paths", subtree
 *    aggregation (sums, heights), and the pre/in/post-order family.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * TRICK 1 (BFS via queue): Push the root, then loop: pop the front,
 * push its children. The QUEUE SIZE at the start of an iteration is
 * exactly the number of nodes at the current level — capture it
 * before the inner loop to split output by level.
 *
 * TRICK 2 (DFS recursive): Trust recursion to handle subtrees as
 * black boxes. The only design decision is WHEN you do your own work
 * relative to the two recursive calls:
 *    preorder  = visit(node) -> left -> right   (process before children)
 *    inorder   = left -> visit(node) -> right   (for BSTs, gives sorted order)
 *    postorder = left -> right -> visit(node)   (process after children —
 *                needed whenever a node's answer depends on its
 *                children's answers, e.g. height, diameter, subtree sum)
 *
 * TRICK 3 (DFS iterative, no recursion): Simulate the call stack with
 * an explicit Deque.
 *    - Preorder: push root; pop, visit, push right THEN left (so left
 *      is processed first since stack is LIFO).
 *    - Postorder: trickiest of the three — reverse a "modified
 *      preorder" (push left then right, visit, reverse the output) OR
 *      use a two-stack technique. Iterative inorder needs a separate
 *      "go left as far as possible, then visit, then go right" loop
 *      using an explicit stack to remember backtrack points.
 *
 * WHEN ITERATIVE > RECURSIVE: recursion depth is bounded by tree
 * HEIGHT, which can be O(n) for a degenerate (linked-list-shaped)
 * tree — risking a StackOverflowError. Iterative DFS with an explicit
 * Deque has the same asymptotic space but won't blow the JVM's call
 * stack limit, since the Deque lives on the heap.
 * ============================================================
 */
public class TreeTraversalsBFSDFS {

    // ── BFS: Level Order Traversal ─────────────────────────────────
    // Time : O(n)  |  Space: O(w) where w = max width of the tree
    public List<List<Integer>> bfsLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size(); // TRICK: snapshot size = nodes in this level
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(level);
        }
        return result;
    }

    // ── DFS Recursive: Preorder / Inorder / Postorder ─────────────────
    // Time : O(n)  |  Space: O(h) call stack, h = tree height
    public List<Integer> dfsPreorderRecursive(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        preorderHelper(root, result);
        return result;
    }

    private void preorderHelper(TreeNode node, List<Integer> result) {
        if (node == null) return;
        result.add(node.val);            // visit
        preorderHelper(node.left, result);
        preorderHelper(node.right, result);
    }

    public List<Integer> dfsInorderRecursive(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }

    private void inorderHelper(TreeNode node, List<Integer> result) {
        if (node == null) return;
        inorderHelper(node.left, result);
        result.add(node.val);            // visit
        inorderHelper(node.right, result);
    }

    public List<Integer> dfsPostorderRecursive(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        postorderHelper(root, result);
        return result;
    }

    private void postorderHelper(TreeNode node, List<Integer> result) {
        if (node == null) return;
        postorderHelper(node.left, result);
        postorderHelper(node.right, result);
        result.add(node.val);            // visit AFTER both children
    }

    // ── DFS Iterative: Preorder using an explicit stack ───────────────
    // Time : O(n)  |  Space: O(h)
    // TRICK: push right child first, then left — stack is LIFO, so left
    // pops (and is processed) before right, matching recursive order.
    public List<Integer> dfsPreorderIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            result.add(node.val);
            if (node.right != null) stack.push(node.right);
            if (node.left != null) stack.push(node.left);
        }
        return result;
    }

    // ── DFS Iterative: Inorder using an explicit stack ────────────────
    // Time : O(n)  |  Space: O(h)
    // TRICK: walk left as far as possible pushing along the way; when
    // you can't go left anymore, pop (= visit), then step right once.
    public List<Integer> dfsInorderIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        while (curr != null || !stack.isEmpty()) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            result.add(curr.val);
            curr = curr.right;
        }
        return result;
    }

    // ── DFS Iterative: Postorder using two stacks ─────────────────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: do a "modified preorder" (root, then LEFT pushed before
    // RIGHT so right pops first) collecting into a second stack, then
    // drain that stack — its pop order is exactly postorder.
    public List<Integer> dfsPostorderIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        Deque<TreeNode> stack1 = new ArrayDeque<>();
        Deque<TreeNode> stack2 = new ArrayDeque<>();
        stack1.push(root);
        while (!stack1.isEmpty()) {
            TreeNode node = stack1.pop();
            stack2.push(node);
            if (node.left != null) stack1.push(node.left);
            if (node.right != null) stack1.push(node.right);
        }
        while (!stack2.isEmpty()) result.add(stack2.pop().val);
        return result;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        TreeTraversalsBFSDFS sol = new TreeTraversalsBFSDFS();

        //         1
        //        / \
        //       2   3
        //      / \
        //     4   5
        TreeNode root = TreeNode.of(1, 2, 3, 4, 5);

        System.out.println(sol.bfsLevelOrder(root));            // [[1], [2, 3], [4, 5]]
        System.out.println(sol.dfsPreorderRecursive(root));      // [1, 2, 4, 5, 3]
        System.out.println(sol.dfsPreorderIterative(root));      // [1, 2, 4, 5, 3]
        System.out.println(sol.dfsInorderRecursive(root));       // [4, 2, 5, 1, 3]
        System.out.println(sol.dfsInorderIterative(root));       // [4, 2, 5, 1, 3]
        System.out.println(sol.dfsPostorderRecursive(root));     // [4, 5, 2, 3, 1]
        System.out.println(sol.dfsPostorderIterative(root));     // [4, 5, 2, 3, 1]
    }
}
