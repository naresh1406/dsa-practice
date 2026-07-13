package com.dsa.companies.tiktok;

import com.dsa.datastructures.TreeNode;
import java.util.*;

/**
 * ============================================================
 *  LC #437 — Path Sum III                                  [MEDIUM]
 * ============================================================
 * Given the root of a binary tree and an integer targetSum, return
 * the number of paths where the sum of the values along the path
 * equals targetSum. The path does NOT need to start at the root or
 * end at a leaf, but it must go DOWNWARD (parent -> child only).
 *
 * Example:
 *  Input : root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8
 *  Output: 3   (5->3, 5->2->1, -3->11)
 *
 * Constraints:
 *  0 <= nodes <= 1000, -1000 <= Node.val <= 1000, -10^9 <= targetSum <= 10^9
 *
 * ============================================================
 *  SOLUTION TRICKS & INTUITION
 * ============================================================
 * KEY INSIGHT: The running sum from the ROOT down to the current node
 * behaves exactly like a prefix-sum array on a linear array (see LC
 * #560 Subarray Sum Equals K). A downward path from ancestor A to
 * descendant B sums to targetSum iff
 *      prefixSum(B) - prefixSum(A) == targetSum
 * so for every node we just need to know how many ANCESTORS had
 * prefixSum(B) - targetSum. A HashMap<prefixSum, count> built up
 * during a single root-to-leaf DFS answers that in O(1) per node.
 *
 * WHY BACKTRACKING THE MAP MATTERS: unlike a flat array (where prefix
 * sums only ever grow to the right), a tree BRANCHES. A prefix sum
 * that is valid on the path down the left subtree must NOT be visible
 * while exploring the right subtree — they don't share a path. So
 * after recursing into both children, we must remove the current
 * node's prefix sum from the map before returning to the parent
 * (classic DFS backtracking), otherwise sibling subtrees would
 * "see" ancestor sums that aren't actually on their root-path.
 * ============================================================
 */
public class P437PathSumIII {

    // ── APPROACH 1: Brute Force — DFS from every node ─────────────────
    // Time : O(n^2) worst case (skewed tree), O(n log n) balanced  |  Space: O(h)
    // For every node, launch a fresh downward DFS counting paths that
    // start at that node and sum to target. Each node is the "start"
    // of a downward search once, and each search can touch O(n) nodes.
    public int pathSumBruteForce(TreeNode root, int targetSum) {
        if (root == null) return 0;
        return countFrom(root, targetSum) + pathSumBruteForce(root.left, targetSum) + pathSumBruteForce(root.right, targetSum);
    }

    private int countFrom(TreeNode node, long remaining) {
        if (node == null) return 0;
        int count = (node.val == remaining) ? 1 : 0;
        count += countFrom(node.left, remaining - node.val);
        count += countFrom(node.right, remaining - node.val);
        return count;
    }

    // ── APPROACH 2: Optimal — single DFS + prefix-sum HashMap ─────────
    // Time : O(n)  |  Space: O(h) for the map (h = tree height) + O(h) recursion
    // TRICK: treat root-to-node running sum as a prefix sum; look up how
    // many ancestors had (currentPrefixSum - targetSum); backtrack the
    // map entry on the way back up so sibling subtrees don't leak state.
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0L, 1); // empty prefix (path starting exactly at root)
        return dfs(root, 0L, targetSum, prefixCount);
    }

    private int dfs(TreeNode node, long prefixSum, int targetSum, Map<Long, Integer> prefixCount) {
        if (node == null) return 0;

        prefixSum += node.val;
        int count = prefixCount.getOrDefault(prefixSum - targetSum, 0);

        prefixCount.merge(prefixSum, 1, Integer::sum); // add current node's prefix sum
        count += dfs(node.left, prefixSum, targetSum, prefixCount);
        count += dfs(node.right, prefixSum, targetSum, prefixCount);
        prefixCount.merge(prefixSum, -1, Integer::sum); // backtrack: remove before returning to parent
        if (prefixCount.get(prefixSum) == 0) prefixCount.remove(prefixSum);

        return count;
    }

    // ── TEST ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        P437PathSumIII sol = new P437PathSumIII();

        TreeNode root1 = TreeNode.of(10, 5, -3, 3, 2, null, 11, 3, -2, null, 1);
        System.out.println(sol.pathSumBruteForce(root1, 8)); // 3
        System.out.println(sol.pathSum(root1, 8));            // 3

        TreeNode root2 = TreeNode.of(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1);
        System.out.println(sol.pathSumBruteForce(root2, 22)); // 3
        System.out.println(sol.pathSum(root2, 22));            // 3

        TreeNode root3 = TreeNode.of(1, -2, -3, 1, 3, -2, null, -1);
        System.out.println(sol.pathSumBruteForce(root3, -1)); // 4
        System.out.println(sol.pathSum(root3, -1));            // 4

        System.out.println(sol.pathSumBruteForce(null, 0)); // 0
        System.out.println(sol.pathSum(null, 0));            // 0
    }
}
