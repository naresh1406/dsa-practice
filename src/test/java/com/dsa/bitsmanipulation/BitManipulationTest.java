package com.dsa.bitsmanipulation;

import com.dsa.problems.bitsmanipulation.*;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class BitManipulationTest {

    // ── Reverse Bits ──────────────────────────────────────────────────
    @Test void reverseBits()   { assertThat(new ReverseBits().reverseBits(43261596)).isEqualTo(964176192); }
    @Test void reverseBitsNeg(){ assertThat(new ReverseBits().reverseBits(-3)).isEqualTo(-1073741825); }

    // ── Number of 1 Bits ─────────────────────────────────────────────
    @Test void hammingWeight()  { assertThat(new NumberOf1Bits().hammingWeight(11)).isEqualTo(3); }
    @Test void hammingWeight2() { assertThat(new NumberOf1Bits().hammingWeight(128)).isEqualTo(1); }
    @Test void hammingWeightKernighan() { assertThat(new NumberOf1Bits().hammingWeight(11)).isEqualTo(3); }

    // ── Counting Bits ─────────────────────────────────────────────────
    @Test void countBits2() { assertThat(new CountingBits().countBits(2)).containsExactly(0,1,1); }
    @Test void countBits5() { assertThat(new CountingBits().countBits(5)).containsExactly(0,1,1,2,1,2); }

    // ── Sum of Two Integers ───────────────────────────────────────────
    @Test void sumNoPlus()  { assertThat(new SumOfTwoIntegers().getSum(1,2)).isEqualTo(3); }
    @Test void sumNoPlus2() { assertThat(new SumOfTwoIntegers().getSum(2,3)).isEqualTo(5); }
    @Test void sumNoPlus3() { assertThat(new SumOfTwoIntegers().getSum(-1,1)).isEqualTo(0); }
    @Test void sumRecursive(){ assertThat(new SumOfTwoIntegers().getSumRecursive(2,3)).isEqualTo(5); }
}
