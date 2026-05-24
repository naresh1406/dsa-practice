package com.dsa.twopointers;

import com.dsa.problems.twopointers.ThreeSum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class ThreeSumTest {

    private ThreeSum solution;

    @BeforeEach void setUp() { solution = new ThreeSum(); }

    @Test
    void basicCase() {
        assertThat(solution.threeSum(new int[]{-1,0,1,2,-1,-4}))
            .hasSize(2)
            .containsExactlyInAnyOrder(
                java.util.Arrays.asList(-1, -1, 2),
                java.util.Arrays.asList(-1,  0, 1)
            );
    }

    @Test
    void noSolution() {
        assertThat(solution.threeSum(new int[]{0,1,1})).isEmpty();
    }

    @Test
    void allZeros() {
        assertThat(solution.threeSum(new int[]{0,0,0}))
            .containsExactly(java.util.Arrays.asList(0,0,0));
    }
}
