package com.dsa.slidingwindow;

import com.dsa.problems.slidingwindow.MaxSlidingWindow;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class MaxSlidingWindowTest {

    private MaxSlidingWindow solution;

    @BeforeEach void setUp() { solution = new MaxSlidingWindow(); }

    @Test
    void lcExample() {
        assertThat(solution.maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7}, 3))
            .containsExactly(3, 3, 5, 5, 6, 7);
    }

    @Test
    void windowEqualsArray() {
        assertThat(solution.maxSlidingWindow(new int[]{1,3,1}, 3))
            .containsExactly(3);
    }

    @Test
    void windowSizeOne() {
        assertThat(solution.maxSlidingWindow(new int[]{4,3,2,1}, 1))
            .containsExactly(4, 3, 2, 1);
    }
}
