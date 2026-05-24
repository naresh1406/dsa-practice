package com.dsa.stack;

import com.dsa.problems.stack.ValidParentheses;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class ValidParenthesesTest {

    private ValidParentheses solution;

    @BeforeEach void setUp() { solution = new ValidParentheses(); }

    @Test void singlePair()       { assertThat(solution.isValid("()")).isTrue(); }
    @Test void multiplePairs()    { assertThat(solution.isValid("()[]{}")).isTrue(); }
    @Test void nested()           { assertThat(solution.isValid("{[]}")).isTrue(); }
    @Test void wrongOrder()       { assertThat(solution.isValid("(]")).isFalse(); }
    @Test void mismatch()         { assertThat(solution.isValid("([)]")).isFalse(); }
    @Test void onlyOpen()         { assertThat(solution.isValid("(")).isFalse(); }
    @Test void extraClose()       { assertThat(solution.isValid(")")).isFalse(); }
}
