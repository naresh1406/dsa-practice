package com.dsa.arrays;

import com.dsa.problems.arrays.TwoSum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class TwoSumTest {

    private TwoSum solution;

    @BeforeEach
    void setUp() { solution = new TwoSum(); }

    @Test void basicCase()       { assertThat(solution.twoSum(new int[]{2,7,11,15}, 9)).containsExactlyInAnyOrder(0,1); }
    @Test void middleElements()  { assertThat(solution.twoSum(new int[]{3,2,4}, 6)).containsExactlyInAnyOrder(1,2); }
    @Test void sameElement()     { assertThat(solution.twoSum(new int[]{3,3}, 6)).containsExactlyInAnyOrder(0,1); }
    @Test void negativeNumbers() { assertThat(solution.twoSum(new int[]{-1,-2,-3,-4,-5}, -8)).containsExactlyInAnyOrder(2,4); }
}
