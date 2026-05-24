package com.dsa.graphs;

import com.dsa.problems.graphs.NumberOfIslands;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class NumberOfIslandsTest {

    private NumberOfIslands solution;

    @BeforeEach void setUp() { solution = new NumberOfIslands(); }

    @Test
    void oneIsland() {
        char[][] grid = {
            {'1','1','1','1','0'},
            {'1','1','0','1','0'},
            {'1','1','0','0','0'},
            {'0','0','0','0','0'}
        };
        assertThat(solution.numIslands(grid)).isEqualTo(1);
    }

    @Test
    void threeIslands() {
        char[][] grid = {
            {'1','1','0','0','0'},
            {'1','1','0','0','0'},
            {'0','0','1','0','0'},
            {'0','0','0','1','1'}
        };
        assertThat(solution.numIslands(grid)).isEqualTo(3);
    }

    @Test
    void noIsland() {
        char[][] grid = {
            {'0','0','0'},
            {'0','0','0'}
        };
        assertThat(solution.numIslands(grid)).isEqualTo(0);
    }

    @Test
    void allLand() {
        char[][] grid = {
            {'1','1'},
            {'1','1'}
        };
        assertThat(solution.numIslands(grid)).isEqualTo(1);
    }
}
