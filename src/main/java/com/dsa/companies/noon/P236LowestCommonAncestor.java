package com.dsa.companies.noon;

import com.dsa.datastructures.TreeNode;

import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================
 *  LC #236 — Lowest Common Ancestor of a Binary Tree      [MEDIUM]
 * ============================================================
 * Given a binary tree and two nodes p and q, find their lowest common
 * ancestor (LCA) — the deepest node that has both p and q as
 * descendants (a node can be its own descendant).
 *
 * Example:
 *        3
 *       / \
 *      5   1
 *     / \  / \
 *    6  2 0   8
 *  LCA(5, 1) = 3
 *  LCA(5, 2) = 5  (5 is an ancestor of itself)
 *
 * Constraints:
 *  2 <= nodes <= 10^5 ; all node values unique ; p != q, both exist
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: The LCA of p and q is the first node at which the
 * search for p and the search for q would "split" into different
 * subtrees — below that node they're in different branches, at that
 * node (or above) they're both still reachable from the same root.
 *
 * BRUTE FORCE: Find the full root-to-p path and root-to-q path as
 * lists, then walk both lists together — the LAST node where they
 * still agree is the LCA. Simple but needs O(h) extra space for two
 * stored paths and two separate tree searches.
 *
 * TRICK (Optimal — single post-order pass): Recursively search left
 * and right subtrees for p or q. A node is the LCA precisely when:
 *   - it equals p or q itself (one of the two found, possibly with
 *     the other as its descendant), OR
 *   - BOTH its left and right recursive calls return non-null (p was
 *     found on one side, q on the other -> this node is the split
 *     point).
 * Each recursive call returns either null (neither found below), or
 * the LCA candidate found so far. The first node where both sides
 * report "found something" bubbles that answer straight up to the
 * caller. One pass, O(n) time, no path storage needed.
 *
 * FOLLOW-UP (LC1650 — nodes have parent pointers instead): This
 * reduces to "intersection of two linked lists" — walk up from p and
 * up from q; if you reach the end, jump to the OTHER node's start
 * (classic two-pointer linked-list-intersection trick). They meet at
 * the LCA in O(h) time, O(1) space, no recursion needed at all.
 * ============================================================
 */
public class P236LowestCommonAncestor {

    // ── APPROACH 1: Brute Force — root-to-node paths ──────────────────
    // Time : O(n)  |  Space: O(h) for each stored path
    public TreeNode lowestCommonAncestorBrute(TreeNode root, TreeNode p, TreeNode q) {
        List<TreeNode> pathP = new ArrayList<>();
        List<TreeNode> pathQ = new ArrayList<>();
        findPath(root, p, new ArrayList<>(), pathP);
        findPath(root, q, new ArrayList<>(), pathQ);

        TreeNode lca = null;
        int i = 0;
        while (i < pathP.size() && i < pathQ.size() && pathP.get(i) == pathQ.get(i)) {
            lca = pathP.get(i);
            i++;
        }
        return lca;
    }

    private boolean findPath(TreeNode node, TreeNode target, List<TreeNode> path, List<TreeNode> result) {
        if (node == null) return false;
        path.add(node);
        if (node == target || findPath(node.left, target, path, result) || findPath(node.right, target, path, result)) {
            result.addAll(path);
            return true;
        }
        path.remove(path.size() - 1);
        return false;
    }

    // ── APPROACH 2: Optimal — Single Post-Order Pass ──────────────────
    // Time : O(n)  |  Space: O(h) recursion stack
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) return root; // p and q split here
        return (left != null) ? left : right;            // bubble up whichever side found something
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P236LowestCommonAncestor sol = new P236LowestCommonAncestor();

        //        3
        //       / \
        //      5   1
        //     / \  / \
        //    6  2 0   8
        TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8);
        TreeNode node5 = root.left;          // 5
        TreeNode node1 = root.right;          // 1
        TreeNode node2 = root.left.right;     // 2

        System.out.println(sol.lowestCommonAncestor(root, node5, node1).val);       // 3
        System.out.println(sol.lowestCommonAncestor(root, node5, node2).val);       // 5 (ancestor of itself)
        System.out.println(sol.lowestCommonAncestorBrute(root, node5, node1).val);  // 3
        System.out.println(sol.lowestCommonAncestorBrute(root, node5, node2).val);  // 5
    }
}
