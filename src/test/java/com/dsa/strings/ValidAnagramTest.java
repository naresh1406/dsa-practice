package com.dsa.strings;

import com.dsa.problems.strings.ValidAnagram;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class ValidAnagramTest {

    private ValidAnagram solution;

    @BeforeEach void setUp() { solution = new ValidAnagram(); }

    @Test void isAnagram()       { assertThat(solution.isAnagram("anagram", "nagaram")).isTrue(); }
    @Test void notAnagram()      { assertThat(solution.isAnagram("rat",     "car")).isFalse(); }
    @Test void differentLength() { assertThat(solution.isAnagram("ab",      "abc")).isFalse(); }
    @Test void emptyStrings()    { assertThat(solution.isAnagram("",         "")).isTrue(); }
    @Test void singleChar()      { assertThat(solution.isAnagram("a",        "a")).isTrue(); }
}
