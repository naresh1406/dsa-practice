package com.dsa.companies.binance;

import com.dsa.datastructures.TreeNode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * ============================================================
 *  LC #236 — Lowest Common Ancestor of a Binary Tree      [MEDIUM]
 *  LC #1650 — LCA of a Binary Tree III (parent pointers)   [MEDIUM]
 * ============================================================
 * LC 236: Given the root of a binary tree and two nodes p, q (both
 * guaranteed to exist in the tree), find their lowest common ancestor.
 *
 * LC 1650: Same goal, but nodes only expose a `.parent` pointer
 * (no access to the root) — find the LCA of two given nodes.
 *
 * Example (236):
 *  Input : root=[3,5,1,6,2,0,8,null,null,7,4], p=5, q=1
 *  Output: 3
 *
 * Constraints:
 *  2 <= nodes <= 10^5,  all node values are unique,
 *  p != q and both exist in the tree.
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * LC 236 KEY INSIGHT: The LCA is the first node, scanning bottom-up,
 * where p and q are found on DIFFERENT sides (or one of them IS the
 * node). A single post-order DFS can detect this in one pass: ask
 * "is p or q in my left subtree? in my right subtree?" If both
 * answers are yes, I'm the split point -> I'm the LCA. If only one
 * side has an answer, pass that answer up unchanged (the LCA must be
 * higher up... or it's already found and we're just propagating it).
 *
 * LC 1650 KEY INSIGHT: With parent pointers, the LCA problem becomes
 * IDENTICAL to "Intersection of Two Linked Lists" (LC 160): walking
 * up from p to the root is a linked list; walking up from q to the
 * root is another linked list; they merge at the LCA exactly like two
 * lists merge at their intersection node. The classic two-pointer
 * trick (run out of nodes on your own path -> jump to the START of
 * the OTHER path) equalizes the path lengths without ever computing
 * depths explicitly, and guarantees a meeting at the LCA.
 * ============================================================
 */
public class P236LowestCommonAncestor {

    // ── LC 236 — APPROACH 1: Brute Force (root-to-node paths) ─────────
    // Time : O(n)  |  Space: O(n)
    // TRICK: find full path from root to p, find full path from root to
    //        q, then walk both paths together — the last index where
    //        they still agree is the LCA.
    public TreeNode lowestCommonAncestorBrute(TreeNode root, TreeNode p, TreeNode q) {
        List<TreeNode> pathToP = new ArrayList<>();
        List<TreeNode> pathToQ = new ArrayList<>();
        findPath(root, p, pathToP);
        findPath(root, q, pathToQ);

        TreeNode lca = null;
        int i = 0;
        while (i < pathToP.size() && i < pathToQ.size() && pathToP.get(i) == pathToQ.get(i)) {
            lca = pathToP.get(i);
            i++;
        }
        return lca;
    }

    private boolean findPath(TreeNode node, TreeNode target, List<TreeNode> path) {
        if (node == null) return false;
        path.add(node);
        if (node == target) return true;
        if (findPath(node.left, target, path) || findPath(node.right, target, path)) return true;
        path.remove(path.size() - 1);
        return false;
    }

    // ── LC 236 — APPROACH 2: Optimal — single post-order DFS ──────────
    // Time : O(n)  |  Space: O(h) recursion stack
    // TRICK: a node "knows" it's the LCA the moment recursion reports
    //        p found on one side AND q found on the other (or itself
    //        is one of p/q and the other is found in either subtree).
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) return root;   // split point -> this IS the LCA
        return left != null ? left : right;                // propagate whichever side found something
    }

    // ── LC 1650 — Node with parent pointer ─────────────────────────────
    private static class ParentNode {
        int val;
        ParentNode left, right, parent;
        ParentNode(int val) { this.val = val; }
    }

    // ── LC 1650 — APPROACH 1: Brute Force (ancestor set) ───────────────
    // Time : O(h)  |  Space: O(h)
    // TRICK: collect all ancestors of p (including p) into a HashSet by
    //        climbing parent pointers, then climb from q until you hit
    //        a node that's in that set.
    public ParentNode lowestCommonAncestorBrute(ParentNode p, ParentNode q) {
        Set<ParentNode> ancestorsOfP = new HashSet<>();
        for (ParentNode node = p; node != null; node = node.parent) {
            ancestorsOfP.add(node);
        }
        for (ParentNode node = q; node != null; node = node.parent) {
            if (ancestorsOfP.contains(node)) return node;
        }
        return null;
    }

    // ── LC 1650 — APPROACH 2: Optimal — two-pointer (like LC 160) ─────
    // Time : O(h)  |  Space: O(1)
    // TRICK: identical to linked-list-intersection. Two pointers climb
    //        toward the root; whichever hits null first restarts from
    //        the OTHER node's starting point. This equalizes the
    //        effective distance traveled by both pointers (depth
    //        difference gets "absorbed" by the restart), so they are
    //        guaranteed to land on the LCA at the same step.
    public ParentNode lowestCommonAncestor(ParentNode p, ParentNode q) {
        ParentNode a = p, b = q;
        while (a != b) {
            a = (a == null) ? q : a.parent;
            b = (b == null) ? p : b.parent;
        }
        return a; // could be the LCA itself, or null if disjoint trees
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P236LowestCommonAncestor sol = new P236LowestCommonAncestor();

        TreeNode root = TreeNode.of(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);
        TreeNode five = root.left;          // 5
        TreeNode one = root.right;          // 1
        TreeNode seven = root.left.right.left;  // 7 (child of node 2)

        System.out.println(sol.lowestCommonAncestorBrute(root, five, one).val); // 3
        System.out.println(sol.lowestCommonAncestor(root, five, one).val);      // 3
        System.out.println(sol.lowestCommonAncestor(root, five, seven).val);    // 5

        // LC 1650 setup:  A -> B -> D,  A -> C
        //        A
        //       / \
        //      B   C
        //     /
        //    D
        ParentNode a = new ParentNode(1);
        ParentNode b = new ParentNode(2);
        ParentNode c = new ParentNode(3);
        ParentNode d = new ParentNode(4);
        a.left = b; a.right = c; b.parent = a; c.parent = a;
        b.left = d; d.parent = b;

        System.out.println(sol.lowestCommonAncestorBrute(d, c).val); // 1 (A)
        System.out.println(sol.lowestCommonAncestor(d, c).val);      // 1 (A)
        System.out.println(sol.lowestCommonAncestor(d, b).val);      // 2 (B)
    }
}
