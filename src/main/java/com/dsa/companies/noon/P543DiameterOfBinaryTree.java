package com.dsa.companies.noon;

import com.dsa.datastructures.TreeNode;

/**
 * ============================================================
 *  LC #543 — Diameter of Binary Tree                      [EASY]
 * ============================================================
 * Given the root of a binary tree, return the length (number of
 * edges) of the longest path between any two nodes. The path does
 * NOT need to pass through the root.
 *
 * Example:
 *        1
 *       / \
 *      2   3
 *     / \
 *    4   5
 *  Output: 3  (path 4-2-5 has 2 edges... actually longest is 4-2-1-3 or
 *              5-2-1-3, 3 edges)
 *
 * Constraints:
 *  1 <= nodes <= 10^4
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: The diameter through any given node equals
 * height(leftSubtree) + height(rightSubtree) (in edges). The overall
 * answer is the MAX of that quantity over every node — the "longest
 * path" doesn't have to go through the root, it just has to bend at
 * SOME node.
 *
 * BRUTE FORCE: For every node, recompute the height of its left and
 * right subtrees from scratch and combine. That's O(n) work PER node
 * (height computation walks the whole subtree) for O(n) nodes -> O(n^2)
 * total. Wasteful because height(node) gets recomputed many times as
 * we revisit it from different ancestors.
 *
 * TRICK (Optimal — one post-order pass): Compute height and update
 * the global diameter answer IN THE SAME recursive call. The
 * height-computing function, as a SIDE EFFECT, also checks
 * leftHeight + rightHeight against the running best diameter at every
 * node it visits. Since post-order guarantees children's heights are
 * known before the parent needs them, we never recompute a subtree's
 * height twice. O(n) time total.
 *
 * This "compute X for height purposes, but use the same pass to also
 * update a different global answer Y" pattern recurs constantly in
 * tree DP (e.g., max path sum, balanced-tree check) — always ask "can
 * I get this answer as a side effect of a height/depth computation I
 * already need?"
 * ============================================================
 */
public class P543DiameterOfBinaryTree {

    // ── APPROACH 1: Brute Force — recompute height at every node ─────
    // Time : O(n^2) worst case (skewed tree)  |  Space: O(h) recursion
    public int diameterOfBinaryTreeBrute(TreeNode root) {
        if (root == null) return 0;
        int throughRoot = height(root.left) + height(root.right);
        int leftDiameter = diameterOfBinaryTreeBrute(root.left);
        int rightDiameter = diameterOfBinaryTreeBrute(root.right);
        return Math.max(throughRoot, Math.max(leftDiameter, rightDiameter));
    }

    private int height(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    // ── APPROACH 2: Optimal — Single Post-Order Pass ──────────────────
    // Time : O(n)  |  Space: O(h) recursion
    private int diameter; // running best, updated as a side effect

    public int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;
        heightAndUpdateDiameter(root);
        return diameter;
    }

    private int heightAndUpdateDiameter(TreeNode node) {
        if (node == null) return 0;
        int leftHeight = heightAndUpdateDiameter(node.left);
        int rightHeight = heightAndUpdateDiameter(node.right);
        diameter = Math.max(diameter, leftHeight + rightHeight); // path bending at this node
        return 1 + Math.max(leftHeight, rightHeight);
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P543DiameterOfBinaryTree sol = new P543DiameterOfBinaryTree();

        //        1
        //       / \
        //      2   3
        //     / \
        //    4   5
        TreeNode root = TreeNode.of(1, 2, 3, 4, 5);
        System.out.println(sol.diameterOfBinaryTree(root));       // 3
        System.out.println(sol.diameterOfBinaryTreeBrute(root));  // 3

        TreeNode single = TreeNode.of(1);
        System.out.println(sol.diameterOfBinaryTree(single));     // 0

        TreeNode skewed = TreeNode.of(1, 2, null, 3, null, 4, null);
        System.out.println(sol.diameterOfBinaryTree(skewed));     // 3 (a straight line of 4 nodes)
    }
}
