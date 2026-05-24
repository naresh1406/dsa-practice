package com.dsa.dp;

import com.dsa.problems.dp.CoinChange;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class CoinChangeTest {

    private CoinChange solution;

    @BeforeEach void setUp() { solution = new CoinChange(); }

    @Test void basicCase()       { assertThat(solution.coinChange(new int[]{1,2,5}, 11)).isEqualTo(3); }
    @Test void impossible()      { assertThat(solution.coinChange(new int[]{2},     3)).isEqualTo(-1); }
    @Test void zeroAmount()      { assertThat(solution.coinChange(new int[]{1},     0)).isEqualTo(0); }
    @Test void singleCoinExact() { assertThat(solution.coinChange(new int[]{5},     5)).isEqualTo(1); }
}
