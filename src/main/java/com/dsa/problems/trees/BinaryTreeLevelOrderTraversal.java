package com.dsa.problems.trees;

import com.dsa.datastructures.TreeNode;
import java.util.*;

/**
 * ============================================================
 *  LC #102 — Binary Tree Level Order Traversal     [MEDIUM]
 * ============================================================
 * Return the level-order traversal as a list of lists.
 *
 * Example: [3,9,20,null,null,15,7] → [[3],[9,20],[15,7]]
 * ============================================================
 */
public class BinaryTreeLevelOrderTraversal {

    // ── Approach 1: Recursive DFS with level tracking ─────────────────
    // Time: O(n)  |  Space: O(n)
    public List<List<Integer>> levelOrderDFS(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(root, 0, result);
        return result;
    }
    private void dfs(TreeNode node, int level, List<List<Integer>> result) {
        if (node == null) return;
        if (result.size() == level) result.add(new ArrayList<>());
        result.get(level).add(node.val);
        dfs(node.left,  level + 1, result);
        dfs(node.right, level + 1, result);
    }

    // ── Approach 2: Optimal — BFS with Queue ──────────────────────────
    // Process nodes level by level using a queue.
    // Time: O(n)  |  Space: O(n)
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left  != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(level);
        }
        return result;
    }
}
