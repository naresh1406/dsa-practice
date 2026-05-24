package com.dsa.arrays;

import com.dsa.problems.arrays.MaxSubarraySum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class MaxSubarraySumTest {

    private MaxSubarraySum solution;

    @BeforeEach
    void setUp() { solution = new MaxSubarraySum(); }

    @Test void mixedArray()     { assertThat(solution.maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4})).isEqualTo(6); }
    @Test void singleElement()  { assertThat(solution.maxSubArray(new int[]{1})).isEqualTo(1); }
    @Test void allPositive()    { assertThat(solution.maxSubArray(new int[]{5,4,-1,7,8})).isEqualTo(23); }
    @Test void allNegative()    { assertThat(solution.maxSubArray(new int[]{-3,-1,-2})).isEqualTo(-1); }
}
