package com.dsa.trees;

import com.dsa.datastructures.TreeNode;
import com.dsa.problems.trees.MaxDepthBinaryTree;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class MaxDepthTest {

    private MaxDepthBinaryTree solution;

    @BeforeEach void setUp() { solution = new MaxDepthBinaryTree(); }

    @Test
    void depthThree() {
        // Tree:  3 -> [9, 20] -> [null,null, 15,7]
        TreeNode root = TreeNode.of(3, 9, 20, null, null, 15, 7);
        assertThat(solution.maxDepth(root)).isEqualTo(3);
        assertThat(solution.maxDepthBFS(root)).isEqualTo(3);
    }

    @Test
    void depthTwo() {
        TreeNode root = TreeNode.of(1, null, 2);
        assertThat(solution.maxDepth(root)).isEqualTo(2);
    }

    @Test
    void nullTree() {
        assertThat(solution.maxDepth(null)).isEqualTo(0);
    }

    @Test
    void singleNode() {
        assertThat(solution.maxDepth(new TreeNode(1))).isEqualTo(1);
    }
}
