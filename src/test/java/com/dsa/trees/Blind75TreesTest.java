package com.dsa.trees;

import com.dsa.datastructures.TreeNode;
import com.dsa.problems.trees.*;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class Blind75TreesTest {

    // ── Same Tree ────────────────────────────────────────────────────
    @Test void sameTreeTrue()  { assertThat(new SameTree().isSameTree(TreeNode.of(1,2,3),TreeNode.of(1,2,3))).isTrue(); }
    @Test void sameTreeFalse() { assertThat(new SameTree().isSameTree(TreeNode.of(1,2),  TreeNode.of(1,null,2))).isFalse(); }
    @Test void sameTreeBFS()   { assertThat(new SameTree().isSameTreeBFS(TreeNode.of(1,2,3),TreeNode.of(1,2,3))).isTrue(); }

    // ── Level Order Traversal ─────────────────────────────────────────
    @Test void levelOrder() {
        assertThat(new BinaryTreeLevelOrderTraversal().levelOrder(TreeNode.of(3,9,20,null,null,15,7)))
            .containsExactly(java.util.Arrays.asList(3), java.util.Arrays.asList(9,20), java.util.Arrays.asList(15,7));
    }

    // ── Construct Binary Tree ─────────────────────────────────────────
    @Test void constructBTree() {
        TreeNode root = new ConstructBinaryTreeFromPreorderInorder()
            .buildTree(new int[]{3,9,20,15,7}, new int[]{9,3,15,20,7});
        assertThat(root.val).isEqualTo(3);
        assertThat(root.left.val).isEqualTo(9);
        assertThat(root.right.val).isEqualTo(20);
    }

    // ── Binary Tree Max Path Sum ──────────────────────────────────────
    @Test void maxPathSum()  { assertThat(new BinaryTreeMaximumPathSum().maxPathSum(TreeNode.of(1,2,3))).isEqualTo(6); }
    @Test void maxPathSum2() { assertThat(new BinaryTreeMaximumPathSum().maxPathSum(TreeNode.of(-10,9,20,null,null,15,7))).isEqualTo(42); }

    // ── Kth Smallest in BST ───────────────────────────────────────────
    @Test void kthSmallest()  { assertThat(new KthSmallestInBST().kthSmallest(TreeNode.of(3,1,4,null,2), 1)).isEqualTo(1); }
    @Test void kthSmallest2() { assertThat(new KthSmallestInBST().kthSmallest(TreeNode.of(5,3,6,2,4,null,null,1), 3)).isEqualTo(3); }

    // ── LCA of BST ───────────────────────────────────────────────────
    @Test void lcaBST() {
        TreeNode root = TreeNode.of(6,2,8,0,4,7,9,null,null,3,5);
        TreeNode p = root.left, q = root.right; // 2 and 8
        assertThat(new LowestCommonAncestorBST().lowestCommonAncestor(root, p, q).val).isEqualTo(6);
    }

    // ── Subtree of Another Tree ───────────────────────────────────────
    @Test void isSubtreeTrue()  { assertThat(new SubtreeOfAnotherTree().isSubtree(TreeNode.of(3,4,5,1,2),TreeNode.of(4,1,2))).isTrue(); }
    @Test void isSubtreeFalse() { assertThat(new SubtreeOfAnotherTree().isSubtree(TreeNode.of(3,4,5,1,2,null,null,null,null,0),TreeNode.of(4,1,2))).isFalse(); }

    // ── Serialize / Deserialize ───────────────────────────────────────
    @Test void serializeDeserialize() {
        SerializeDeserializeBinaryTree sds = new SerializeDeserializeBinaryTree();
        TreeNode root = TreeNode.of(1,2,3,null,null,4,5);
        String data = sds.serialize(root);
        TreeNode restored = sds.deserialize(data);
        assertThat(restored.val).isEqualTo(1);
        assertThat(restored.right.val).isEqualTo(3);
    }
}
